package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.e.v;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
class r implements v {
    private final File a;
    private final String b;
    private final String c;

    r(String str, String str2, File file) {
        this.b = str;
        this.c = str2;
        this.a = file;
    }

    private byte[] d() throws IOException {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamA = a();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamA == null) {
                        byteArrayOutputStream.close();
                        if (inputStreamA != null) {
                            inputStreamA.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i2 = inputStreamA.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            gZIPOutputStream.write(bArr, 0, i2);
                        } finally {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable unused2) {
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (inputStreamA != null) {
                    try {
                        inputStreamA.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th2;
            }
        } catch (IOException unused4) {
            return null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.common.v
    public InputStream a() {
        if (this.a.exists() && this.a.isFile()) {
            try {
                return new FileInputStream(this.a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.common.v
    public String b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.v
    public v.c.b c() throws IOException {
        byte[] bArrD = d();
        if (bArrD == null) {
            return null;
        }
        v.c.b.a aVarA = v.c.b.a();
        aVarA.b(bArrD);
        aVarA.c(this.b);
        return aVarA.a();
    }
}
