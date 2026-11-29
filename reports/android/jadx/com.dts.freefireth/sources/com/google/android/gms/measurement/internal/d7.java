package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.kd;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class d7 extends f4 {
    protected c7 c;
    private b6 d;
    private final Set<c6> e;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference<String> f1183g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f1184h;

    /* renamed from: i, reason: collision with root package name */
    private g f1185i;

    /* renamed from: j, reason: collision with root package name */
    private int f1186j;

    /* renamed from: k, reason: collision with root package name */
    private final AtomicLong f1187k;

    /* renamed from: l, reason: collision with root package name */
    private long f1188l;

    /* renamed from: m, reason: collision with root package name */
    private int f1189m;

    /* renamed from: n, reason: collision with root package name */
    final la f1190n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f1191o;
    private final ba p;

    protected d7(a5 a5Var) {
        super(a5Var);
        this.e = new CopyOnWriteArraySet();
        this.f1184h = new Object();
        this.f1191o = true;
        this.p = new s6(this);
        this.f1183g = new AtomicReference<>();
        this.f1185i = new g(null, null);
        this.f1186j = 100;
        this.f1188l = -1L;
        this.f1189m = 100;
        this.f1187k = new AtomicLong(0L);
        this.f1190n = new la(a5Var);
    }

    static /* synthetic */ void J(d7 d7Var, g gVar, int i2, long j2, boolean z, boolean z2) {
        d7Var.h();
        d7Var.j();
        if (j2 <= d7Var.f1188l && g.m(d7Var.f1189m, i2)) {
            d7Var.a.d().u().b("Dropped out-of-date consent setting, proposed settings", gVar);
            return;
        }
        h4 h4VarA = d7Var.a.A();
        a5 a5Var = h4VarA.a;
        h4VarA.h();
        if (!h4VarA.s(i2)) {
            d7Var.a.d().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i2));
            return;
        }
        SharedPreferences.Editor editorEdit = h4VarA.p().edit();
        editorEdit.putString("consent_settings", gVar.d());
        editorEdit.putInt("consent_source", i2);
        editorEdit.apply();
        d7Var.f1188l = j2;
        d7Var.f1189m = i2;
        d7Var.a.R().J(z);
        if (z2) {
            d7Var.a.R().T(new AtomicReference<>());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(Boolean bool, boolean z) {
        h();
        j();
        this.a.d().v().b("Setting app measurement enabled (FE)", bool);
        this.a.A().q(bool);
        if (z) {
            h4 h4VarA = this.a.A();
            a5 a5Var = h4VarA.a;
            h4VarA.h();
            SharedPreferences.Editor editorEdit = h4VarA.p().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.a.n() || !(bool == null || bool.booleanValue())) {
            M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        Long lValueOf;
        h();
        String strA = this.a.A().f1216m.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(true != "true".equals(strA) ? 0L : 1L);
            }
            p("app", "_npa", lValueOf, this.a.e().a());
        }
        if (!this.a.k() || !this.f1191o) {
            this.a.d().v().a("Updating Scion state (FE)");
            this.a.R().I();
            return;
        }
        this.a.d().v().a("Recording app launch after enabling measurement for the first time (FE)");
        u();
        kd.a();
        if (this.a.z().w(null, f3.o0)) {
            this.a.C().d.a();
        }
        this.a.f().r(new i6(this));
    }

    public final void A(Bundle bundle, long j2) {
        com.google.android.gms.common.internal.q.k(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.a.d().r().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        com.google.android.gms.common.internal.q.k(bundle2);
        x5.b(bundle2, "app_id", String.class, null);
        x5.b(bundle2, "origin", String.class, null);
        x5.b(bundle2, "name", String.class, null);
        x5.b(bundle2, "value", Object.class, null);
        x5.b(bundle2, "trigger_event_name", String.class, null);
        x5.b(bundle2, "trigger_timeout", Long.class, 0L);
        x5.b(bundle2, "timed_out_event_name", String.class, null);
        x5.b(bundle2, "timed_out_event_params", Bundle.class, null);
        x5.b(bundle2, "triggered_event_name", String.class, null);
        x5.b(bundle2, "triggered_event_params", Bundle.class, null);
        x5.b(bundle2, "time_to_live", Long.class, 0L);
        x5.b(bundle2, "expired_event_name", String.class, null);
        x5.b(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.q.g(bundle2.getString("name"));
        com.google.android.gms.common.internal.q.g(bundle2.getString("origin"));
        com.google.android.gms.common.internal.q.k(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j2);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.a.G().q0(string) != 0) {
            this.a.d().o().b("Invalid conditional user property name", this.a.H().r(string));
            return;
        }
        if (this.a.G().x(string, obj) != 0) {
            this.a.d().o().c("Invalid conditional user property value", this.a.H().r(string), obj);
            return;
        }
        Object objY = this.a.G().y(string, obj);
        if (objY == null) {
            this.a.d().o().c("Unable to normalize conditional user property value", this.a.H().r(string), obj);
            return;
        }
        x5.a(bundle2, objY);
        long j3 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.a.z();
            if (j3 > 15552000000L || j3 < 1) {
                this.a.d().o().c("Invalid conditional user property timeout", this.a.H().r(string), Long.valueOf(j3));
                return;
            }
        }
        long j4 = bundle2.getLong("time_to_live");
        this.a.z();
        if (j4 > 15552000000L || j4 < 1) {
            this.a.d().o().c("Invalid conditional user property time to live", this.a.H().r(string), Long.valueOf(j4));
        } else {
            this.a.f().r(new n6(this, bundle2));
        }
    }

    public final void B(String str, String str2, Bundle bundle) {
        long jA = this.a.e().a();
        com.google.android.gms.common.internal.q.g(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.a.f().r(new o6(this, bundle2));
    }

    public final ArrayList<Bundle> C(String str, String str2) {
        if (this.a.f().o()) {
            this.a.d().o().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        this.a.a();
        if (ta.a()) {
            this.a.d().o().a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.f().s(atomicReference, 5000L, "get conditional user properties", new q6(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return ca.Y(list);
        }
        this.a.d().o().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList<>();
    }

    public final Map<String, Object> D(String str, String str2, boolean z) {
        p3 p3VarO;
        String str3;
        if (this.a.f().o()) {
            p3VarO = this.a.d().o();
            str3 = "Cannot get user properties from analytics worker thread";
        } else {
            this.a.a();
            if (!ta.a()) {
                AtomicReference atomicReference = new AtomicReference();
                this.a.f().s(atomicReference, 5000L, "get user properties", new r6(this, atomicReference, null, str, str2, z));
                List<y9> list = (List) atomicReference.get();
                if (list == null) {
                    this.a.d().o().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
                    return Collections.emptyMap();
                }
                h.f.a aVar = new h.f.a(list.size());
                for (y9 y9Var : list) {
                    Object objF = y9Var.f();
                    if (objF != null) {
                        aVar.put(y9Var.b, objF);
                    }
                }
                return aVar;
            }
            p3VarO = this.a.d().o();
            str3 = "Cannot get user properties from main thread";
        }
        p3VarO.a(str3);
        return Collections.emptyMap();
    }

    public final String E() {
        k7 k7VarW = this.a.Q().w();
        if (k7VarW != null) {
            return k7VarW.a;
        }
        return null;
    }

    public final String F() {
        k7 k7VarW = this.a.Q().w();
        if (k7VarW != null) {
            return k7VarW.b;
        }
        return null;
    }

    public final String G() {
        if (this.a.L() != null) {
            return this.a.L();
        }
        try {
            return j7.a(this.a.c(), "google_app_id", this.a.P());
        } catch (IllegalStateException e) {
            this.a.d().o().b("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    final /* synthetic */ void H(Bundle bundle) {
        if (bundle == null) {
            this.a.A().w.b(new Bundle());
            return;
        }
        Bundle bundleA = this.a.A().w.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.a.G().t0(obj)) {
                    this.a.G().A(this.p, null, 27, null, null, 0, this.a.z().w(null, f3.w0));
                }
                this.a.d().t().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (ca.F(str)) {
                this.a.d().t().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                ca caVarG = this.a.G();
                this.a.z();
                if (caVarG.u0("param", str, 100, obj)) {
                    this.a.G().z(bundleA, str, obj);
                }
            }
        }
        this.a.G();
        int iM = this.a.z().m();
        if (bundleA.size() > iM) {
            int i2 = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i2++;
                if (i2 > iM) {
                    bundleA.remove(str2);
                }
            }
            this.a.G().A(this.p, null, 26, null, null, 0, this.a.z().w(null, f3.w0));
            this.a.d().t().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.a.A().w.b(bundleA);
        this.a.R().o(bundleA);
    }

    public final void N() {
        if (!(this.a.c().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) this.a.c().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    public final Boolean O() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.a.f().s(atomicReference, 15000L, "boolean test flag value", new p6(this, atomicReference));
    }

    public final String P() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.a.f().s(atomicReference, 15000L, "String test flag value", new t6(this, atomicReference));
    }

    public final Long Q() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.a.f().s(atomicReference, 15000L, "long test flag value", new u6(this, atomicReference));
    }

    public final Integer R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.a.f().s(atomicReference, 15000L, "int test flag value", new v6(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.a.f().s(atomicReference, 15000L, "double test flag value", new w6(this, atomicReference));
    }

    public final void T(Boolean bool) {
        j();
        this.a.f().r(new x6(this, bool));
    }

    public final void U(Bundle bundle, int i2, long j2) {
        j();
        String strA = g.a(bundle);
        if (strA != null) {
            this.a.d().t().b("Ignoring invalid consent setting", strA);
            this.a.d().t().a("Valid consent values are 'granted', 'denied'");
        }
        V(g.b(bundle), i2, j2);
    }

    public final void V(g gVar, int i2, long j2) {
        boolean z;
        boolean z2;
        g gVar2;
        boolean z3;
        j();
        if (i2 != -10 && gVar.e() == null && gVar.g() == null) {
            this.a.d().t().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.f1184h) {
            z = true;
            z2 = false;
            if (g.m(i2, this.f1186j)) {
                boolean zI = gVar.i(this.f1185i);
                if (gVar.h() && !this.f1185i.h()) {
                    z2 = true;
                }
                g gVarL = gVar.l(this.f1185i);
                this.f1185i = gVarL;
                this.f1186j = i2;
                gVar2 = gVarL;
                z3 = z2;
                z2 = zI;
            } else {
                gVar2 = gVar;
                z3 = false;
                z = false;
            }
        }
        if (!z) {
            this.a.d().u().b("Ignoring lower-priority consent settings, proposed settings", gVar2);
            return;
        }
        long andIncrement = this.f1187k.getAndIncrement();
        if (z2) {
            this.f1183g.set(null);
            this.a.f().t(new y6(this, gVar2, j2, i2, andIncrement, z3));
        } else if (i2 == 30 || i2 == -10) {
            this.a.f().t(new z6(this, gVar2, i2, andIncrement, z3));
        } else {
            this.a.f().r(new a7(this, gVar2, i2, andIncrement, z3));
        }
    }

    final void W(g gVar) {
        h();
        boolean z = (gVar.h() && gVar.f()) || this.a.R().v();
        if (z != this.a.n()) {
            this.a.m(z);
            h4 h4VarA = this.a.A();
            a5 a5Var = h4VarA.a;
            h4VarA.h();
            Boolean boolValueOf = h4VarA.p().contains("measurement_enabled_from_api") ? Boolean.valueOf(h4VarA.p().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                L(Boolean.valueOf(z), false);
            }
        }
    }

    public final void X(String str, String str2, Bundle bundle) {
        a0(str, str2, bundle, true, true, this.a.e().a());
    }

    final void Y(String str, String str2, long j2, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        h();
        Z(str, str2, j2, bundle, true, this.d == null || ca.F(str2), false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void Z(java.lang.String r20, java.lang.String r21, long r22, android.os.Bundle r24, boolean r25, boolean r26, boolean r27, java.lang.String r28) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d7.Z(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    public final void a0(String str, String str2, Bundle bundle, boolean z, boolean z2, long j2) {
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (this.a.z().w(null, f3.s0) && ca.G(str2, "screen_view")) {
            this.a.Q().u(bundle2, j2);
            return;
        }
        b0(str3, str2, j2, bundle2, z2, !z2 || this.d == null || ca.F(str2), !z, null);
    }

    protected final void b0(String str, String str2, long j2, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i2 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i2 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i2];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i2] = new Bundle((Bundle) parcelable);
                        }
                        i2++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i2 < list.size()) {
                        Object obj2 = list.get(i2);
                        if (obj2 instanceof Bundle) {
                            list.set(i2, new Bundle((Bundle) obj2));
                        }
                        i2++;
                    }
                }
            }
        }
        this.a.f().r(new k6(this, str, str2, j2, bundle2, z, z2, z3, str3));
    }

    public final void c0(String str, String str2, Object obj, boolean z) {
        d0("auto", str2, obj, true, this.a.e().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(java.lang.String r18, java.lang.String r19, java.lang.Object r20, boolean r21, long r22) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d7.d0(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }

    @Override // com.google.android.gms.measurement.internal.f4
    protected final boolean m() {
        return false;
    }

    final void o(String str, String str2, long j2, Object obj) {
        this.a.f().r(new l6(this, str, str2, obj, j2));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void p(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.q.g(r9)
            com.google.android.gms.common.internal.q.g(r10)
            r8.h()
            r8.j()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L61
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L4f
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L4f
            r10 = 1
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            java.lang.String r0 = "false"
            boolean r11 = r0.equals(r11)
            r2 = 1
            if (r10 == r11) goto L37
            r10 = 0
            goto L38
        L37:
            r10 = r2
        L38:
            java.lang.Long r11 = java.lang.Long.valueOf(r10)
            com.google.android.gms.measurement.internal.a5 r10 = r8.a
            com.google.android.gms.measurement.internal.h4 r10 = r10.A()
            com.google.android.gms.measurement.internal.g4 r10 = r10.f1216m
            long r4 = r11.longValue()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L5b
            java.lang.String r0 = "true"
            goto L5b
        L4f:
            if (r11 != 0) goto L61
            com.google.android.gms.measurement.internal.a5 r10 = r8.a
            com.google.android.gms.measurement.internal.h4 r10 = r10.A()
            com.google.android.gms.measurement.internal.g4 r10 = r10.f1216m
            java.lang.String r0 = "unset"
        L5b:
            r10.b(r0)
            r6 = r11
            r3 = r1
            goto L63
        L61:
            r3 = r10
            r6 = r11
        L63:
            com.google.android.gms.measurement.internal.a5 r10 = r8.a
            boolean r10 = r10.k()
            if (r10 != 0) goto L7b
            com.google.android.gms.measurement.internal.a5 r9 = r8.a
            com.google.android.gms.measurement.internal.r3 r9 = r9.d()
            com.google.android.gms.measurement.internal.p3 r9 = r9.w()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.a(r10)
            return
        L7b:
            com.google.android.gms.measurement.internal.a5 r10 = r8.a
            boolean r10 = r10.q()
            if (r10 != 0) goto L84
            return
        L84:
            com.google.android.gms.measurement.internal.y9 r10 = new com.google.android.gms.measurement.internal.y9
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.a5 r9 = r8.a
            com.google.android.gms.measurement.internal.r8 r9 = r9.R()
            r9.R(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d7.p(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final String q() {
        return this.f1183g.get();
    }

    final void r(String str) {
        this.f1183g.set(str);
    }

    public final void s(long j2) {
        this.f1183g.set(null);
        this.a.f().r(new m6(this, j2));
    }

    final void t(long j2, boolean z) {
        h();
        j();
        this.a.d().v().a("Resetting analytics data (FE)");
        g9 g9VarC = this.a.C();
        g9VarC.h();
        f9 f9Var = g9VarC.d;
        g9VarC.e.c();
        boolean zK = this.a.k();
        h4 h4VarA = this.a.A();
        h4VarA.e.b(j2);
        if (!TextUtils.isEmpty(h4VarA.a.A().t.a())) {
            h4VarA.t.b(null);
        }
        kd.a();
        f fVarZ = h4VarA.a.z();
        d3<Boolean> d3Var = f3.o0;
        if (fVarZ.w(null, d3Var)) {
            h4VarA.f1218o.b(0L);
        }
        if (!h4VarA.a.z().A()) {
            h4VarA.u(!zK);
        }
        h4VarA.u.b(null);
        h4VarA.v.b(0L);
        h4VarA.w.b(null);
        if (z) {
            this.a.R().S();
        }
        kd.a();
        if (this.a.z().w(null, d3Var)) {
            this.a.C().d.a();
        }
        this.f1191o = !zK;
    }

    public final void u() {
        h();
        j();
        if (this.a.q()) {
            if (this.a.z().w(null, f3.b0)) {
                f fVarZ = this.a.z();
                fVarZ.a.a();
                Boolean boolY = fVarZ.y("google_analytics_deferred_deep_link_enabled");
                if (boolY != null && boolY.booleanValue()) {
                    this.a.d().v().a("Deferred Deep Link feature enabled.");
                    this.a.f().r(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.f6
                        private final d7 a;

                        {
                            this.a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            d7 d7Var = this.a;
                            d7Var.h();
                            if (d7Var.a.A().r.a()) {
                                d7Var.a.d().v().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = d7Var.a.A().s.a();
                            d7Var.a.A().s.b(1 + jA);
                            d7Var.a.z();
                            if (jA < 5) {
                                d7Var.a.r();
                            } else {
                                d7Var.a.d().r().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                d7Var.a.A().r.b(true);
                            }
                        }
                    });
                }
            }
            this.a.R().V();
            this.f1191o = false;
            h4 h4VarA = this.a.A();
            h4VarA.h();
            String string = h4VarA.p().getString("previous_os_version", null);
            h4VarA.a.S().l();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = h4VarA.p().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.a.S().l();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            X("auto", "_ou", bundle);
        }
    }

    public final void v(b6 b6Var) {
        b6 b6Var2;
        h();
        j();
        if (b6Var != null && b6Var != (b6Var2 = this.d)) {
            com.google.android.gms.common.internal.q.o(b6Var2 == null, "EventInterceptor already set.");
        }
        this.d = b6Var;
    }

    public final void w(c6 c6Var) {
        j();
        com.google.android.gms.common.internal.q.k(c6Var);
        if (this.e.add(c6Var)) {
            return;
        }
        this.a.d().r().a("OnEventListener already registered");
    }

    public final void x(c6 c6Var) {
        j();
        com.google.android.gms.common.internal.q.k(c6Var);
        if (this.e.remove(c6Var)) {
            return;
        }
        this.a.d().r().a("OnEventListener had not been registered");
    }

    public final int y(String str) {
        com.google.android.gms.common.internal.q.g(str);
        this.a.z();
        return 25;
    }

    public final void z(Bundle bundle) {
        A(bundle, this.a.e().a());
    }
}
