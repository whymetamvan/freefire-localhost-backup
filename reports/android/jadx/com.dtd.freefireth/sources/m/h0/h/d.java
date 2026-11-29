package m.h0.h;

import java.io.IOException;
import m.f0;
import m.h0.h.j;
import m.h0.k.n;
import m.r;
import m.v;
import m.z;

/* loaded from: classes.dex */
public final class d {
    private final g a;
    private final m.a b;
    private final e c;
    private final r d;
    private j.b e;
    private j f;

    /* renamed from: g, reason: collision with root package name */
    private int f2201g;

    /* renamed from: h, reason: collision with root package name */
    private int f2202h;

    /* renamed from: i, reason: collision with root package name */
    private int f2203i;

    /* renamed from: j, reason: collision with root package name */
    private f0 f2204j;

    public d(g gVar, m.a aVar, e eVar, r rVar) {
        l.y.c.i.e(gVar, "connectionPool");
        l.y.c.i.e(aVar, "address");
        l.y.c.i.e(eVar, "call");
        l.y.c.i.e(rVar, "eventListener");
        this.a = gVar;
        this.b = aVar;
        this.c = eVar;
        this.d = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final m.h0.h.f b(int r15, int r16, int r17, int r18, boolean r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.h0.h.d.b(int, int, int, int, boolean):m.h0.h.f");
    }

    private final f c(int i2, int i3, int i4, int i5, boolean z, boolean z2) throws IOException {
        while (true) {
            f fVarB = b(i2, i3, i4, i5, z);
            if (fVarB.v(z2)) {
                return fVarB;
            }
            fVarB.z();
            if (this.f2204j == null) {
                j.b bVar = this.e;
                if (bVar == null ? true : bVar.b()) {
                    continue;
                } else {
                    j jVar = this.f;
                    if (!(jVar != null ? jVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    private final f0 f() {
        f fVarP;
        if (this.f2201g > 1 || this.f2202h > 1 || this.f2203i > 0 || (fVarP = this.c.p()) == null) {
            return null;
        }
        synchronized (fVarP) {
            if (fVarP.r() != 0) {
                return null;
            }
            if (m.h0.d.h(fVarP.A().a().l(), d().l())) {
                return fVarP.A();
            }
            return null;
        }
    }

    public final m.h0.i.d a(z zVar, m.h0.i.g gVar) {
        l.y.c.i.e(zVar, "client");
        l.y.c.i.e(gVar, "chain");
        try {
            return c(gVar.g(), gVar.i(), gVar.k(), zVar.A(), zVar.H(), !l.y.c.i.a(gVar.j().g(), "GET")).x(zVar, gVar);
        } catch (IOException e) {
            h(e);
            throw new i(e);
        } catch (i e2) {
            h(e2.c());
            throw e2;
        }
    }

    public final m.a d() {
        return this.b;
    }

    public final boolean e() {
        j jVar;
        boolean z = false;
        if (this.f2201g == 0 && this.f2202h == 0 && this.f2203i == 0) {
            return false;
        }
        if (this.f2204j != null) {
            return true;
        }
        f0 f0VarF = f();
        if (f0VarF != null) {
            this.f2204j = f0VarF;
            return true;
        }
        j.b bVar = this.e;
        if (bVar != null && bVar.b()) {
            z = true;
        }
        if (z || (jVar = this.f) == null) {
            return true;
        }
        return jVar.a();
    }

    public final boolean g(v vVar) {
        l.y.c.i.e(vVar, "url");
        v vVarL = this.b.l();
        return vVar.n() == vVarL.n() && l.y.c.i.a(vVar.i(), vVarL.i());
    }

    public final void h(IOException iOException) {
        l.y.c.i.e(iOException, "e");
        this.f2204j = null;
        if ((iOException instanceof n) && ((n) iOException).a == m.h0.k.b.REFUSED_STREAM) {
            this.f2201g++;
        } else if (iOException instanceof m.h0.k.a) {
            this.f2202h++;
        } else {
            this.f2203i++;
        }
    }
}
