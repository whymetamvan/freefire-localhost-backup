package com.beetalk.sdk.b0;

import android.app.Activity;
import android.content.Intent;
import com.vk.sdk.VKServiceActivity;
import com.vk.sdk.e;
import com.vk.sdk.g;
import com.vk.sdk.i;

/* loaded from: classes.dex */
public class a {
    private static final String[] c = {"wall", "photos", "friends", "offline"};
    private final Activity a;
    private d b;

    /* renamed from: com.beetalk.sdk.b0.a$a, reason: collision with other inner class name */
    class C0029a implements g<i.d> {
        C0029a() {
        }

        @Override // com.vk.sdk.g
        public void a(com.vk.sdk.k.c cVar) {
            com.beetalk.sdk.x.a.a("vk session check error: %s", cVar);
            if (a.this.b != null) {
                a.this.b.a(cVar);
            }
        }

        @Override // com.vk.sdk.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(i.d dVar) {
            com.beetalk.sdk.x.a.a("vk session state: %s", dVar);
            int i2 = c.a[dVar.ordinal()];
            if (i2 == 2) {
                com.beetalk.sdk.x.a.a("vk already logged in", new Object[0]);
                a aVar = a.this;
                aVar.i(aVar.a);
            } else if (i2 == 3 || i2 == 4) {
                a aVar2 = a.this;
                aVar2.h(aVar2.a);
            }
        }
    }

    class b implements g<e> {
        b() {
        }

        @Override // com.vk.sdk.g
        public void a(com.vk.sdk.k.c cVar) {
            com.beetalk.sdk.x.a.a("vk login error: %s", cVar);
            if (a.this.b != null) {
                a.this.b.a(cVar);
            }
        }

        @Override // com.vk.sdk.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(e eVar) {
            com.beetalk.sdk.x.a.a("vk login success: %s", eVar);
            if (a.this.b != null) {
                a.this.b.b();
            }
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i.d.values().length];
            a = iArr;
            try {
                iArr[i.d.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[i.d.LoggedIn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[i.d.LoggedOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[i.d.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface d {
        void a(com.vk.sdk.k.c cVar);

        void b();
    }

    public a(Activity activity) {
        this.a = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Activity activity) {
        com.beetalk.sdk.x.a.a("vk login required, start login", new Object[0]);
        i.n(activity, c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(android.app.Activity r6) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String[] r2 = com.beetalk.sdk.b0.a.c
            java.lang.String r3 = java.util.Arrays.toString(r2)
            r4 = 0
            r1[r4] = r3
            java.lang.String r3 = "vk verifying scopes: %s"
            com.beetalk.sdk.x.a.a(r3, r1)
            com.vk.sdk.e r1 = com.vk.sdk.e.b()
            if (r1 == 0) goto L1e
            boolean r1 = r1.c(r2)     // Catch: java.lang.NullPointerException -> L1e
            if (r1 == 0) goto L1e
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L30
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.String r0 = "vk scopes verified"
            com.beetalk.sdk.x.a.a(r0, r6)
            com.beetalk.sdk.b0.a$d r6 = r5.b
            if (r6 == 0) goto L3a
            r6.b()
            goto L3a
        L30:
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.String r1 = "vk scopes verification failed"
            com.beetalk.sdk.x.a.a(r1, r0)
            r5.h(r6)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.b0.a.i(android.app.Activity):void");
    }

    public boolean e(int i2, Intent intent) {
        return i.s(VKServiceActivity.c.Authorization.a(), i2, intent, new b());
    }

    public void f(d dVar) {
        this.b = dVar;
    }

    public void g() {
        i.B(this.a, new C0029a());
    }
}
