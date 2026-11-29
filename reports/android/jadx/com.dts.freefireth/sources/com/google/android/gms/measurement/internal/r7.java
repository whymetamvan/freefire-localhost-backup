package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class r7 extends f4 {
    private volatile k7 c;
    private k7 d;
    protected k7 e;
    private final Map<Activity, k7> f;

    /* renamed from: g, reason: collision with root package name */
    private Activity f1264g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f1265h;

    /* renamed from: i, reason: collision with root package name */
    private volatile k7 f1266i;

    /* renamed from: j, reason: collision with root package name */
    private k7 f1267j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1268k;

    /* renamed from: l, reason: collision with root package name */
    private final Object f1269l;

    /* renamed from: m, reason: collision with root package name */
    private String f1270m;

    public r7(a5 a5Var) {
        super(a5Var);
        this.f1269l = new Object();
        this.f = new ConcurrentHashMap();
    }

    static /* synthetic */ void E(r7 r7Var, Bundle bundle, k7 k7Var, k7 k7Var2, long j2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        r7Var.p(k7Var, k7Var2, j2, true, r7Var.a.G().t(null, "screen_view", bundle, null, true));
    }

    static /* synthetic */ k7 I(r7 r7Var, k7 k7Var) {
        r7Var.f1267j = null;
        return null;
    }

    private final void o(Activity activity, k7 k7Var, boolean z) {
        k7 k7Var2;
        k7 k7Var3 = this.c == null ? this.d : this.c;
        if (k7Var.b == null) {
            k7Var2 = new k7(k7Var.a, activity != null ? t(activity.getClass(), "Activity") : null, k7Var.c, k7Var.e, k7Var.f);
        } else {
            k7Var2 = k7Var;
        }
        this.d = this.c;
        this.c = k7Var2;
        this.a.f().r(new m7(this, k7Var2, k7Var3, this.a.e().c(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(com.google.android.gms.measurement.internal.k7 r19, com.google.android.gms.measurement.internal.k7 r20, long r21, boolean r23, android.os.Bundle r24) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.r7.p(com.google.android.gms.measurement.internal.k7, com.google.android.gms.measurement.internal.k7, long, boolean, android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(k7 k7Var, boolean z, long j2) {
        this.a.g().k(this.a.e().c());
        if (!this.a.C().e.d(k7Var != null && k7Var.d, z, j2) || k7Var == null) {
            return;
        }
        k7Var.d = false;
    }

    private final k7 r(Activity activity) {
        com.google.android.gms.common.internal.q.k(activity);
        k7 k7Var = this.f.get(activity);
        if (k7Var == null) {
            k7 k7Var2 = new k7(null, t(activity.getClass(), "Activity"), this.a.G().h0());
            this.f.put(activity, k7Var2);
            k7Var = k7Var2;
        }
        return (this.a.z().w(null, f3.s0) && this.f1266i != null) ? this.f1266i : k7Var;
    }

    public static void x(k7 k7Var, Bundle bundle, boolean z) {
        if (k7Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = k7Var.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = k7Var.b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", k7Var.c);
                return;
            }
            z = false;
        }
        if (k7Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public final void A(Activity activity) {
        if (this.a.z().w(null, f3.s0)) {
            synchronized (this.f1269l) {
                this.f1268k = true;
                if (activity != this.f1264g) {
                    synchronized (this.f1269l) {
                        this.f1264g = activity;
                        this.f1265h = false;
                    }
                    if (this.a.z().w(null, f3.r0) && this.a.z().C()) {
                        this.f1266i = null;
                        this.a.f().r(new q7(this));
                    }
                }
            }
        }
        if (this.a.z().w(null, f3.r0) && !this.a.z().C()) {
            this.c = this.f1266i;
            this.a.f().r(new n7(this));
        } else {
            o(activity, r(activity), false);
            d2 d2VarG = this.a.g();
            d2VarG.a.f().r(new c1(d2VarG, d2VarG.a.e().c()));
        }
    }

    public final void B(Activity activity) {
        if (this.a.z().w(null, f3.s0)) {
            synchronized (this.f1269l) {
                this.f1268k = false;
                this.f1265h = true;
            }
        }
        long jC = this.a.e().c();
        if (this.a.z().w(null, f3.r0) && !this.a.z().C()) {
            this.c = null;
            this.a.f().r(new o7(this, jC));
        } else {
            k7 k7VarR = r(activity);
            this.d = this.c;
            this.c = null;
            this.a.f().r(new p7(this, k7VarR, jC));
        }
    }

    public final void C(Activity activity, Bundle bundle) {
        k7 k7Var;
        if (!this.a.z().C() || bundle == null || (k7Var = this.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", k7Var.c);
        bundle2.putString("name", k7Var.a);
        bundle2.putString("referrer_name", k7Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void D(Activity activity) {
        synchronized (this.f1269l) {
            if (activity == this.f1264g) {
                this.f1264g = null;
            }
        }
        if (this.a.z().C()) {
            this.f.remove(activity);
        }
    }

    @Override // com.google.android.gms.measurement.internal.f4
    protected final boolean m() {
        return false;
    }

    public final k7 s(boolean z) {
        j();
        h();
        if (!this.a.z().w(null, f3.s0) || !z) {
            return this.e;
        }
        k7 k7Var = this.e;
        return k7Var != null ? k7Var : this.f1267j;
    }

    final String t(Class<?> cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str2.length();
        this.a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.a.z();
        return str2.substring(0, 100);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r2 > 100) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (r4 > 100) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.r7.u(android.os.Bundle, long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r1 <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r1 <= 100) goto L39;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            com.google.android.gms.measurement.internal.a5 r0 = r3.a
            com.google.android.gms.measurement.internal.f r0 = r0.z()
            boolean r0 = r0.C()
            if (r0 != 0) goto L1c
            com.google.android.gms.measurement.internal.a5 r4 = r3.a
            com.google.android.gms.measurement.internal.r3 r4 = r4.d()
            com.google.android.gms.measurement.internal.p3 r4 = r4.t()
            java.lang.String r5 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r4.a(r5)
            return
        L1c:
            com.google.android.gms.measurement.internal.k7 r0 = r3.c
            if (r0 != 0) goto L30
            com.google.android.gms.measurement.internal.a5 r4 = r3.a
            com.google.android.gms.measurement.internal.r3 r4 = r4.d()
            com.google.android.gms.measurement.internal.p3 r4 = r4.t()
            java.lang.String r5 = "setCurrentScreen cannot be called while no activity active"
            r4.a(r5)
            return
        L30:
            java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.k7> r1 = r3.f
            java.lang.Object r1 = r1.get(r4)
            if (r1 != 0) goto L48
            com.google.android.gms.measurement.internal.a5 r4 = r3.a
            com.google.android.gms.measurement.internal.r3 r4 = r4.d()
            com.google.android.gms.measurement.internal.p3 r4 = r4.t()
            java.lang.String r5 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r4.a(r5)
            return
        L48:
            if (r6 != 0) goto L54
            java.lang.Class r6 = r4.getClass()
            java.lang.String r1 = "Activity"
            java.lang.String r6 = r3.t(r6, r1)
        L54:
            java.lang.String r1 = r0.b
            boolean r1 = com.google.android.gms.measurement.internal.ca.G(r1, r6)
            java.lang.String r0 = r0.a
            boolean r0 = com.google.android.gms.measurement.internal.ca.G(r0, r5)
            if (r1 == 0) goto L75
            if (r0 != 0) goto L65
            goto L75
        L65:
            com.google.android.gms.measurement.internal.a5 r4 = r3.a
            com.google.android.gms.measurement.internal.r3 r4 = r4.d()
            com.google.android.gms.measurement.internal.p3 r4 = r4.t()
            java.lang.String r5 = "setCurrentScreen cannot be called with the same class and name"
            r4.a(r5)
            return
        L75:
            r0 = 100
            if (r5 == 0) goto La3
            int r1 = r5.length()
            if (r1 <= 0) goto L8b
            int r1 = r5.length()
            com.google.android.gms.measurement.internal.a5 r2 = r3.a
            r2.z()
            if (r1 > r0) goto L8b
            goto La3
        L8b:
            com.google.android.gms.measurement.internal.a5 r4 = r3.a
            com.google.android.gms.measurement.internal.r3 r4 = r4.d()
            com.google.android.gms.measurement.internal.p3 r4 = r4.t()
            int r5 = r5.length()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r6 = "Invalid screen name length in setCurrentScreen. Length"
            r4.b(r6, r5)
            return
        La3:
            if (r6 == 0) goto Lcf
            int r1 = r6.length()
            if (r1 <= 0) goto Lb7
            int r1 = r6.length()
            com.google.android.gms.measurement.internal.a5 r2 = r3.a
            r2.z()
            if (r1 > r0) goto Lb7
            goto Lcf
        Lb7:
            com.google.android.gms.measurement.internal.a5 r4 = r3.a
            com.google.android.gms.measurement.internal.r3 r4 = r4.d()
            com.google.android.gms.measurement.internal.p3 r4 = r4.t()
            int r5 = r6.length()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r6 = "Invalid class name length in setCurrentScreen. Length"
            r4.b(r6, r5)
            return
        Lcf:
            com.google.android.gms.measurement.internal.a5 r0 = r3.a
            com.google.android.gms.measurement.internal.r3 r0 = r0.d()
            com.google.android.gms.measurement.internal.p3 r0 = r0.w()
            if (r5 != 0) goto Lde
            java.lang.String r1 = "null"
            goto Ldf
        Lde:
            r1 = r5
        Ldf:
            java.lang.String r2 = "Setting current screen to name, class"
            r0.c(r2, r1, r6)
            com.google.android.gms.measurement.internal.k7 r0 = new com.google.android.gms.measurement.internal.k7
            com.google.android.gms.measurement.internal.a5 r1 = r3.a
            com.google.android.gms.measurement.internal.ca r1 = r1.G()
            long r1 = r1.h0()
            r0.<init>(r5, r6, r1)
            java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.k7> r5 = r3.f
            r5.put(r4, r0)
            r5 = 1
            r3.o(r4, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.r7.v(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    public final k7 w() {
        return this.c;
    }

    public final void y(String str, k7 k7Var) {
        h();
        synchronized (this) {
            String str2 = this.f1270m;
            if (str2 == null || str2.equals(str) || k7Var != null) {
                this.f1270m = str;
            }
        }
    }

    public final void z(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.a.z().C() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new k7(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }
}
