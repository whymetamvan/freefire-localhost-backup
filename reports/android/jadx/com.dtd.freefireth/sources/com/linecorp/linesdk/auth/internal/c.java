package com.linecorp.linesdk.auth.internal;

import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.linecorp.linesdk.auth.internal.d;
import j.e.b.h.a.e;
import j.e.b.h.f;
import j.e.b.h.g;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
final class c {
    final LineAuthenticationActivity a;
    final j.e.b.i.a b;
    final j.e.b.h.a.c c;
    final e d;
    final com.linecorp.linesdk.auth.internal.a e;
    final j.e.b.h.b f;

    /* renamed from: g, reason: collision with root package name */
    final String[] f1479g;

    /* renamed from: h, reason: collision with root package name */
    final d f1480h;

    /* JADX INFO: Access modifiers changed from: private */
    class a extends AsyncTask<String, Void, j.e.b.i.c> {
        private a() {
        }

        /* synthetic */ a(c cVar, byte b) {
            this();
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ j.e.b.i.c doInBackground(String[] strArr) {
            String[] strArr2 = strArr;
            String str = (strArr2 == null || strArr2.length != 1) ? null : strArr2[0];
            d dVar = c.this.f1480h;
            g gVar = dVar.a;
            String str2 = dVar.b;
            if (TextUtils.isEmpty(str) || gVar == null || TextUtils.isEmpty(str2)) {
                return new j.e.b.i.c(j.e.b.d.INTERNAL_ERROR, new j.e.b.b("Requested data is missing."));
            }
            c cVar = c.this;
            j.e.b.h.a.c cVar2 = cVar.c;
            String strA = cVar.b.a();
            Uri uriBuild = cVar2.a.buildUpon().appendPath("oauth").appendPath("accessToken").build();
            HashMap map = new HashMap(5);
            map.put("grant_type", "authorization_code");
            map.put("code", str);
            map.put("redirect_uri", str2);
            map.put("client_id", strA);
            map.put("otp", gVar.b);
            j.e.b.c cVarA = cVar2.b.a(uriBuild, Collections.emptyMap(), map, j.e.b.h.a.c.d);
            if (!cVarA.f()) {
                return c.a(cVarA);
            }
            f fVar = (f) cVarA.e();
            j.e.b.h.e eVar = fVar.a;
            j.e.b.c<j.e.b.f> cVarA2 = c.this.d.a(eVar);
            if (!cVarA2.f()) {
                return c.a(cVarA2);
            }
            c.this.f.c(eVar);
            return new j.e.b.i.c(cVarA2.e(), new j.e.b.e(new j.e.b.a(eVar.a, eVar.b, eVar.c), fVar.b));
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(j.e.b.i.c cVar) {
            c cVar2 = c.this;
            cVar2.f1480h.d = d.b.d;
            cVar2.a.c(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b implements Runnable {
        private b() {
        }

        /* synthetic */ b(c cVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            if (cVar.f1480h.d == d.b.c || cVar.a.isFinishing()) {
                return;
            }
            c.this.a.c(j.e.b.i.c.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.linecorp.linesdk.auth.internal.c$c, reason: collision with other inner class name */
    class AsyncTaskC0155c extends AsyncTask<Void, Void, j.e.b.c<g>> {
        private AsyncTaskC0155c() {
        }

        /* synthetic */ AsyncTaskC0155c(c cVar, byte b) {
            this();
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ j.e.b.c<g> doInBackground(Void[] voidArr) {
            c cVar = c.this;
            j.e.b.h.a.c cVar2 = cVar.c;
            String strA = cVar.b.a();
            Uri uriBuild = cVar2.a.buildUpon().appendPath("oauth").appendPath("otp").build();
            HashMap map = new HashMap(1);
            map.put("client_id", strA);
            return cVar2.b.a(uriBuild, Collections.emptyMap(), map, j.e.b.h.a.c.c);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0118 A[Catch: ActivityNotFoundException -> 0x01d7, TryCatch #0 {ActivityNotFoundException -> 0x01d7, blocks: (B:7:0x0026, B:9:0x003f, B:10:0x0047, B:12:0x0098, B:14:0x009b, B:15:0x00a6, B:22:0x00bd, B:24:0x00e3, B:26:0x00e9, B:52:0x017b, B:55:0x018c, B:61:0x01ba, B:56:0x0198, B:59:0x01a5, B:60:0x01b1, B:28:0x00f2, B:30:0x00f6, B:46:0x0118, B:47:0x012b, B:50:0x014e, B:51:0x015a, B:63:0x01c3, B:64:0x01d6, B:34:0x0100, B:38:0x0109, B:23:0x00d9), top: B:68:0x0026 }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x012b A[Catch: ActivityNotFoundException -> 0x01d7, TryCatch #0 {ActivityNotFoundException -> 0x01d7, blocks: (B:7:0x0026, B:9:0x003f, B:10:0x0047, B:12:0x0098, B:14:0x009b, B:15:0x00a6, B:22:0x00bd, B:24:0x00e3, B:26:0x00e9, B:52:0x017b, B:55:0x018c, B:61:0x01ba, B:56:0x0198, B:59:0x01a5, B:60:0x01b1, B:28:0x00f2, B:30:0x00f6, B:46:0x0118, B:47:0x012b, B:50:0x014e, B:51:0x015a, B:63:0x01c3, B:64:0x01d6, B:34:0x0100, B:38:0x0109, B:23:0x00d9), top: B:68:0x0026 }] */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected final /* synthetic */ void onPostExecute(j.e.b.c<j.e.b.h.g> r15) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            /*
                Method dump skipped, instructions count: 498
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.linecorp.linesdk.auth.internal.c.AsyncTaskC0155c.onPostExecute(java.lang.Object):void");
        }
    }

    c(LineAuthenticationActivity lineAuthenticationActivity, j.e.b.i.a aVar, d dVar, String[] strArr) {
        this(lineAuthenticationActivity, aVar, new j.e.b.h.a.c(lineAuthenticationActivity.getApplicationContext(), aVar.b()), new e(lineAuthenticationActivity.getApplicationContext(), aVar.b()), new com.linecorp.linesdk.auth.internal.a(dVar), new j.e.b.h.b(lineAuthenticationActivity.getApplicationContext(), aVar.a()), dVar, strArr);
    }

    private c(LineAuthenticationActivity lineAuthenticationActivity, j.e.b.i.a aVar, j.e.b.h.a.c cVar, e eVar, com.linecorp.linesdk.auth.internal.a aVar2, j.e.b.h.b bVar, d dVar, String[] strArr) {
        this.a = lineAuthenticationActivity;
        this.b = aVar;
        this.c = cVar;
        this.d = eVar;
        this.e = aVar2;
        this.f = bVar;
        this.f1480h = dVar;
        this.f1479g = strArr;
    }

    static /* synthetic */ j.e.b.i.c a(j.e.b.c cVar) {
        return new j.e.b.i.c(cVar.d(), cVar.c());
    }
}
