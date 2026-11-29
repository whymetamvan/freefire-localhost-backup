package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a0 extends x {
    protected a0() {
        this.a.add(n0.APPLY);
        this.a.add(n0.BLOCK);
        this.a.add(n0.BREAK);
        this.a.add(n0.CASE);
        this.a.add(n0.DEFAULT);
        this.a.add(n0.CONTINUE);
        this.a.add(n0.DEFINE_FUNCTION);
        this.a.add(n0.FN);
        this.a.add(n0.IF);
        this.a.add(n0.QUOTE);
        this.a.add(n0.RETURN);
        this.a.add(n0.SWITCH);
        this.a.add(n0.TERNARY);
    }

    private static q c(v4 v4Var, List<q> list) {
        v5.b(n0.FN.name(), 2, list);
        q qVarA = v4Var.a(list.get(0));
        q qVarA2 = v4Var.a(list.get(1));
        if (!(qVarA2 instanceof f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", qVarA2.getClass().getCanonicalName()));
        }
        List<q> listR = ((f) qVarA2).r();
        List<q> arrayList = new ArrayList<>();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new p(qVarA.b(), listR, arrayList, v4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0123, code lost:
    
        if (r9.equals("continue") == false) goto L65;
     */
    @Override // com.google.android.gms.internal.measurement.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.q a(java.lang.String r9, com.google.android.gms.internal.measurement.v4 r10, java.util.List<com.google.android.gms.internal.measurement.q> r11) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.a0.a(java.lang.String, com.google.android.gms.internal.measurement.v4, java.util.List):com.google.android.gms.internal.measurement.q");
    }
}
