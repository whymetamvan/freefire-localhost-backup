package h.h.e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import androidx.core.content.d.e;
import com.appff.haptic.base.Utils;
import h.h.i.f;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class j extends k {
    @Override // h.h.e.k
    public Typeface b(Context context, e.b bVar, Resources resources, int i2) throws IOException {
        try {
            e.c[] cVarArrA = bVar.a();
            int length = cVarArrA.length;
            FontFamily.Builder builder = null;
            int i3 = 0;
            while (true) {
                int i4 = 1;
                if (i3 >= length) {
                    break;
                }
                e.c cVar = cVarArrA[i3];
                try {
                    Font.Builder weight = new Font.Builder(resources, cVar.b()).setWeight(cVar.e());
                    if (!cVar.f()) {
                        i4 = 0;
                    }
                    Font fontBuild = weight.setSlant(i4).setTtcIndex(cVar.c()).setFontVariationSettings(cVar.d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
                i3++;
            }
            if (builder == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i2 & 1) != 0 ? 700 : Utils.HE_DEFAULT_RELATIVE_TIME, (i2 & 2) != 0 ? 1 : 0)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[Catch: IOException -> 0x005b, Exception -> 0x0086, PHI: r4
      0x001c: PHI (r4v5 android.graphics.fonts.FontFamily$Builder) = (r4v3 android.graphics.fonts.FontFamily$Builder), (r4v1 android.graphics.fonts.FontFamily$Builder) binds: [B:20:0x0051, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {Exception -> 0x0086, blocks: (B:3:0x0005, B:6:0x000c, B:7:0x000e, B:10:0x001c, B:25:0x005a, B:29:0x0061, B:33:0x006c, B:36:0x0071), top: B:45:0x0005 }] */
    @Override // h.h.e.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Typeface c(android.content.Context r11, android.os.CancellationSignal r12, h.h.i.f.b[] r13, int r14) throws java.io.IOException {
        /*
            r10 = this;
            android.content.ContentResolver r11 = r11.getContentResolver()
            r0 = 0
            int r1 = r13.length     // Catch: java.lang.Exception -> L86
            r2 = 0
            r4 = r0
            r3 = 0
        L9:
            r5 = 1
            if (r3 >= r1) goto L5e
            r6 = r13[r3]     // Catch: java.lang.Exception -> L86
            android.net.Uri r7 = r6.d()     // Catch: java.io.IOException -> L5b java.lang.Exception -> L86
            java.lang.String r8 = "r"
            android.os.ParcelFileDescriptor r7 = r11.openFileDescriptor(r7, r8, r12)     // Catch: java.io.IOException -> L5b java.lang.Exception -> L86
            if (r7 != 0) goto L20
            if (r7 == 0) goto L5b
        L1c:
            r7.close()     // Catch: java.io.IOException -> L5b java.lang.Exception -> L86
            goto L5b
        L20:
            android.graphics.fonts.Font$Builder r8 = new android.graphics.fonts.Font$Builder     // Catch: java.lang.Throwable -> L54
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L54
            int r9 = r6.e()     // Catch: java.lang.Throwable -> L54
            android.graphics.fonts.Font$Builder r8 = r8.setWeight(r9)     // Catch: java.lang.Throwable -> L54
            boolean r9 = r6.f()     // Catch: java.lang.Throwable -> L54
            if (r9 == 0) goto L34
            goto L35
        L34:
            r5 = 0
        L35:
            android.graphics.fonts.Font$Builder r5 = r8.setSlant(r5)     // Catch: java.lang.Throwable -> L54
            int r6 = r6.c()     // Catch: java.lang.Throwable -> L54
            android.graphics.fonts.Font$Builder r5 = r5.setTtcIndex(r6)     // Catch: java.lang.Throwable -> L54
            android.graphics.fonts.Font r5 = r5.build()     // Catch: java.lang.Throwable -> L54
            if (r4 != 0) goto L4e
            android.graphics.fonts.FontFamily$Builder r6 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.lang.Throwable -> L54
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L54
            r4 = r6
            goto L51
        L4e:
            r4.addFont(r5)     // Catch: java.lang.Throwable -> L54
        L51:
            if (r7 == 0) goto L5b
            goto L1c
        L54:
            r5 = move-exception
            if (r7 == 0) goto L5a
            r7.close()     // Catch: java.lang.Throwable -> L5a
        L5a:
            throw r5     // Catch: java.io.IOException -> L5b java.lang.Exception -> L86
        L5b:
            int r3 = r3 + 1
            goto L9
        L5e:
            if (r4 != 0) goto L61
            return r0
        L61:
            android.graphics.fonts.FontStyle r11 = new android.graphics.fonts.FontStyle     // Catch: java.lang.Exception -> L86
            r12 = r14 & 1
            if (r12 == 0) goto L6a
            r12 = 700(0x2bc, float:9.81E-43)
            goto L6c
        L6a:
            r12 = 400(0x190, float:5.6E-43)
        L6c:
            r13 = r14 & 2
            if (r13 == 0) goto L71
            r2 = 1
        L71:
            r11.<init>(r12, r2)     // Catch: java.lang.Exception -> L86
            android.graphics.Typeface$CustomFallbackBuilder r12 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L86
            android.graphics.fonts.FontFamily r13 = r4.build()     // Catch: java.lang.Exception -> L86
            r12.<init>(r13)     // Catch: java.lang.Exception -> L86
            android.graphics.Typeface$CustomFallbackBuilder r11 = r12.setStyle(r11)     // Catch: java.lang.Exception -> L86
            android.graphics.Typeface r11 = r11.build()     // Catch: java.lang.Exception -> L86
            return r11
        L86:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h.h.e.j.c(android.content.Context, android.os.CancellationSignal, h.h.i.f$b[], int):android.graphics.Typeface");
    }

    @Override // h.h.e.k
    protected Typeface d(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // h.h.e.k
    public Typeface e(Context context, Resources resources, int i2, String str, int i3) throws IOException {
        try {
            Font fontBuild = new Font.Builder(resources, i2).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // h.h.e.k
    protected f.b h(f.b[] bVarArr, int i2) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
