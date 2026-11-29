package com.facebook;

import android.util.Log;
import com.facebook.a;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public final class x {
    private static final String f = "com.facebook.x";

    /* renamed from: g, reason: collision with root package name */
    public static final a f805g = new a(null);
    private final JSONObject a;
    private final HttpURLConnection b;
    private final JSONObject c;
    private final JSONArray d;
    private final q e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(l.y.c.f fVar) {
            this();
        }

        private final x b(u uVar, HttpURLConnection httpURLConnection, Object obj, Object obj2) throws JSONException {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                q qVarA = q.f723l.a(jSONObject, obj2, httpURLConnection);
                if (qVarA != null) {
                    Log.e(x.f, qVarA.toString());
                    if (qVarA.b() == 190 && com.facebook.internal.h0.U(uVar.k())) {
                        if (qVarA.g() != 493) {
                            com.facebook.a.p.i(null);
                        } else {
                            a.c cVar = com.facebook.a.p;
                            com.facebook.a aVarE = cVar.e();
                            if (aVarE != null && !aVarE.p()) {
                                cVar.d();
                            }
                        }
                    }
                    return new x(uVar, httpURLConnection, qVarA);
                }
                Object objJ = com.facebook.internal.h0.J(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (objJ instanceof JSONObject) {
                    return new x(uVar, httpURLConnection, objJ.toString(), (JSONObject) objJ);
                }
                if (objJ instanceof JSONArray) {
                    return new x(uVar, httpURLConnection, objJ.toString(), (JSONArray) objJ);
                }
                obj = JSONObject.NULL;
                l.y.c.i.d(obj, "JSONObject.NULL");
            }
            if (obj == JSONObject.NULL) {
                return new x(uVar, httpURLConnection, obj.toString(), (JSONObject) null);
            }
            throw new n("Got unexpected object type in response, class: " + obj.getClass().getSimpleName());
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.util.List<com.facebook.x> c(java.net.HttpURLConnection r9, java.util.List<com.facebook.u> r10, java.lang.Object r11) throws org.json.JSONException {
            /*
                r8 = this;
                int r0 = r10.size()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
                r2 = 0
                r3 = 1
                if (r0 != r3) goto L4e
                java.lang.Object r3 = r10.get(r2)
                com.facebook.u r3 = (com.facebook.u) r3
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                r4.<init>()     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                java.lang.String r5 = "body"
                r4.put(r5, r11)     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                if (r9 == 0) goto L24
                int r5 = r9.getResponseCode()     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                goto L26
            L24:
                r5 = 200(0xc8, float:2.8E-43)
            L26:
                java.lang.String r6 = "code"
                r4.put(r6, r5)     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                r5.<init>()     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                r5.put(r4)     // Catch: java.io.IOException -> L34 org.json.JSONException -> L40
                goto L4f
            L34:
                r4 = move-exception
                com.facebook.x r5 = new com.facebook.x
                com.facebook.q r6 = new com.facebook.q
                r6.<init>(r9, r4)
                r5.<init>(r3, r9, r6)
                goto L4b
            L40:
                r4 = move-exception
                com.facebook.x r5 = new com.facebook.x
                com.facebook.q r6 = new com.facebook.q
                r6.<init>(r9, r4)
                r5.<init>(r3, r9, r6)
            L4b:
                r1.add(r5)
            L4e:
                r5 = r11
            L4f:
                boolean r3 = r5 instanceof org.json.JSONArray
                if (r3 == 0) goto L9a
                r3 = r5
                org.json.JSONArray r3 = (org.json.JSONArray) r3
                int r4 = r3.length()
                if (r4 != r0) goto L9a
                int r0 = r3.length()
            L60:
                if (r2 >= r0) goto L99
                java.lang.Object r3 = r10.get(r2)
                com.facebook.u r3 = (com.facebook.u) r3
                r4 = r5
                org.json.JSONArray r4 = (org.json.JSONArray) r4     // Catch: com.facebook.n -> L7c org.json.JSONException -> L88
                java.lang.Object r4 = r4.get(r2)     // Catch: com.facebook.n -> L7c org.json.JSONException -> L88
                java.lang.String r6 = "obj"
                l.y.c.i.d(r4, r6)     // Catch: com.facebook.n -> L7c org.json.JSONException -> L88
                com.facebook.x r4 = r8.b(r3, r9, r4, r11)     // Catch: com.facebook.n -> L7c org.json.JSONException -> L88
                r1.add(r4)     // Catch: com.facebook.n -> L7c org.json.JSONException -> L88
                goto L96
            L7c:
                r4 = move-exception
                com.facebook.x r6 = new com.facebook.x
                com.facebook.q r7 = new com.facebook.q
                r7.<init>(r9, r4)
                r6.<init>(r3, r9, r7)
                goto L93
            L88:
                r4 = move-exception
                com.facebook.x r6 = new com.facebook.x
                com.facebook.q r7 = new com.facebook.q
                r7.<init>(r9, r4)
                r6.<init>(r3, r9, r7)
            L93:
                r1.add(r6)
            L96:
                int r2 = r2 + 1
                goto L60
            L99:
                return r1
            L9a:
                com.facebook.n r9 = new com.facebook.n
                java.lang.String r10 = "Unexpected number of results"
                r9.<init>(r10)
                goto La3
            La2:
                throw r9
            La3:
                goto La2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.x.a.c(java.net.HttpURLConnection, java.util.List, java.lang.Object):java.util.List");
        }

        public final List<x> a(List<u> list, HttpURLConnection httpURLConnection, n nVar) {
            l.y.c.i.e(list, "requests");
            ArrayList arrayList = new ArrayList(l.t.n.o(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new x((u) it.next(), httpURLConnection, new q(httpURLConnection, nVar)));
            }
            return arrayList;
        }

        public final List<x> d(InputStream inputStream, HttpURLConnection httpURLConnection, w wVar) throws Throwable {
            l.y.c.i.e(wVar, "requests");
            String strQ0 = com.facebook.internal.h0.q0(inputStream);
            com.facebook.internal.a0.f.d(a0.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strQ0.length()), strQ0);
            return e(strQ0, httpURLConnection, wVar);
        }

        public final List<x> e(String str, HttpURLConnection httpURLConnection, w wVar) throws JSONException {
            l.y.c.i.e(str, "responseString");
            l.y.c.i.e(wVar, "requests");
            Object objNextValue = new JSONTokener(str).nextValue();
            l.y.c.i.d(objNextValue, "resultObject");
            List<x> listC = c(httpURLConnection, wVar, objNextValue);
            com.facebook.internal.a0.f.d(a0.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", wVar.u(), Integer.valueOf(str.length()), listC);
            return listC;
        }

        public final List<x> f(HttpURLConnection httpURLConnection, w wVar) {
            List<x> listA;
            l.y.c.i.e(httpURLConnection, "connection");
            l.y.c.i.e(wVar, "requests");
            InputStream errorStream = null;
            try {
                try {
                } catch (n e) {
                    com.facebook.internal.a0.f.d(a0.REQUESTS, "Response", "Response <Error>: %s", e);
                    listA = a(wVar, httpURLConnection, e);
                } catch (Exception e2) {
                    com.facebook.internal.a0.f.d(a0.REQUESTS, "Response", "Response <Error>: %s", e2);
                    listA = a(wVar, httpURLConnection, new n(e2));
                }
                if (!r.w()) {
                    Log.e(x.f, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                    throw new n("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                }
                errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                listA = d(errorStream, httpURLConnection, wVar);
                return listA;
            } finally {
                com.facebook.internal.h0.i(null);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(u uVar, HttpURLConnection httpURLConnection, q qVar) {
        this(uVar, httpURLConnection, null, null, null, qVar);
        l.y.c.i.e(uVar, "request");
        l.y.c.i.e(qVar, "error");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(u uVar, HttpURLConnection httpURLConnection, String str, JSONArray jSONArray) {
        this(uVar, httpURLConnection, str, null, jSONArray, null);
        l.y.c.i.e(uVar, "request");
        l.y.c.i.e(str, "rawResponse");
        l.y.c.i.e(jSONArray, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(u uVar, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(uVar, httpURLConnection, str, jSONObject, null, null);
        l.y.c.i.e(uVar, "request");
        l.y.c.i.e(str, "rawResponse");
    }

    public x(u uVar, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, q qVar) {
        l.y.c.i.e(uVar, "request");
        this.b = httpURLConnection;
        this.c = jSONObject;
        this.d = jSONArray;
        this.e = qVar;
        this.a = jSONObject;
    }

    public final q b() {
        return this.e;
    }

    public final JSONObject c() {
        return this.c;
    }

    public final JSONObject d() {
        return this.a;
    }

    public String toString() {
        String str;
        try {
            l.y.c.o oVar = l.y.c.o.a;
            Locale locale = Locale.US;
            Object[] objArr = new Object[1];
            HttpURLConnection httpURLConnection = this.b;
            objArr[0] = Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : j.d.a.e.a.a.i.g.STATUS_SUCCESS);
            str = String.format(locale, "%d", Arrays.copyOf(objArr, 1));
            l.y.c.i.d(str, "java.lang.String.format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.c + ", error: " + this.e + "}";
        l.y.c.i.d(str2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str2;
    }
}
