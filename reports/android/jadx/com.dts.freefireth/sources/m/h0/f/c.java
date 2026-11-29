package m.h0.f;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import l.d0.p;
import l.y.c.f;
import l.y.c.i;
import m.b0;
import m.d0;
import m.h0.d;
import m.u;

/* loaded from: classes.dex */
public final class c {
    public static final a c = new a(null);
    private final b0 a;
    private final d0 b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f fVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean a(m.d0 r5, m.b0 r6) {
            /*
                r4 = this;
                java.lang.String r0 = "response"
                l.y.c.i.e(r5, r0)
                java.lang.String r0 = "request"
                l.y.c.i.e(r6, r0)
                int r0 = r5.l()
                r1 = 200(0xc8, float:2.8E-43)
                r2 = 0
                if (r0 == r1) goto L65
                r1 = 410(0x19a, float:5.75E-43)
                if (r0 == r1) goto L65
                r1 = 414(0x19e, float:5.8E-43)
                if (r0 == r1) goto L65
                r1 = 501(0x1f5, float:7.02E-43)
                if (r0 == r1) goto L65
                r1 = 203(0xcb, float:2.84E-43)
                if (r0 == r1) goto L65
                r1 = 204(0xcc, float:2.86E-43)
                if (r0 == r1) goto L65
                r1 = 307(0x133, float:4.3E-43)
                if (r0 == r1) goto L3b
                r1 = 308(0x134, float:4.32E-43)
                if (r0 == r1) goto L65
                r1 = 404(0x194, float:5.66E-43)
                if (r0 == r1) goto L65
                r1 = 405(0x195, float:5.68E-43)
                if (r0 == r1) goto L65
                switch(r0) {
                    case 300: goto L65;
                    case 301: goto L65;
                    case 302: goto L3b;
                    default: goto L3a;
                }
            L3a:
                return r2
            L3b:
                r0 = 2
                java.lang.String r1 = "Expires"
                r3 = 0
                java.lang.String r0 = m.d0.Q(r5, r1, r3, r0, r3)
                if (r0 != 0) goto L65
                m.d r0 = r5.c()
                int r0 = r0.d()
                r1 = -1
                if (r0 != r1) goto L65
                m.d r0 = r5.c()
                boolean r0 = r0.c()
                if (r0 != 0) goto L65
                m.d r0 = r5.c()
                boolean r0 = r0.b()
                if (r0 != 0) goto L65
                return r2
            L65:
                m.d r5 = r5.c()
                boolean r5 = r5.i()
                if (r5 != 0) goto L7a
                m.d r5 = r6.b()
                boolean r5 = r5.i()
                if (r5 != 0) goto L7a
                r2 = 1
            L7a:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: m.h0.f.c.a.a(m.d0, m.b0):boolean");
        }
    }

    public static final class b {
        private final long a;
        private final b0 b;
        private final d0 c;
        private Date d;
        private String e;
        private Date f;

        /* renamed from: g, reason: collision with root package name */
        private String f2190g;

        /* renamed from: h, reason: collision with root package name */
        private Date f2191h;

        /* renamed from: i, reason: collision with root package name */
        private long f2192i;

        /* renamed from: j, reason: collision with root package name */
        private long f2193j;

        /* renamed from: k, reason: collision with root package name */
        private String f2194k;

        /* renamed from: l, reason: collision with root package name */
        private int f2195l;

        public b(long j2, b0 b0Var, d0 d0Var) {
            i.e(b0Var, "request");
            this.a = j2;
            this.b = b0Var;
            this.c = d0Var;
            this.f2195l = -1;
            if (d0Var != null) {
                this.f2192i = d0Var.g0();
                this.f2193j = d0Var.e0();
                u uVarT = d0Var.T();
                int i2 = 0;
                int size = uVarT.size();
                while (i2 < size) {
                    int i3 = i2 + 1;
                    String strC = uVarT.c(i2);
                    String strH = uVarT.h(i2);
                    if (p.l(strC, "Date", true)) {
                        this.d = m.h0.i.c.a(strH);
                        this.e = strH;
                    } else if (p.l(strC, "Expires", true)) {
                        this.f2191h = m.h0.i.c.a(strH);
                    } else if (p.l(strC, "Last-Modified", true)) {
                        this.f = m.h0.i.c.a(strH);
                        this.f2190g = strH;
                    } else if (p.l(strC, "ETag", true)) {
                        this.f2194k = strH;
                    } else if (p.l(strC, "Age", true)) {
                        this.f2195l = d.U(strH, -1);
                    }
                    i2 = i3;
                }
            }
        }

        private final long a() {
            Date date = this.d;
            long jMax = date != null ? Math.max(0L, this.f2193j - date.getTime()) : 0L;
            int i2 = this.f2195l;
            if (i2 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i2));
            }
            long j2 = this.f2193j;
            return jMax + (j2 - this.f2192i) + (this.a - j2);
        }

        private final c c() {
            if (this.c == null) {
                return new c(this.b, null);
            }
            if ((!this.b.f() || this.c.F() != null) && c.c.a(this.c, this.b)) {
                m.d dVarB = this.b.b();
                if (dVarB.h() || e(this.b)) {
                    return new c(this.b, null);
                }
                m.d dVarC = this.c.c();
                long jA = a();
                long jD = d();
                if (dVarB.d() != -1) {
                    jD = Math.min(jD, TimeUnit.SECONDS.toMillis(dVarB.d()));
                }
                long millis = 0;
                long millis2 = dVarB.f() != -1 ? TimeUnit.SECONDS.toMillis(dVarB.f()) : 0L;
                if (!dVarC.g() && dVarB.e() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(dVarB.e());
                }
                if (!dVarC.h()) {
                    long j2 = millis2 + jA;
                    if (j2 < millis + jD) {
                        d0.a aVarB0 = this.c.b0();
                        if (j2 >= jD) {
                            aVarB0.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (jA > 86400000 && f()) {
                            aVarB0.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new c(null, aVarB0.c());
                    }
                }
                String str = this.f2194k;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (this.f != null) {
                    str = this.f2190g;
                } else {
                    if (this.d == null) {
                        return new c(this.b, null);
                    }
                    str = this.e;
                }
                u.a aVarD = this.b.e().d();
                i.c(str);
                aVarD.d(str2, str);
                b0.a aVarH = this.b.h();
                aVarH.e(aVarD.e());
                return new c(aVarH.a(), this.c);
            }
            return new c(this.b, null);
        }

        private final long d() {
            Long lValueOf;
            d0 d0Var = this.c;
            i.c(d0Var);
            if (d0Var.c().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            Date date = this.f2191h;
            if (date != null) {
                Date date2 = this.d;
                lValueOf = date2 != null ? Long.valueOf(date2.getTime()) : null;
                long time = date.getTime() - (lValueOf == null ? this.f2193j : lValueOf.longValue());
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f == null || this.c.f0().j().o() != null) {
                return 0L;
            }
            Date date3 = this.d;
            lValueOf = date3 != null ? Long.valueOf(date3.getTime()) : null;
            long jLongValue = lValueOf == null ? this.f2192i : lValueOf.longValue();
            Date date4 = this.f;
            i.c(date4);
            long time2 = jLongValue - date4.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private final boolean e(b0 b0Var) {
            return (b0Var.d("If-Modified-Since") == null && b0Var.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            d0 d0Var = this.c;
            i.c(d0Var);
            return d0Var.c().d() == -1 && this.f2191h == null;
        }

        public final c b() {
            c cVarC = c();
            return (cVarC.b() == null || !this.b.b().k()) ? cVarC : new c(null, null);
        }
    }

    public c(b0 b0Var, d0 d0Var) {
        this.a = b0Var;
        this.b = d0Var;
    }

    public final d0 a() {
        return this.b;
    }

    public final b0 b() {
        return this.a;
    }
}
