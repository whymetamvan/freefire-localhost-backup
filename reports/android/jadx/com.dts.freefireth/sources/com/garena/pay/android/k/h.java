package com.garena.pay.android.k;

import android.view.View;
import com.garena.pay.android.k.c;
import java.util.HashMap;

/* loaded from: classes.dex */
public class h {
    public static b a;
    private static c b;

    class a implements c.b {
        final /* synthetic */ HashMap a;

        a(HashMap map) {
            this.a = map;
        }

        @Override // com.garena.pay.android.k.c.b
        public void a() {
            h.a.a();
        }

        @Override // com.garena.pay.android.k.c.b
        public void b(Object obj) {
            b bVar;
            String str = (String) obj;
            if (str == null || (bVar = h.a) == null) {
                return;
            }
            bVar.b((com.garena.pay.android.e) this.a.get(str));
        }
    }

    public interface b {
        void a();

        void b(com.garena.pay.android.e eVar);
    }

    public static void a(boolean z) {
        c cVar = b;
        if (cVar != null) {
            cVar.g(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.app.Activity r9, java.util.HashMap<java.lang.String, com.garena.pay.android.e> r10) {
        /*
            com.garena.pay.android.k.c r0 = com.garena.pay.android.k.h.b
            if (r0 == 0) goto L8
            r1 = 0
            r0.g(r1)
        L8:
            com.garena.pay.android.k.c r0 = new com.garena.pay.android.k.c
            r0.<init>(r9)
            com.garena.pay.android.k.h.b = r0
            int r1 = j.c.b.g.f1944i
            java.lang.String r1 = com.garena.pay.android.j.d.b(r9, r1)
            r0.k(r1)
            java.util.Set r0 = r10.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r1 = r1.getValue()
            com.garena.pay.android.e r1 = (com.garena.pay.android.e) r1
            java.lang.String r2 = r1.j()
            com.garena.pay.android.data.GGPayment$PaymentChannel r3 = r1.l()
            int r3 = r3.getFlag()
            r4 = r3 & 1
            r5 = 1
            if (r4 != r5) goto L52
            int r3 = j.c.b.g.c
        L4c:
            java.lang.String r3 = com.garena.pay.android.j.d.b(r9, r3)
        L50:
            r7 = r3
            goto L65
        L52:
            r4 = r3 & 2
            r5 = 2
            if (r4 != r5) goto L5a
            int r3 = j.c.b.g.b
            goto L4c
        L5a:
            r3 = r3 & 4
            r4 = 4
            if (r3 != r4) goto L62
            int r3 = j.c.b.g.d
            goto L4c
        L62:
            java.lang.String r3 = ""
            goto L50
        L65:
            java.lang.String r4 = r1.i(r9)
            boolean r2 = com.garena.pay.android.j.d.d(r2)
            com.garena.pay.android.k.c r3 = com.garena.pay.android.k.h.b
            if (r2 != 0) goto L7f
            java.lang.String r5 = r1.j()
            int r1 = j.c.b.g.f1942g
            java.lang.String r6 = com.garena.pay.android.j.d.b(r9, r1)
            r3.e(r4, r5, r6, r7, r8)
            goto L20
        L7f:
            int r5 = r1.k()
            int r1 = j.c.b.g.f1942g
            java.lang.String r6 = com.garena.pay.android.j.d.b(r9, r1)
            r3.d(r4, r5, r6, r7, r8)
            goto L20
        L8d:
            com.garena.pay.android.k.c r9 = com.garena.pay.android.k.h.b
            com.garena.pay.android.k.h$a r0 = new com.garena.pay.android.k.h$a
            r0.<init>(r10)
            r9.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.pay.android.k.h.b(android.app.Activity, java.util.HashMap):void");
    }

    public static void c(b bVar) {
        a = bVar;
    }

    public static void d(View view) {
        b.j(8);
        b.f();
        b.l(view);
    }
}
