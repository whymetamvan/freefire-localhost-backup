package com.linecorp.linesdk.auth.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.linecorp.linesdk.auth.internal.c;
import com.linecorp.linesdk.auth.internal.d;
import j.e.b.g;
import java.util.List;

/* loaded from: classes.dex */
public class LineAuthenticationActivity extends Activity {
    private boolean a = false;
    private d b;
    private c c;

    public static Intent a(Context context, j.e.b.i.a aVar, List<String> list) {
        Intent intent = new Intent(context, (Class<?>) LineAuthenticationActivity.class);
        intent.putExtra("authentication_config", aVar);
        intent.putExtra("permissions", (String[]) list.toArray(new String[list.size()]));
        return intent;
    }

    public static j.e.b.i.c b(Intent intent) {
        j.e.b.i.c cVar = (j.e.b.i.c) intent.getParcelableExtra("authentication_result");
        return cVar == null ? new j.e.b.i.c(j.e.b.d.INTERNAL_ERROR, new j.e.b.b("Authentication result is not found.")) : cVar;
    }

    final void c(j.e.b.i.c cVar) {
        d dVar = this.b;
        if (dVar == null) {
            finish();
            return;
        }
        int i2 = dVar.d;
        if ((i2 != d.b.b || this.a) && i2 != d.b.d) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("authentication_result", cVar);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (this.b.d == d.b.b) {
            c cVar = this.c;
            if (i2 != 3 || cVar.f1480h.d == d.b.c) {
                return;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new c.b(cVar, (byte) 0), 1000L);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        d dVar;
        super.onCreate(bundle);
        setContentView(g.a);
        Intent intent = getIntent();
        j.e.b.i.a aVar = (j.e.b.i.a) intent.getParcelableExtra("authentication_config");
        if (aVar == null) {
            c(new j.e.b.i.c(j.e.b.d.INTERNAL_ERROR, new j.e.b.b("The requested parameter is illegal.")));
            return;
        }
        if (bundle == null || (dVar = (d) bundle.getParcelable("authenticationStatus")) == null) {
            dVar = new d();
        }
        this.b = dVar;
        this.c = new c(this, aVar, dVar, intent.getStringArrayExtra("permissions"));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onNewIntent(android.content.Intent r5) {
        /*
            r4 = this;
            super.onNewIntent(r5)
            com.linecorp.linesdk.auth.internal.d r0 = r4.b
            int r0 = r0.d
            int r1 = com.linecorp.linesdk.auth.internal.d.b.b
            if (r0 != r1) goto La5
            com.linecorp.linesdk.auth.internal.c r0 = r4.c
            com.linecorp.linesdk.auth.internal.d r1 = r0.f1480h
            int r2 = com.linecorp.linesdk.auth.internal.d.b.c
            r1.d = r2
            com.linecorp.linesdk.auth.internal.a r1 = r0.e
            android.net.Uri r5 = r5.getData()
            if (r5 != 0) goto L22
            java.lang.String r5 = "Illegal redirection from external application."
        L1d:
            com.linecorp.linesdk.auth.internal.a$c r5 = com.linecorp.linesdk.auth.internal.a.c.a(r5)
            goto L5e
        L22:
            com.linecorp.linesdk.auth.internal.d r1 = r1.a
            java.lang.String r1 = r1.c
            java.lang.String r2 = "state"
            java.lang.String r2 = r5.getQueryParameter(r2)
            if (r1 == 0) goto L5b
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L35
            goto L5b
        L35:
            java.lang.String r1 = "code"
            java.lang.String r1 = r5.getQueryParameter(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 0
            if (r2 != 0) goto L48
            com.linecorp.linesdk.auth.internal.a$c r5 = new com.linecorp.linesdk.auth.internal.a$c
            r5.<init>(r1, r3, r3, r3)
            goto L5e
        L48:
            java.lang.String r1 = "error"
            java.lang.String r1 = r5.getQueryParameter(r1)
            java.lang.String r2 = "error_description"
            java.lang.String r5 = r5.getQueryParameter(r2)
            com.linecorp.linesdk.auth.internal.a$c r2 = new com.linecorp.linesdk.auth.internal.a$c
            r2.<init>(r3, r1, r5, r3)
            r5 = r2
            goto L5e
        L5b:
            java.lang.String r5 = "Illegal parameter value of 'state'."
            goto L1d
        L5e:
            boolean r1 = r5.b()
            if (r1 != 0) goto L84
            com.linecorp.linesdk.auth.internal.d r1 = r0.f1480h
            int r2 = com.linecorp.linesdk.auth.internal.d.b.d
            r1.d = r2
            com.linecorp.linesdk.auth.internal.LineAuthenticationActivity r0 = r0.a
            j.e.b.i.c r1 = new j.e.b.i.c
            boolean r2 = r5.c()
            if (r2 == 0) goto L77
            j.e.b.d r2 = j.e.b.d.AUTHENTICATION_AGENT_ERROR
            goto L79
        L77:
            j.e.b.d r2 = j.e.b.d.INTERNAL_ERROR
        L79:
            j.e.b.b r5 = r5.d()
            r1.<init>(r2, r5)
            r0.c(r1)
            return
        L84:
            com.linecorp.linesdk.auth.internal.c$a r1 = new com.linecorp.linesdk.auth.internal.c$a
            r2 = 0
            r1.<init>(r0, r2)
            r0 = 1
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r3 = r5.a
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L9d
            java.lang.String r5 = r5.a
            r0[r2] = r5
            r1.execute(r0)
            goto La5
        L9d:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "requestToken is null. Please check result by isSuccess before."
            r5.<init>(r0)
            throw r5
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.linecorp.linesdk.auth.internal.LineAuthenticationActivity.onNewIntent(android.content.Intent):void");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        int i2 = this.b.d;
        byte b = 0;
        if (i2 == d.b.a) {
            c cVar = this.c;
            cVar.f1480h.d = d.b.b;
            new c.AsyncTaskC0155c(cVar, b).execute(new Void[0]);
        } else if (i2 != d.b.c) {
            new Handler(Looper.getMainLooper()).postDelayed(new c.b(this.c, b), 1000L);
        }
        this.a = false;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("authenticationStatus", this.b);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.a = true;
    }
}
