package com.appff.haptic;

import android.os.Build;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
class f implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ FFHapticUtils c;

    f(FFHapticUtils fFHapticUtils, String str, int i2) {
        this.c = fFHapticUtils;
        this.a = str;
        this.b = i2;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0135 -> B:57:0x0138). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        FileInputStream fileInputStream;
        ParcelFileDescriptor parcelFileDescriptorDup;
        int i2;
        VibrationEffect vibrationEffect;
        Vibrator vibrator;
        FileInputStream fileInputStream2 = null;
        try {
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            try {
                fileInputStream = new FileInputStream(this.a);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                try {
                    int iAvailable = fileInputStream.available();
                    byte[] bArr = new byte[iAvailable];
                    fileInputStream.read(bArr);
                    Log.d("FFHapticUtils", "duration:" + this.c.getRTPStreamDuration(bArr));
                    this.c.freeSharedMemory();
                    this.c.mf = new MemoryFile("run-act", iAvailable);
                    this.c.mf.writeBytes(bArr, 0, 0, iAvailable);
                    Log.d("FFHapticUtils", "memory file buffer length:" + iAvailable);
                    try {
                        parcelFileDescriptorDup = ParcelFileDescriptor.dup((FileDescriptor) MemoryFile.class.getDeclaredMethod("getFileDescriptor", new Class[0]).invoke(this.c.mf, new Object[0]));
                    } catch (Exception e3) {
                        Log.w("FFHapticUtils", "Failed to get file descriptor.");
                        e3.printStackTrace();
                        parcelFileDescriptorDup = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                fileInputStream2 = fileInputStream;
                e.printStackTrace();
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                return;
            }
            if (parcelFileDescriptorDup == null) {
                Log.e("FFHapticUtils", "Failed to get file descriptor.");
                try {
                    fileInputStream.close();
                    return;
                } catch (IOException e6) {
                    e6.printStackTrace();
                    return;
                }
            }
            try {
                i2 = Build.VERSION.SDK_INT;
            } catch (Exception e7) {
                e7.printStackTrace();
                Log.w("FFHapticUtils", "The system doesn't integrate FF software");
            }
            if (i2 >= 29) {
                vibrationEffect = (VibrationEffect) this.c.clazzVibrationEffect.getMethod("createStream", ParcelFileDescriptor.class, String.class, Integer.TYPE).invoke(null, parcelFileDescriptorDup, this.a, Integer.valueOf(this.b));
                vibrator = this.c.vibrator;
            } else if (i2 < 26) {
                Log.e("FFHapticUtils", "The system is low than 26,does not support FF!!");
                fileInputStream.close();
            } else {
                vibrationEffect = (VibrationEffect) this.c.clazzVibrationEffect.getMethod("createStream", FileDescriptor.class, String.class, Integer.TYPE).invoke(null, parcelFileDescriptorDup.getFileDescriptor(), this.a, Integer.valueOf(this.b));
                vibrator = this.c.vibrator;
            }
            vibrator.vibrate(vibrationEffect);
            fileInputStream.close();
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
