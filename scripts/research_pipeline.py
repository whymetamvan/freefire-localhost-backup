
#!/usr/bin/env python3

import os
import re
import json
import hashlib
import zipfile
import subprocess
import tempfile
from pathlib import Path
from datetime import datetime, timezone

ROOT = Path(__file__).resolve().parent.parent
REPORTS = ROOT / "reports"

MODE = os.getenv("ANALYSIS_MODE", "existing")

EXCLUDED_DIRS = {
    ".git",
    ".github",
    "__pycache__",
    ".venv",
    "node_modules",
    "reports",
}

EXCLUDED_NAMES = {
    ".env",
    "credentials.json",
    "secrets.json",
}

BINARY_EXTENSIONS = {
    ".apk", ".xapk", ".obb", ".dex",
    ".so", ".dat", ".dll", ".exe",
    ".jar", ".zip", ".7z",
}

def now():
    return datetime.now(timezone.utc).isoformat()


def run_command(command, timeout=900):
    try:
        result = subprocess.run(
            command,
            capture_output=True,
            text=True,
            timeout=timeout
        )

        return {
            "success": result.returncode == 0,
            "returncode": result.returncode,
            "stdout": result.stdout[-12000:],
            "stderr": result.stderr[-4000:]
        }

    except Exception as exc:
        return {
            "success": False,
            "error": str(exc)
        }


def sha256(path):
    digest = hashlib.sha256()

    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1024 * 1024), b""):
            digest.update(chunk)

    return digest.hexdigest()


def safe_relative(path):
    try:
        return str(path.relative_to(ROOT))
    except ValueError:
        return path.name


def write_json(path, data):
    path.parent.mkdir(parents=True, exist_ok=True)

    path.write_text(
        json.dumps(data, indent=2, ensure_ascii=False),
        encoding="utf-8"
    )


def write_md(path, content):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(content, encoding="utf-8")


def inventory():
    result = []

    for base, dirs, files in os.walk(ROOT):
        dirs[:] = [
            d for d in dirs
            if d not in EXCLUDED_DIRS
        ]

        for filename in files:
            path = Path(base) / filename

            if filename.lower() in EXCLUDED_NAMES:
                continue

            try:
                if not path.is_file():
                    continue

                result.append({
                    "path": safe_relative(path),
                    "name": filename,
                    "extension": path.suffix.lower(),
                    "size": path.stat().st_size,
                    "sha256": sha256(path)
                })

            except (OSError, PermissionError):
                continue

    return result


def find_files(extensions, directories=None):
    found = []

    search_roots = (
        [ROOT / d for d in directories]
        if directories
        else [ROOT]
    )

    for folder in search_roots:
        if not folder.exists():
            continue

        for path in folder.rglob("*"):
            if any(p in EXCLUDED_DIRS for p in path.parts):
                continue

            if path.is_file() and path.suffix.lower() in extensions:
                found.append(path)

    return found


def extract_xapk(path, destination):
    extracted = []

    try:
        with zipfile.ZipFile(path) as archive:
            for info in archive.infolist():
                name = Path(info.filename)

                # Hanya ekstrak APK dan OBB.
                if name.suffix.lower() not in {".apk", ".obb"}:
                    continue

                if name.is_absolute() or ".." in name.parts:
                    continue

                output = destination / name

                output.parent.mkdir(
                    parents=True,
                    exist_ok=True
                )

                with archive.open(info) as source:
                    with open(output, "wb") as target:
                        while True:
                            chunk = source.read(1024 * 1024)

                            if not chunk:
                                break

                            target.write(chunk)

                extracted.append(output)

    except Exception as exc:
        print(f"[XAPK ERROR] {path.name}: {exc}")

    return extracted


def android_analysis(apks):
    results = []

    for apk in apks:
        name = apk.stem

        jadx_out = REPORTS / "android" / "jadx" / name
        apktool_out = REPORTS / "android" / "apktool" / name

        print(f"[ANDROID] Processing {apk.name}")

        jadx = run_command([
            "jadx",
            "-d",
            str(jadx_out),
            str(apk)
        ])

        apktool = run_command([
            "apktool",
            "d",
            "-f",
            "-o",
            str(apktool_out),
            str(apk)
        ])

        manifest = apktool_out / "AndroidManifest.xml"

        manifest_info = {
            "exists": manifest.exists(),
            "path": safe_relative(manifest)
            if manifest.exists() else None
        }

        dex_files = []

        try:
            with zipfile.ZipFile(apk) as archive:
                dex_files = [
                    x for x in archive.namelist()
                    if re.fullmatch(
                        r"classes\d*\.dex",
                        Path(x).name
                    )
                ]
        except Exception:
            pass

        results.append({
            "apk": apk.name,
            "sha256": sha256(apk),
            "size": apk.stat().st_size,
            "jadx": {
                "success": jadx["success"],
                "output": safe_relative(jadx_out)
            },
            "apktool": {
                "success": apktool["success"],
                "output": safe_relative(apktool_out)
            },
            "manifest": manifest_info,
            "dex_files": dex_files
        })

    return results


def il2cpp_analysis():
    results = []

    metadata_files = find_files(
        {".dat"},
        ["il2cpp", "original"]
    )

    native_files = find_files(
        {".so"},
        ["il2cpp", "native", "original"]
    )

    for metadata in metadata_files:
        if "global-metadata" not in metadata.name.lower():
            continue

        info = {
            "file": safe_relative(metadata),
            "size": metadata.stat().st_size,
            "sha256": sha256(metadata)
        }

        try:
            with open(metadata, "rb") as f:
                header = f.read(8)

            magic = int.from_bytes(
                header[:4], "little"
            )

            version = int.from_bytes(
                header[4:8], "little"
            )

            info["magic"] = hex(magic)
            info["metadata_version"] = version

            # IL2CPP metadata magic is 0xFAB11BAF.
            info["valid_magic"] = magic == 0xFAB11BAF

        except Exception as exc:
            info["error"] = str(exc)

        results.append(info)

    return {
        "metadata": results,
        "native_candidates": [
            {
                "path": safe_relative(p),
                "size": p.stat().st_size,
                "sha256": sha256(p)
            }
            for p in native_files
        ]
    }


def native_analysis():
    results = []

    libraries = find_files(
        {".so"},
        ["native", "il2cpp", "original"]
    )

    for lib in libraries:
        print(f"[NATIVE] {lib.name}")

        file_result = run_command([
            "file", str(lib)
        ])

        elf_result = run_command([
            "readelf", "-h", str(lib)
        ])

        symbols = run_command([
            "readelf", "-Ws", str(lib)
        ])

        # Simpan hanya nama simbol, bukan dump binary.
        symbol_names = []

        if symbols["success"]:
            for line in symbols["stdout"].splitlines():
                match = re.search(
                    r"\b(\w+)$",
                    line.strip()
                )

                if match:
                    symbol_names.append(match.group(1))

        results.append({
            "path": safe_relative(lib),
            "sha256": sha256(lib),
            "size": lib.stat().st_size,
            "file_info": file_result.get("stdout", ""),
            "elf_header": elf_result.get("stdout", ""),
            "symbols": sorted(set(symbol_names))[:500]
        })

    return results


def obb_analysis():
    results = []

    obbs = find_files(
        {".obb"},
        ["original", "extracted-obb"]
    )

    for obb in obbs:
        entries = []

        try:
            with zipfile.ZipFile(obb) as archive:
                entries = [
                    {
                        "name": item.filename,
                        "size": item.file_size
                    }
                    for item in archive.infolist()
                    if not item.is_dir()
                ][:10000]

        except Exception:
            pass

        results.append({
            "path": safe_relative(obb),
            "size": obb.stat().st_size,
            "sha256": sha256(obb),
            "zip_entries": entries,
            "is_readable_zip": bool(entries)
        })

    return results


def backend_analysis():
    files = find_files(
        {".json"},
        ["."]
    )

    results = []

    for path in files:
        if not path.name.startswith("endpoints"):
            continue

        try:
            data = json.loads(
                path.read_text(encoding="utf-8")
            )

            # Jangan salin nilai endpoint atau token mentah.
            def summarize(obj):
                if isinstance(obj, dict):
                    return {
                        "keys": sorted(obj.keys()),
                        "children": {
                            k: summarize(v)
                            for k, v in list(obj.items())[:100]
                        }
                    }

                if isinstance(obj, list):
                    return {
                        "type": "array",
                        "count": len(obj)
                    }

                return {
                    "type": type(obj).__name__
                }

            results.append({
                "file": safe_relative(path),
                "valid_json": True,
                "structure": summarize(data)
            })

        except Exception:
            results.append({
                "file": safe_relative(path),
                "valid_json": False
            })

    return results


def generate_reports(data):
    write_json(
        REPORTS / "inventory/inventory.json",
        data["inventory"]
    )

    inventory_md = [
        "# Repository Inventory",
        "",
        f"Generated: {now()}",
        "",
        f"Total files: {len(data['inventory'])}",
        "",
        "| File | Extension | Size | SHA256 |",
        "|---|---|---:|---|"
    ]

    for item in data["inventory"]:
        inventory_md.append(
            f"| `{item['path']}` | "
            f"{item['extension']} | "
            f"{item['size']} | "
            f"`{item['sha256']}` |"
        )

    write_md(
        REPORTS / "inventory/inventory.md",
        "\n".join(inventory_md)
    )

    write_json(
        REPORTS / "android/source-index.json",
        data["android"]
    )

    write_json(
        REPORTS / "il2cpp/il2cpp-index.json",
        data["il2cpp"]
    )

    write_json(
        REPORTS / "native/native-index.json",
        data["native"]
    )

    write_json(
        REPORTS / "obb/obb-index.json",
        data["obb"]
    )

    write_json(
        REPORTS / "backend/backend-index.json",
        data["backend"]
    )

    android_ok = sum(
        1 for x in data["android"]
        if x["jadx"]["success"] and x["apktool"]["success"]
    )

    android_report = [
        "# Android Analysis",
        "",
        f"Generated: {now()}",
        "",
        f"APKs analyzed: {len(data['android'])}",
        f"Successful JADX + Apktool: {android_ok}",
        "",
        "## Results"
    ]

    for item in data["android"]:
        android_report.extend([
            "",
            f"### {item['apk']}",
            f"- SHA256: `{item['sha256']}`",
            f"- JADX: {item['jadx']['success']}",
            f"- Apktool: {item['apktool']['success']}",
            f"- Manifest: {item['manifest']['exists']}",
            f"- DEX: {', '.join(item['dex_files']) or 'None'}"
        ])

    write_md(
        REPORTS / "android/ANDROID-REPORT.md",
        "\n".join(android_report)
    )

    write_md(
        REPORTS / "android/apk-analysis.md",
        "\n".join(android_report)
    )

    write_md(
        REPORTS / "il2cpp/IL2CPP-REPORT.md",
        "# IL2CPP Analysis\n\n" +
        json.dumps(data["il2cpp"], indent=2)
    )

    write_md(
        REPORTS / "native/NATIVE-REPORT.md",
        "# Native Library Analysis\n\n" +
        f"Total libraries: {len(data['native'])}\n"
    )

    write_md(
        REPORTS / "obb/OBB-REPORT.md",
        "# OBB Analysis\n\n" +
        f"Total OBB files: {len(data['obb'])}\n"
    )

    write_md(
        REPORTS / "backend/BACKEND-REPORT.md",
        "# Backend Reference Analysis\n\n" +
        "Struktur JSON diperiksa tanpa menyalin nilai kredensial.\n\n" +
        json.dumps(data["backend"], indent=2)
    )

    write_md(
        REPORTS / "protocol/PROTOCOL-INDEX.md",
        """# Protocol Research Index

- HTTP references: lihat backend-index.json
- Game transport: NETWORK_MATCH.txt
- Encryption documentation: MATCH_ENC.txt
- AES documentation: AES_DETAILS.txt

Catatan: keberadaan dokumentasi bukan bukti bahwa
protokol telah diverifikasi secara independen.
"""
    )

    write_md(
        REPORTS / "architecture/ARCHITECTURE.md",
        """# Client Architecture

```mermaid
flowchart TD
    A[Android APK / XAPK] --> B[Android Manifest]
    A --> C[DEX / Smali]
    A --> D[Unity Runtime]
    D --> E[IL2CPP Metadata]
    D --> F[Native Libraries]
    A --> G[OBB / Assets]

    C --> H[Static Analysis]
    E --> H
    F --> H
    G --> H

    H --> I[Evidence Reports]
    I --> J[Independent Backend Research]
```

Diagram ini merupakan model penelitian client,
bukan klaim bahwa seluruh server resmi telah dipetakan.
"""
    )

    final = [
        "# Free Fire Reverse Engineering Research",
        "",
        f"Generated: {now()}",
        "",
        f"- Analysis mode: {MODE}",
        f"- Repository files: {len(data['inventory'])}",
        f"- APKs: {len(data['android'])}",
        f"- Native libraries: {len(data['native'])}",
        f"- OBB files: {len(data['obb'])}",
        f"- IL2CPP metadata: {len(data['il2cpp']['metadata'])}",
        "",
        "## Analysis status",
        "",
        "| Component | Status |",
        "|---|---|",
        f"| Android | {'Analyzed' if data['android'] else 'No APK found'} |",
        f"| IL2CPP | {'Metadata found' if data['il2cpp']['metadata'] else 'Not found'} |",
        f"| Native | {'Found' if data['native'] else 'Not found'} |",
        f"| OBB | {'Found' if data['obb'] else 'Not found'} |",
        f"| Backend JSON | {len(data['backend'])} files checked |",
        "",
        "## Limitations",
        "",
        "- Static analysis only.",
        "- No official backend probing.",
        "- No credential extraction.",
        "- No authentication bypass.",
        "- No DEV/BETA classification without build evidence.",
        "- IL2CPP method dumping is not claimed by this pipeline."
    ]

    write_md(
        REPORTS / "FINAL-REPORT.md",
        "\n".join(final)
    )

    write_md(
        REPORTS / "RESEARCH-SUMMARY.md",
        "\n".join(final)
    )


def main():
    print("=" * 60)
    print("FREE FIRE RESEARCH PIPELINE")
    print("Mode:", MODE)
    print("=" * 60)

    REPORTS.mkdir(parents=True, exist_ok=True)

    print("[1/7] Repository inventory")
    files = inventory()

    apks = find_files(
        {".apk"},
        ["original"]
    )

    # XAPK extraction ke temporary directory.
    with tempfile.TemporaryDirectory() as temp:
        temp_dir = Path(temp)

        xapks = find_files(
            {".xapk"},
            ["."]
        )

        for xapk in xapks:
            apks.extend(
                p for p in extract_xapk(xapk, temp_dir)
                if p.suffix.lower() == ".apk"
            )

        if MODE == "rebuild":
            print("[2/7] Rebuild analysis enabled")
        else:
            print("[2/7] Existing analysis mode")

        print("[3/7] Android JADX + Apktool")
        android = android_analysis(apks)

    print("[4/7] IL2CPP inspection")
    il2cpp = il2cpp_analysis()

    print("[5/7] Native ELF analysis")
    native = native_analysis()

    print("[6/7] OBB and backend analysis")
    obb = obb_analysis()
    backend = backend_analysis()

    print("[7/7] Generate reports")

    data = {
        "generated_at": now(),
        "mode": MODE,
        "inventory": files,
        "android": android,
        "il2cpp": il2cpp,
        "native": native,
        "obb": obb,
        "backend": backend
    }

    generate_reports(data)

    print("=" * 60)
    print("PIPELINE COMPLETED")
    print("Reports:", REPORTS)
    print("=" * 60)


if __name__ == "__main__":
    main()
