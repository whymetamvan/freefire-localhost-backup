package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class j0 extends x {
    protected j0() {
        this.a.add(n0.FOR_IN);
        this.a.add(n0.FOR_IN_CONST);
        this.a.add(n0.FOR_IN_LET);
        this.a.add(n0.FOR_LET);
        this.a.add(n0.FOR_OF);
        this.a.add(n0.FOR_OF_CONST);
        this.a.add(n0.FOR_OF_LET);
        this.a.add(n0.WHILE);
    }

    private static q c(h0 h0Var, q qVar, q qVar2) {
        return e(h0Var, qVar.h(), qVar2);
    }

    private static q d(h0 h0Var, q qVar, q qVar2) {
        if (qVar instanceof Iterable) {
            return e(h0Var, ((Iterable) qVar).iterator(), qVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    private static q e(h0 h0Var, Iterator<q> it, q qVar) {
        if (it != null) {
            while (it.hasNext()) {
                q qVarB = h0Var.a(it.next()).b((f) qVar);
                if (qVarB instanceof h) {
                    h hVar = (h) qVarB;
                    if ("break".equals(hVar.e())) {
                        return q.x;
                    }
                    if ("return".equals(hVar.e())) {
                        return hVar;
                    }
                }
            }
        }
        return q.x;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02b4  */
    @Override // com.google.android.gms.internal.measurement.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.q a(java.lang.String r11, com.google.android.gms.internal.measurement.v4 r12, java.util.List<com.google.android.gms.internal.measurement.q> r13) {
        /*
            Method dump skipped, instructions count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.j0.a(java.lang.String, com.google.android.gms.internal.measurement.v4, java.util.List):com.google.android.gms.internal.measurement.q");
    }
}
