package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class o9 extends q9 {
    private static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ o9(n9 n9Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.q9
    final void a(Object obj, long j2) {
        Object objUnmodifiableList;
        List list = (List) nb.s(obj, j2);
        if (list instanceof m9) {
            objUnmodifiableList = ((m9) list).a();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ka) && (list instanceof f9)) {
                f9 f9Var = (f9) list;
                if (f9Var.zza()) {
                    f9Var.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        nb.t(obj, j2, objUnmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    @Override // com.google.android.gms.internal.measurement.q9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final <E> void b(java.lang.Object r5, java.lang.Object r6, long r7) {
        /*
            r4 = this;
            java.lang.Object r6 = com.google.android.gms.internal.measurement.nb.s(r6, r7)
            java.util.List r6 = (java.util.List) r6
            int r0 = r6.size()
            java.lang.Object r1 = com.google.android.gms.internal.measurement.nb.s(r5, r7)
            java.util.List r1 = (java.util.List) r1
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L39
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.m9
            if (r2 == 0) goto L20
            com.google.android.gms.internal.measurement.l9 r1 = new com.google.android.gms.internal.measurement.l9
            r1.<init>(r0)
            goto L35
        L20:
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.ka
            if (r2 == 0) goto L30
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.f9
            if (r2 == 0) goto L30
            com.google.android.gms.internal.measurement.f9 r1 = (com.google.android.gms.internal.measurement.f9) r1
            com.google.android.gms.internal.measurement.f9 r0 = r1.k(r0)
            r1 = r0
            goto L35
        L30:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
        L35:
            com.google.android.gms.internal.measurement.nb.t(r5, r7, r1)
            goto L8a
        L39:
            java.lang.Class<?> r2 = com.google.android.gms.internal.measurement.o9.c
            java.lang.Class r3 = r1.getClass()
            boolean r2 = r2.isAssignableFrom(r3)
            if (r2 == 0) goto L57
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            int r3 = r3 + r0
            r2.<init>(r3)
            r2.addAll(r1)
        L52:
            com.google.android.gms.internal.measurement.nb.t(r5, r7, r2)
            r1 = r2
            goto L8a
        L57:
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.ib
            if (r2 == 0) goto L6f
            com.google.android.gms.internal.measurement.l9 r2 = new com.google.android.gms.internal.measurement.l9
            int r3 = r1.size()
            int r3 = r3 + r0
            r2.<init>(r3)
            com.google.android.gms.internal.measurement.ib r1 = (com.google.android.gms.internal.measurement.ib) r1
            int r0 = r2.size()
            r2.addAll(r0, r1)
            goto L52
        L6f:
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.ka
            if (r2 == 0) goto L8a
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.f9
            if (r2 == 0) goto L8a
            r2 = r1
            com.google.android.gms.internal.measurement.f9 r2 = (com.google.android.gms.internal.measurement.f9) r2
            boolean r3 = r2.zza()
            if (r3 != 0) goto L8a
            int r1 = r1.size()
            int r1 = r1 + r0
            com.google.android.gms.internal.measurement.f9 r1 = r2.k(r1)
            goto L35
        L8a:
            int r0 = r1.size()
            int r2 = r6.size()
            if (r0 <= 0) goto L99
            if (r2 <= 0) goto L99
            r1.addAll(r6)
        L99:
            if (r0 > 0) goto L9c
            goto L9d
        L9c:
            r6 = r1
        L9d:
            com.google.android.gms.internal.measurement.nb.t(r5, r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.o9.b(java.lang.Object, java.lang.Object, long):void");
    }
}
