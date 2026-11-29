package com.beetalk.sdk;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.beetalk.sdk.b;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public class GarenaAuthActivity extends Activity {
    private WebView a;
    private b.c b;
    private String c;

    class a extends WebViewClient {

        /* renamed from: com.beetalk.sdk.GarenaAuthActivity$a$a, reason: collision with other inner class name */
        class RunnableC0027a implements Runnable {
            final /* synthetic */ String a;

            RunnableC0027a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                GarenaAuthActivity.this.i(this.a);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GarenaAuthActivity.this.h(com.garena.pay.android.b.UNKNOWN_ERROR.c().intValue());
            }
        }

        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
            GarenaAuthActivity.this.j(b.e.a(GarenaAuthActivity.this.b, com.garena.pay.android.b.ACCESS_TOKEN_EXCHANGE_FAILED.c().intValue()));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.contains(p.t()) && !str.contains(GarenaAuthActivity.this.c)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            int iIndexOf = str.indexOf("code=");
            if (iIndexOf != -1) {
                String strSubstring = str.substring(iIndexOf + 5);
                com.beetalk.sdk.x.a.i("web code 1%s %s", str, strSubstring);
                com.beetalk.sdk.z.a.a().b(new RunnableC0027a(strSubstring));
            } else {
                int iIndexOf2 = str.indexOf("error=");
                if (iIndexOf2 == -1) {
                    com.beetalk.sdk.z.a.a().b(new b());
                } else if (str.substring(iIndexOf2 + 6).equals("access_denied")) {
                    GarenaAuthActivity.this.g();
                }
            }
            return true;
        }
    }

    class b implements DownloadListener {
        b() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            intent.setData(Uri.parse(str));
            GarenaAuthActivity.this.startActivity(intent);
        }
    }

    class c implements Runnable {
        final /* synthetic */ b.e a;

        c(b.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            GarenaAuthActivity.this.j(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ b.e a;

        d(b.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            GarenaAuthActivity.this.j(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        setResult(0);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i2) {
        com.beetalk.sdk.x.a.i("onAuthFailed-failed", new Object[0]);
        this.a.post(new d(b.e.a(this.b, i2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(String str) {
        com.beetalk.sdk.x.a.i("onAuthSuccess-user code %s", str);
        this.a.post(new c(k(str, this.b)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(b.e eVar) {
        if (eVar != null && eVar.b != null) {
            g gVarY = g.y();
            if (this.b.e() == p.f509i.intValue()) {
                gVarY = g.w();
            } else if (this.b.e() == p.f508h.intValue()) {
                gVarY = g.x();
            }
            if (gVarY != null) {
                gVarY.v().l(eVar.b);
            }
        }
        Intent intent = new Intent();
        intent.putExtra("garena_auth_result", eVar);
        setResult(b.e.d(eVar.a) ? 0 : -1, intent);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.beetalk.sdk.b.e k(java.lang.String r9, com.beetalk.sdk.b.c r10) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = r8.c
            java.lang.String r1 = r10.a()
            java.lang.String r2 = r10.b()
            org.json.JSONObject r9 = com.beetalk.sdk.z.i.b.d(r9, r0, r1, r2)
            com.garena.pay.android.b r0 = com.garena.pay.android.b.UNKNOWN_ERROR
            java.lang.Integer r0 = r0.c()
            int r0 = r0.intValue()
            r1 = 0
            if (r9 != 0) goto L26
            com.garena.pay.android.b r9 = com.garena.pay.android.b.NETWORK_EXCEPTION
        L1d:
            java.lang.Integer r9 = r9.c()
            int r0 = r9.intValue()
            goto L6c
        L26:
            java.lang.String r2 = "open_id"
            boolean r3 = r9.has(r2)
            if (r3 == 0) goto L69
            java.lang.String r2 = r9.getString(r2)     // Catch: org.json.JSONException -> L64
            java.lang.String r3 = "access_token"
            java.lang.String r3 = r9.getString(r3)     // Catch: org.json.JSONException -> L64
            java.lang.String r4 = "refresh_token"
            java.lang.String r4 = r9.getString(r4)     // Catch: org.json.JSONException -> L64
            java.lang.String r5 = "expiry_time"
            int r5 = r9.getInt(r5)     // Catch: org.json.JSONException -> L64
            java.lang.String r6 = "platform"
            int r9 = r9.optInt(r6)     // Catch: org.json.JSONException -> L64
            com.beetalk.sdk.u.a r6 = new com.beetalk.sdk.u.a     // Catch: org.json.JSONException -> L64
            com.beetalk.sdk.u.l r7 = com.beetalk.sdk.u.l.GARENA_WEB_ANDROID     // Catch: org.json.JSONException -> L64
            r6.<init>(r3, r7, r9)     // Catch: org.json.JSONException -> L64
            r3 = 3
            if (r9 != r3) goto L59
            com.beetalk.sdk.u.l r3 = com.beetalk.sdk.u.l.FACEBOOK     // Catch: org.json.JSONException -> L64
            r6.o(r3)     // Catch: org.json.JSONException -> L64
        L59:
            r6.n(r4)     // Catch: org.json.JSONException -> L64
            r6.k(r5)     // Catch: org.json.JSONException -> L64
            com.beetalk.sdk.b$e r1 = com.beetalk.sdk.b.e.c(r10, r6, r2, r9)     // Catch: org.json.JSONException -> L64
            goto L6c
        L64:
            r9 = move-exception
            com.beetalk.sdk.x.a.b(r9)
            goto L6c
        L69:
            com.garena.pay.android.b r9 = com.garena.pay.android.b.ACCESS_TOKEN_EXCHANGE_FAILED
            goto L1d
        L6c:
            if (r1 != 0) goto L72
            com.beetalk.sdk.b$e r1 = com.beetalk.sdk.b.e.a(r10, r0)
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.GarenaAuthActivity.k(java.lang.String, com.beetalk.sdk.b$c):com.beetalk.sdk.b$e");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i.A(this);
        WebView webView = new WebView(this);
        this.a = webView;
        webView.getSettings().setUseWideViewPort(true);
        this.a.getSettings().setLoadWithOverviewMode(true);
        this.a.getSettings().setJavaScriptEnabled(true);
        this.a.getSettings().setBuiltInZoomControls(true);
        this.a.getSettings().setDomStorageEnabled(true);
        this.a.clearCache(true);
        CookieManager.getInstance().removeAllCookie();
        if (TextUtils.isEmpty(i.v())) {
            setTitle(j.c.b.g.a);
        } else {
            setTitle(i.v());
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(getResources().getColor(j.c.b.b.a));
        setContentView(linearLayout);
        linearLayout.addView(this.a, new LinearLayout.LayoutParams(-1, -1));
        this.a.setWebViewClient(new a());
        this.a.setDownloadListener(new b());
        try {
            b.c cVar = (b.c) getIntent().getSerializableExtra("garena_request_info");
            this.b = cVar;
            String strA = cVar.a();
            this.c = p.f511k + this.b.a() + "://auth/";
            ArrayList arrayList = new ArrayList();
            arrayList.add(new com.beetalk.sdk.z.d("redirect_uri", this.c));
            arrayList.add(new com.beetalk.sdk.z.d("source", i.u().toString()));
            arrayList.add(new com.beetalk.sdk.z.d("response_type", "code"));
            arrayList.add(new com.beetalk.sdk.z.d("client_id", strA));
            arrayList.add(new com.beetalk.sdk.z.d("display", "embedded"));
            if (this.b.e() == p.f509i.intValue()) {
                arrayList.add(new com.beetalk.sdk.z.d("create_grant", "false"));
                arrayList.add(new com.beetalk.sdk.z.d("grant", "true"));
            }
            Locale localeE = com.beetalk.sdk.x.g.e(getApplicationContext());
            if (localeE != null) {
                arrayList.add(new com.beetalk.sdk.z.d("locale", com.beetalk.sdk.x.g.f(localeE)));
            }
            try {
                this.a.loadUrl(p.u() + com.beetalk.sdk.x.j.a(arrayList));
            } catch (UnsupportedEncodingException e) {
                com.beetalk.sdk.x.a.b(e);
                finish();
            }
        } catch (NullPointerException e2) {
            com.beetalk.sdk.x.a.b(e2);
            finish();
        }
    }
}
