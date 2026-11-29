package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.content.d.h;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class c0 {
    private final TextView a;
    private y0 b;
    private y0 c;
    private y0 d;
    private y0 e;
    private y0 f;

    /* renamed from: g, reason: collision with root package name */
    private y0 f193g;

    /* renamed from: h, reason: collision with root package name */
    private y0 f194h;

    /* renamed from: i, reason: collision with root package name */
    private final e0 f195i;

    /* renamed from: j, reason: collision with root package name */
    private int f196j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f197k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f198l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f199m;

    class a extends h.d {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ WeakReference c;

        a(int i2, int i3, WeakReference weakReference) {
            this.a = i2;
            this.b = i3;
            this.c = weakReference;
        }

        @Override // androidx.core.content.d.h.d
        public void d(int i2) {
        }

        @Override // androidx.core.content.d.h.d
        public void e(Typeface typeface) {
            int i2;
            if (Build.VERSION.SDK_INT >= 28 && (i2 = this.a) != -1) {
                typeface = Typeface.create(typeface, i2, (this.b & 2) != 0);
            }
            c0.this.n(this.c, typeface);
        }
    }

    class b implements Runnable {
        final /* synthetic */ TextView a;
        final /* synthetic */ Typeface b;
        final /* synthetic */ int c;

        b(c0 c0Var, TextView textView, Typeface typeface, int i2) {
            this.a = textView;
            this.b = typeface;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setTypeface(this.b, this.c);
        }
    }

    c0(TextView textView) {
        this.a = textView;
        this.f195i = new e0(textView);
    }

    private void B(int i2, float f) {
        this.f195i.y(i2, f);
    }

    private void C(Context context, a1 a1Var) {
        String strN;
        Typeface typefaceCreate;
        Typeface typeface;
        int i2 = Build.VERSION.SDK_INT;
        this.f196j = a1Var.j(h.b.j.A2, this.f196j);
        if (i2 >= 28) {
            int iJ = a1Var.j(h.b.j.F2, -1);
            this.f197k = iJ;
            if (iJ != -1) {
                this.f196j = (this.f196j & 2) | 0;
            }
        }
        int i3 = h.b.j.E2;
        if (!a1Var.r(i3) && !a1Var.r(h.b.j.G2)) {
            int i4 = h.b.j.z2;
            if (a1Var.r(i4)) {
                this.f199m = false;
                int iJ2 = a1Var.j(i4, 1);
                if (iJ2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iJ2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iJ2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f198l = typeface;
                return;
            }
            return;
        }
        this.f198l = null;
        int i5 = h.b.j.G2;
        if (a1Var.r(i5)) {
            i3 = i5;
        }
        int i6 = this.f197k;
        int i7 = this.f196j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = a1Var.i(i3, this.f196j, new a(i6, i7, new WeakReference(this.a)));
                if (typefaceI != null) {
                    if (i2 >= 28 && this.f197k != -1) {
                        typefaceI = Typeface.create(Typeface.create(typefaceI, 0), this.f197k, (this.f196j & 2) != 0);
                    }
                    this.f198l = typefaceI;
                }
                this.f199m = this.f198l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f198l != null || (strN = a1Var.n(i3)) == null) {
            return;
        }
        if (i2 < 28 || this.f197k == -1) {
            typefaceCreate = Typeface.create(strN, this.f196j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strN, 0), this.f197k, (this.f196j & 2) != 0);
        }
        this.f198l = typefaceCreate;
    }

    private void a(Drawable drawable, y0 y0Var) {
        if (drawable == null || y0Var == null) {
            return;
        }
        l.i(drawable, y0Var, this.a.getDrawableState());
    }

    private static y0 d(Context context, l lVar, int i2) {
        ColorStateList colorStateListF = lVar.f(context, i2);
        if (colorStateListF == null) {
            return null;
        }
        y0 y0Var = new y0();
        y0Var.d = true;
        y0Var.a = colorStateListF;
        return y0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            TextView textView = this.a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        if (i2 >= 17) {
            Drawable[] compoundDrawablesRelative2 = this.a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
                TextView textView2 = this.a;
                Drawable drawable7 = compoundDrawablesRelative2[0];
                if (drawable2 == null) {
                    drawable2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable8 = compoundDrawablesRelative2[2];
                if (drawable4 == null) {
                    drawable4 = compoundDrawablesRelative2[3];
                }
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                return;
            }
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView3 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        y0 y0Var = this.f194h;
        this.b = y0Var;
        this.c = y0Var;
        this.d = y0Var;
        this.e = y0Var;
        this.f = y0Var;
        this.f193g = y0Var;
    }

    void A(int i2, float f) {
        if (androidx.core.widget.b.w || l()) {
            return;
        }
        B(i2, f);
    }

    void b() {
        if (this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f == null && this.f193g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f);
            a(compoundDrawablesRelative[2], this.f193g);
        }
    }

    void c() {
        this.f195i.b();
    }

    int e() {
        return this.f195i.j();
    }

    int f() {
        return this.f195i.k();
    }

    int g() {
        return this.f195i.l();
    }

    int[] h() {
        return this.f195i.m();
    }

    int i() {
        return this.f195i.n();
    }

    ColorStateList j() {
        y0 y0Var = this.f194h;
        if (y0Var != null) {
            return y0Var.a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        y0 y0Var = this.f194h;
        if (y0Var != null) {
            return y0Var.b;
        }
        return null;
    }

    boolean l() {
        return this.f195i.s();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a6  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void m(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c0.m(android.util.AttributeSet, int):void");
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f199m) {
            this.f198l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (h.h.l.y.z(textView)) {
                    textView.post(new b(this, textView, typeface, this.f196j));
                } else {
                    textView.setTypeface(typeface, this.f196j);
                }
            }
        }
    }

    void o(boolean z, int i2, int i3, int i4, int i5) {
        if (androidx.core.widget.b.w) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i2) {
        String strN;
        ColorStateList colorStateListC;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        a1 a1VarS = a1.s(context, i2, h.b.j.x2);
        int i3 = h.b.j.I2;
        if (a1VarS.r(i3)) {
            s(a1VarS.a(i3, false));
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 23) {
            int i5 = h.b.j.B2;
            if (a1VarS.r(i5) && (colorStateListC3 = a1VarS.c(i5)) != null) {
                this.a.setTextColor(colorStateListC3);
            }
            int i6 = h.b.j.D2;
            if (a1VarS.r(i6) && (colorStateListC2 = a1VarS.c(i6)) != null) {
                this.a.setLinkTextColor(colorStateListC2);
            }
            int i7 = h.b.j.C2;
            if (a1VarS.r(i7) && (colorStateListC = a1VarS.c(i7)) != null) {
                this.a.setHintTextColor(colorStateListC);
            }
        }
        int i8 = h.b.j.y2;
        if (a1VarS.r(i8) && a1VarS.e(i8, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        C(context, a1VarS);
        if (i4 >= 26) {
            int i9 = h.b.j.H2;
            if (a1VarS.r(i9) && (strN = a1VarS.n(i9)) != null) {
                this.a.setFontVariationSettings(strN);
            }
        }
        a1VarS.v();
        Typeface typeface = this.f198l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.f196j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        h.h.l.i0.a.f(editorInfo, textView.getText());
    }

    void s(boolean z) {
        this.a.setAllCaps(z);
    }

    void t(int i2, int i3, int i4, int i5) {
        this.f195i.u(i2, i3, i4, i5);
    }

    void u(int[] iArr, int i2) {
        this.f195i.v(iArr, i2);
    }

    void v(int i2) {
        this.f195i.w(i2);
    }

    void w(ColorStateList colorStateList) {
        if (this.f194h == null) {
            this.f194h = new y0();
        }
        y0 y0Var = this.f194h;
        y0Var.a = colorStateList;
        y0Var.d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f194h == null) {
            this.f194h = new y0();
        }
        y0 y0Var = this.f194h;
        y0Var.b = mode;
        y0Var.c = mode != null;
        z();
    }
}
