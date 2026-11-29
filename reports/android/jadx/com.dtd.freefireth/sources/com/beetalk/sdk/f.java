package com.beetalk.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import com.beetalk.sdk.b;
import com.facebook.j;
import java.util.Arrays;

/* loaded from: classes.dex */
public class f extends e {
    private final com.facebook.j b;

    class a implements com.facebook.l<com.facebook.login.r> {
        final /* synthetic */ Activity a;

        a(Activity activity) {
            this.a = activity;
        }

        @Override // com.facebook.l
        public void a() {
            f.this.k(new com.beetalk.sdk.v.a("user_cancelled"), this.a);
        }

        @Override // com.facebook.l
        public void b(com.facebook.n nVar) {
            if (nVar == null) {
                f.this.k(new com.beetalk.sdk.v.a("Login Failed for some reason"), this.a);
            } else {
                f.this.k(nVar, this.a);
            }
            Object[] objArr = new Object[1];
            objArr[0] = nVar != null ? nVar.getLocalizedMessage() : "exception is null";
            com.beetalk.sdk.x.a.c("FB login fail CLOSED_LOGIN_FAILED, exception: ", objArr);
        }

        @Override // com.facebook.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(com.facebook.login.r rVar) {
            if (rVar.a() != null) {
                f.this.m();
            }
        }
    }

    private class b extends AsyncTask<String, Void, b.e> {
        private b() {
        }

        /* synthetic */ b(f fVar, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b.e doInBackground(String... strArr) {
            String str = strArr[0];
            f fVar = f.this;
            return fVar.j(str, fVar.a.i());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(b.e eVar) {
            f.this.l(eVar);
        }
    }

    public f(com.beetalk.sdk.b bVar) {
        super(bVar);
        com.facebook.j jVarA = j.a.a();
        this.b = jVarA;
        com.facebook.login.p.e().o(jVarA, new a(bVar.e().a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.beetalk.sdk.b.e j(java.lang.String r9, com.beetalk.sdk.b.c r10) throws org.json.JSONException {
        /*
            r8 = this;
            int r0 = r10.e()
            java.lang.Integer r1 = com.beetalk.sdk.p.f509i
            int r1 = r1.intValue()
            java.lang.String r2 = "://auth/"
            if (r0 != r1) goto L33
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.beetalk.sdk.p.f511k
            r0.append(r1)
            java.lang.String r1 = r10.a()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r10.a()
            java.lang.String r2 = r10.b()
            org.json.JSONObject r9 = com.beetalk.sdk.z.i.b.c(r9, r0, r1, r2)
            goto L57
        L33:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.beetalk.sdk.p.f511k
            r0.append(r1)
            java.lang.String r1 = r10.a()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r10.a()
            java.lang.String r2 = r10.b()
            org.json.JSONObject r9 = com.beetalk.sdk.z.i.b.b(r9, r0, r1, r2)
        L57:
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r9
            java.lang.String r2 = "FB login exchange token, result: "
            com.beetalk.sdk.x.a.a(r2, r1)
            com.garena.pay.android.b r1 = com.garena.pay.android.b.UNKNOWN_ERROR
            java.lang.Integer r1 = r1.c()
            int r1 = r1.intValue()
            r2 = 0
            if (r9 != 0) goto L7a
            com.garena.pay.android.b r9 = com.garena.pay.android.b.NETWORK_EXCEPTION
        L71:
            java.lang.Integer r9 = r9.c()
            int r1 = r9.intValue()
            goto Ld5
        L7a:
            java.lang.String r3 = "open_id"
            boolean r4 = r9.has(r3)
            if (r4 == 0) goto Lb3
            java.lang.String r3 = r9.getString(r3)     // Catch: org.json.JSONException -> Lae
            java.lang.String r4 = "access_token"
            java.lang.String r4 = r9.getString(r4)     // Catch: org.json.JSONException -> Lae
            java.lang.String r5 = "expiry_time"
            int r5 = r9.getInt(r5)     // Catch: org.json.JSONException -> Lae
            java.lang.String r6 = "platform"
            int r9 = r9.optInt(r6)     // Catch: org.json.JSONException -> Lae
            com.beetalk.sdk.u.a r6 = new com.beetalk.sdk.u.a     // Catch: org.json.JSONException -> Lae
            com.beetalk.sdk.u.l r7 = com.beetalk.sdk.u.l.FACEBOOK     // Catch: org.json.JSONException -> Lae
            r6.<init>(r4, r7, r9)     // Catch: org.json.JSONException -> Lae
            if (r9 != r0) goto La6
            com.beetalk.sdk.u.l r0 = com.beetalk.sdk.u.l.GARENA_NATIVE_ANDROID     // Catch: org.json.JSONException -> Lae
            r6.o(r0)     // Catch: org.json.JSONException -> Lae
        La6:
            r6.k(r5)     // Catch: org.json.JSONException -> Lae
            com.beetalk.sdk.b$e r2 = com.beetalk.sdk.b.e.c(r10, r6, r3, r9)     // Catch: org.json.JSONException -> Lae
            goto Ld5
        Lae:
            r9 = move-exception
            com.beetalk.sdk.x.a.b(r9)
            goto Ld5
        Lb3:
            java.lang.String r0 = "error"
            java.lang.String r9 = r9.optString(r0)
            java.lang.String r0 = "error_user_ban"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto Lc4
            com.garena.pay.android.b r9 = com.garena.pay.android.b.ERROR_USER_BANNED
            goto L71
        Lc4:
            java.lang.String r0 = "invalid_grant"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto Ld2
            com.facebook.a.r(r2)
            com.garena.pay.android.b r9 = com.garena.pay.android.b.ACCESS_TOKEN_INVALID_GRANT
            goto L71
        Ld2:
            com.garena.pay.android.b r9 = com.garena.pay.android.b.ACCESS_TOKEN_EXCHANGE_FAILED
            goto L71
        Ld5:
            if (r2 != 0) goto Ldb
            com.beetalk.sdk.b$e r2 = com.beetalk.sdk.b.e.a(r10, r1)
        Ldb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.f.j(java.lang.String, com.beetalk.sdk.b$c):com.beetalk.sdk.b$e");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Exception exc, Activity activity) {
        com.beetalk.sdk.x.a.c("FB login failed, exception: ", exc.getLocalizedMessage());
        this.a.k(b.e.a(this.a.i(), (exc instanceof com.beetalk.sdk.v.a ? "user_cancelled".equalsIgnoreCase(exc.getMessage()) ? com.garena.pay.android.b.USER_CANCELLED : com.garena.pay.android.b.LOGIN_FAILED : com.garena.pay.android.b.UNKNOWN_ERROR).c().intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(b.e eVar) {
        if (eVar != null && eVar.b != null) {
            g gVarY = g.y();
            if (this.a.i().e() == p.f509i.intValue()) {
                gVarY = g.w();
            } else if (this.a.i().e() == p.f508h.intValue()) {
                gVarY = g.x();
            }
            if (gVarY != null) {
                gVarY.v().l(eVar.b);
            }
        }
        this.a.k(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.beetalk.sdk.x.a.i("Starting Token Exchange for Facebook", new Object[0]);
        com.facebook.a aVarD = com.facebook.a.d();
        if (aVarD != null) {
            new b(this, null).execute(aVarD.m());
        } else {
            this.a.k(b.e.a(this.a.i(), com.garena.pay.android.b.SESSION_NOT_INITIALIZED.c().intValue()));
        }
    }

    @Override // com.beetalk.sdk.e
    boolean d(int i2, int i3, Intent intent, b.c cVar) {
        com.facebook.j jVar = this.b;
        if (jVar != null) {
            jVar.a(i2, i3, intent);
            return true;
        }
        l(b.e.a(cVar, com.garena.pay.android.b.SESSION_NOT_INITIALIZED.c().intValue()));
        return true;
    }

    @Override // com.beetalk.sdk.e
    boolean e(b.c cVar) {
        com.beetalk.sdk.x.a.a("start FB Auth", new Object[0]);
        if (cVar == null) {
            return false;
        }
        com.facebook.a aVarD = com.facebook.a.d();
        if (aVarD != null && !aVarD.p()) {
            m();
            return true;
        }
        com.facebook.login.p.e().j(this.a.e().a(), Arrays.asList("public_profile", "user_friends", "email"));
        return true;
    }
}
