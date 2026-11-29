package com.beetalk.sdk;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import com.beetalk.sdk.b;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class n extends e {

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            com.beetalk.sdk.b bVar = n.this.a;
            bVar.k(b.e.a(bVar.i(), com.garena.pay.android.b.USER_CANCELLED.c().intValue()));
        }
    }

    class b implements i.g<b.e, Void> {
        final /* synthetic */ Dialog a;

        b(Dialog dialog) {
            this.a = dialog;
        }

        @Override // i.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i.i<b.e> iVar) {
            com.beetalk.sdk.b bVar;
            b.e eVarT;
            try {
                this.a.dismiss();
            } catch (Exception unused) {
            }
            if (iVar.x()) {
                com.beetalk.sdk.x.a.b(iVar.s());
                bVar = n.this.a;
                eVarT = b.e.b(bVar.i(), "error", iVar.s().getMessage(), com.garena.pay.android.b.LOGIN_FAILED.c().intValue());
            } else {
                bVar = n.this.a;
                eVarT = iVar.t();
            }
            bVar.k(eVarT);
            return null;
        }
    }

    class c implements Callable<b.e> {
        final /* synthetic */ b.c a;
        final /* synthetic */ String b;

        c(n nVar, b.c cVar, String str) {
            this.a = cVar;
            this.b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.beetalk.sdk.b.e call() throws org.json.JSONException {
            /*
                r8 = this;
                com.garena.pay.android.b r0 = com.garena.pay.android.b.UNKNOWN_ERROR
                java.lang.Integer r0 = r0.c()
                int r0 = r0.intValue()
                com.beetalk.sdk.b$c r1 = r8.a
                int r1 = r1.e()
                java.lang.Integer r2 = com.beetalk.sdk.p.f509i
                int r2 = r2.intValue()
                if (r1 != r2) goto L25
                java.lang.String r1 = r8.b
                com.beetalk.sdk.b$c r2 = r8.a
                java.lang.String r2 = r2.a()
                org.json.JSONObject r1 = com.beetalk.sdk.z.i.b.h(r1, r2)
                goto L31
            L25:
                java.lang.String r1 = r8.b
                com.beetalk.sdk.b$c r2 = r8.a
                java.lang.String r2 = r2.a()
                org.json.JSONObject r1 = com.beetalk.sdk.z.i.b.g(r1, r2)
            L31:
                r2 = 1
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r3 = 0
                r2[r3] = r1
                java.lang.String r3 = "response: %s"
                com.beetalk.sdk.x.a.a(r3, r2)
                r2 = 0
                if (r1 != 0) goto L4a
                com.garena.pay.android.b r0 = com.garena.pay.android.b.NETWORK_EXCEPTION
            L41:
                java.lang.Integer r0 = r0.c()
                int r0 = r0.intValue()
                goto La0
            L4a:
                java.lang.String r3 = "open_id"
                boolean r4 = r1.has(r3)
                if (r4 == 0) goto L7e
                java.lang.String r3 = r1.getString(r3)     // Catch: org.json.JSONException -> L79
                java.lang.String r4 = "access_token"
                java.lang.String r4 = r1.getString(r4)     // Catch: org.json.JSONException -> L79
                java.lang.String r5 = "expiry_time"
                int r5 = r1.getInt(r5)     // Catch: org.json.JSONException -> L79
                java.lang.String r6 = "platform"
                int r1 = r1.getInt(r6)     // Catch: org.json.JSONException -> L79
                com.beetalk.sdk.u.a r6 = new com.beetalk.sdk.u.a     // Catch: org.json.JSONException -> L79
                com.beetalk.sdk.u.l r7 = com.beetalk.sdk.u.l.LINE     // Catch: org.json.JSONException -> L79
                r6.<init>(r4, r7, r1)     // Catch: org.json.JSONException -> L79
                r6.k(r5)     // Catch: org.json.JSONException -> L79
                com.beetalk.sdk.b$c r4 = r8.a     // Catch: org.json.JSONException -> L79
                com.beetalk.sdk.b$e r2 = com.beetalk.sdk.b.e.c(r4, r6, r3, r1)     // Catch: org.json.JSONException -> L79
                goto La0
            L79:
                r1 = move-exception
                com.beetalk.sdk.x.a.b(r1)
                goto La0
            L7e:
                java.lang.String r0 = "error"
                java.lang.String r0 = r1.optString(r0)
                java.lang.String r1 = "error_user_ban"
                boolean r1 = r1.equals(r0)
                if (r1 == 0) goto L8f
                com.garena.pay.android.b r0 = com.garena.pay.android.b.ERROR_USER_BANNED
                goto L41
            L8f:
                java.lang.String r1 = "invalid_grant"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L9d
                com.facebook.a.r(r2)
                com.garena.pay.android.b r0 = com.garena.pay.android.b.ACCESS_TOKEN_INVALID_GRANT
                goto L41
            L9d:
                com.garena.pay.android.b r0 = com.garena.pay.android.b.ACCESS_TOKEN_EXCHANGE_FAILED
                goto L41
            La0:
                if (r2 != 0) goto La8
                com.beetalk.sdk.b$c r1 = r8.a
                com.beetalk.sdk.b$e r2 = com.beetalk.sdk.b.e.a(r1, r0)
            La8:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.n.c.call():com.beetalk.sdk.b$e");
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j.e.b.d.values().length];
            a = iArr;
            try {
                iArr[j.e.b.d.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[j.e.b.d.CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(com.beetalk.sdk.b bVar) {
        super(bVar);
    }

    private i.i<b.e> f(String str) {
        return i.i.e(new c(this, this.a.i(), str));
    }

    private void g(String str) {
        Dialog dialog = new Dialog(this.a.f(), j.c.b.h.a);
        dialog.setContentView(j.c.b.f.d);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setOnCancelListener(new a());
        try {
            dialog.show();
        } catch (Exception unused) {
        }
        f(str).j(new b(dialog), i.i.f1903k);
    }

    @Override // com.beetalk.sdk.e
    boolean d(int i2, int i3, Intent intent, b.c cVar) {
        com.beetalk.sdk.b bVar;
        b.c cVarI;
        com.garena.pay.android.b bVar2;
        if (i2 != 33058) {
            return false;
        }
        j.e.b.i.c cVarC = j.e.b.i.b.c(intent);
        int i4 = d.a[cVarC.c().ordinal()];
        if (i4 == 1) {
            j.e.b.e eVarB = cVarC.b();
            if (eVarB != null) {
                String strA = eVarB.a().a();
                if (!TextUtils.isEmpty(strA)) {
                    com.beetalk.sdk.x.a.a("line login success, token: %s", strA);
                    g(strA);
                    return true;
                }
            }
            com.beetalk.sdk.x.a.c("line access token is null", new Object[0]);
            bVar = this.a;
            cVarI = bVar.i();
            bVar2 = com.garena.pay.android.b.LOGIN_FAILED;
        } else {
            if (i4 != 2) {
                String string = cVarC.a().toString();
                com.beetalk.sdk.x.a.a("line login failed: %s", string);
                com.beetalk.sdk.b bVar3 = this.a;
                bVar3.k(b.e.b(bVar3.i(), "error", string, com.garena.pay.android.b.LOGIN_FAILED.c().intValue()));
                return true;
            }
            com.beetalk.sdk.x.a.a("line login canceled", new Object[0]);
            bVar = this.a;
            cVarI = bVar.i();
            bVar2 = com.garena.pay.android.b.USER_CANCELLED;
        }
        bVar.k(b.e.a(cVarI, bVar2.c().intValue()));
        return true;
    }

    @Override // com.beetalk.sdk.e
    boolean e(b.c cVar) {
        com.beetalk.sdk.x.a.a("start Line Auth", new Object[0]);
        if (cVar == null) {
            return false;
        }
        try {
            this.a.e().startActivityForResult(j.e.b.i.b.b(this.a.f(), String.valueOf(com.beetalk.sdk.y.b.a(this.a.f()))), 33058);
            return true;
        } catch (Exception e) {
            com.beetalk.sdk.x.a.b(e);
            return false;
        }
    }
}
