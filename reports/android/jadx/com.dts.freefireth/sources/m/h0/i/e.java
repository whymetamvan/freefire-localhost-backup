package m.h0.i;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import l.d0.p;
import m.d0;
import m.m;
import m.n;
import m.u;
import m.v;
import n.e;

/* loaded from: classes.dex */
public final class e {
    private static final n.e a;
    private static final n.e b;

    static {
        e.a aVar = n.e.d;
        a = aVar.d("\"\\");
        b = aVar.d("\t ,=");
    }

    public static final List<m.h> a(u uVar, String str) {
        l.y.c.i.e(uVar, "<this>");
        l.y.c.i.e(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = uVar.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            if (p.l(str, uVar.c(i2), true)) {
                n.b bVar = new n.b();
                bVar.I0(uVar.h(i2));
                try {
                    c(bVar, arrayList);
                } catch (EOFException e) {
                    m.h0.l.h.a.g().j("Unable to parse challenge", 5, e);
                }
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static final boolean b(d0 d0Var) {
        l.y.c.i.e(d0Var, "<this>");
        if (l.y.c.i.a(d0Var.f0().g(), "HEAD")) {
            return false;
        }
        int iL = d0Var.l();
        return (((iL >= 100 && iL < 200) || iL == 204 || iL == 304) && m.h0.d.s(d0Var) == -1 && !p.l("chunked", d0.Q(d0Var, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0079, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0079, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void c(n.b r7, java.util.List<m.h> r8) throws java.io.EOFException {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Le
            g(r7)
            java.lang.String r1 = e(r7)
            if (r1 != 0) goto Le
            return
        Le:
            boolean r2 = g(r7)
            java.lang.String r3 = e(r7)
            if (r3 != 0) goto L2c
            boolean r7 = r7.z()
            if (r7 != 0) goto L1f
            return
        L1f:
            m.h r7 = new m.h
            java.util.Map r0 = l.t.a0.d()
            r7.<init>(r1, r0)
            r8.add(r7)
            return
        L2c:
            r4 = 61
            int r5 = m.h0.d.J(r7, r4)
            boolean r6 = g(r7)
            if (r2 != 0) goto L5c
            if (r6 != 0) goto L40
            boolean r2 = r7.z()
            if (r2 == 0) goto L5c
        L40:
            m.h r2 = new m.h
            java.lang.String r4 = "="
            java.lang.String r4 = l.d0.g.p(r4, r5)
            java.lang.String r3 = l.y.c.i.k(r3, r4)
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r4 = "singletonMap<String, Str…ek + \"=\".repeat(eqCount))"
            l.y.c.i.d(r3, r4)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L5c:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = m.h0.d.J(r7, r4)
            int r5 = r5 + r6
        L66:
            if (r3 != 0) goto L77
            java.lang.String r3 = e(r7)
            boolean r5 = g(r7)
            if (r5 == 0) goto L73
            goto L79
        L73:
            int r5 = m.h0.d.J(r7, r4)
        L77:
            if (r5 != 0) goto L84
        L79:
            m.h r4 = new m.h
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        L84:
            r6 = 1
            if (r5 <= r6) goto L88
            return
        L88:
            boolean r6 = g(r7)
            if (r6 == 0) goto L8f
            return
        L8f:
            r6 = 34
            boolean r6 = h(r7, r6)
            if (r6 == 0) goto L9c
            java.lang.String r6 = d(r7)
            goto La0
        L9c:
            java.lang.String r6 = e(r7)
        La0:
            if (r6 != 0) goto La3
            return
        La3:
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lac
            return
        Lac:
            boolean r3 = g(r7)
            if (r3 != 0) goto Lb9
            boolean r3 = r7.z()
            if (r3 != 0) goto Lb9
            return
        Lb9:
            r3 = r0
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: m.h0.i.e.c(n.b, java.util.List):void");
    }

    private static final String d(n.b bVar) throws EOFException {
        if (!(bVar.readByte() == 34)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        n.b bVar2 = new n.b();
        while (true) {
            long jF0 = bVar.f0(a);
            if (jF0 == -1) {
                return null;
            }
            if (bVar.d0(jF0) == 34) {
                bVar2.h(bVar, jF0);
                bVar.readByte();
                return bVar2.o0();
            }
            if (bVar.r0() == jF0 + 1) {
                return null;
            }
            bVar2.h(bVar, jF0);
            bVar.readByte();
            bVar2.h(bVar, 1L);
        }
    }

    private static final String e(n.b bVar) {
        long jF0 = bVar.f0(b);
        if (jF0 == -1) {
            jF0 = bVar.r0();
        }
        if (jF0 != 0) {
            return bVar.i(jF0);
        }
        return null;
    }

    public static final void f(n nVar, v vVar, u uVar) {
        l.y.c.i.e(nVar, "<this>");
        l.y.c.i.e(vVar, "url");
        l.y.c.i.e(uVar, "headers");
        if (nVar == n.a) {
            return;
        }
        List<m> listE = m.f2303j.e(vVar, uVar);
        if (listE.isEmpty()) {
            return;
        }
        nVar.b(vVar, listE);
    }

    private static final boolean g(n.b bVar) throws EOFException {
        boolean z = false;
        while (!bVar.z()) {
            byte bD0 = bVar.d0(0L);
            if (bD0 != 44) {
                if (!(bD0 == 32 || bD0 == 9)) {
                    break;
                }
                bVar.readByte();
            } else {
                bVar.readByte();
                z = true;
            }
        }
        return z;
    }

    private static final boolean h(n.b bVar, byte b2) {
        return !bVar.z() && bVar.d0(0L) == b2;
    }
}
