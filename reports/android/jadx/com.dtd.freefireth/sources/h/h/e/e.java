package h.h.e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.d.e;
import androidx.core.content.d.h;
import h.h.i.f;

/* loaded from: classes.dex */
public class e {
    private static final k a;
    private static final h.f.e<String, Typeface> b;

    public static class a extends f.c {
        private h.d a;

        public a(h.d dVar) {
            this.a = dVar;
        }

        @Override // h.h.i.f.c
        public void a(int i2) {
            h.d dVar = this.a;
            if (dVar != null) {
                dVar.d(i2);
            }
        }

        @Override // h.h.i.f.c
        public void b(Typeface typeface) {
            h.d dVar = this.a;
            if (dVar != null) {
                dVar.e(typeface);
            }
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2 >= 29 ? new j() : i2 >= 28 ? new i() : i2 >= 26 ? new h() : (i2 < 24 || !g.m()) ? i2 >= 21 ? new f() : new k() : new g();
        b = new h.f.e<>(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i2) {
        Typeface typefaceG;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (typefaceG = g(context, typeface, i2)) == null) ? Typeface.create(typeface, i2) : typefaceG;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i2) {
        return a.c(context, cancellationSignal, bVarArr, i2);
    }

    public static Typeface c(Context context, e.a aVar, Resources resources, int i2, int i3, h.d dVar, Handler handler, boolean z) {
        Typeface typefaceB;
        if (aVar instanceof e.d) {
            e.d dVar2 = (e.d) aVar;
            Typeface typefaceH = h(dVar2.c());
            if (typefaceH != null) {
                if (dVar != null) {
                    dVar.b(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceB = h.h.i.f.c(context, dVar2.b(), i3, !z ? dVar != null : dVar2.a() != 0, z ? dVar2.d() : -1, h.d.c(handler), new a(dVar));
        } else {
            typefaceB = a.b(context, (e.b) aVar, resources, i3);
            if (dVar != null) {
                if (typefaceB != null) {
                    dVar.b(typefaceB, handler);
                } else {
                    dVar.a(-3, handler);
                }
            }
        }
        if (typefaceB != null) {
            b.d(e(resources, i2, i3), typefaceB);
        }
        return typefaceB;
    }

    public static Typeface d(Context context, Resources resources, int i2, String str, int i3) {
        Typeface typefaceE = a.e(context, resources, i2, str, i3);
        if (typefaceE != null) {
            b.d(e(resources, i2, i3), typefaceE);
        }
        return typefaceE;
    }

    private static String e(Resources resources, int i2, int i3) {
        return resources.getResourcePackageName(i2) + "-" + i2 + "-" + i3;
    }

    public static Typeface f(Resources resources, int i2, int i3) {
        return b.c(e(resources, i2, i3));
    }

    private static Typeface g(Context context, Typeface typeface, int i2) {
        k kVar = a;
        e.b bVarI = kVar.i(typeface);
        if (bVarI == null) {
            return null;
        }
        return kVar.b(context, bVarI, context.getResources(), i2);
    }

    private static Typeface h(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}
