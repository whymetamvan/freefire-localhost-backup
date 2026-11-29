# Client Architecture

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
