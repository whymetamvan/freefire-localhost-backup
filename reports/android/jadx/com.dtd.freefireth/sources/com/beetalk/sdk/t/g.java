package com.beetalk.sdk.t;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends k {
    private static volatile g b;
    private final j a = new j(com.beetalk.sdk.g.s(), "com.garena.msdk.persist.fallback");

    private g() {
    }

    private void A(Map<String, String> map, Map<String, String> map2) throws IOException {
        long j2;
        String strG = g();
        String str = map2.get(strG);
        String str2 = map.get(strG);
        long j3 = 0;
        if (str != null) {
            try {
                j2 = Long.parseLong(str);
            } catch (Throwable unused) {
            }
        } else {
            j2 = 0;
        }
        if (str2 != null) {
            try {
                j3 = Long.parseLong(str2);
            } catch (Throwable unused2) {
            }
        }
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null && !map.containsKey(entry.getKey())) {
                map5.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            if (entry2 != null && entry2.getKey() != null && entry2.getValue() != null) {
                if (!map2.containsKey(entry2.getKey())) {
                    map4.put(entry2.getKey(), entry2.getValue());
                } else if (!entry2.getValue().equals(map2.get(entry2.getKey()))) {
                    map3.put(entry2.getKey(), map2.get(entry2.getKey()));
                }
            }
        }
        map.putAll(map5);
        if (j2 <= j3) {
            if (!map3.isEmpty() || !map4.isEmpty()) {
                x(map);
            }
            if (map5.isEmpty()) {
                return;
            }
            this.a.o(map);
            return;
        }
        if (!map3.isEmpty() || !map5.isEmpty()) {
            map.putAll(map3);
            this.a.o(map);
        }
        if (map4.isEmpty()) {
            return;
        }
        x(map);
    }

    private String q() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + "/com.garena.msdk";
    }

    private String r() {
        Integer numC = com.beetalk.sdk.x.d.c(com.beetalk.sdk.g.s());
        if (numC.intValue() == -1 || numC.intValue() == 100006) {
            return "guest.dat";
        }
        return "guest" + com.beetalk.sdk.x.d.c(com.beetalk.sdk.g.s()) + ".dat";
    }

    public static g s() {
        if (b == null) {
            synchronized (g.class) {
                if (b == null) {
                    b = new g();
                }
            }
        }
        return b;
    }

    private boolean t() {
        return Build.VERSION.SDK_INT >= 23;
    }

    private boolean u() {
        if (!t()) {
            return true;
        }
        Context contextS = com.beetalk.sdk.g.s();
        return contextS != null && contextS.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a7: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:38:0x00a7 */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.String, java.lang.String> v() throws java.lang.Throwable {
        /*
            r8 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r8.q()
            r1.<init>(r2)
            boolean r2 = r1.exists()
            if (r2 != 0) goto L15
            return r0
        L15:
            java.io.File r2 = new java.io.File
            java.lang.String r3 = r8.r()
            r2.<init>(r1, r3)
            boolean r1 = r2.exists()
            if (r1 != 0) goto L25
            return r0
        L25:
            r1 = 0
            r3 = 0
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L78 java.io.FileNotFoundException -> L7a
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Throwable -> L78 java.io.FileNotFoundException -> L7a
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L78 java.io.FileNotFoundException -> L7a
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L78 java.io.FileNotFoundException -> L7a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L4f java.lang.Throwable -> La6
            r5.<init>()     // Catch: java.io.IOException -> L4f java.lang.Throwable -> La6
        L36:
            java.lang.String r6 = r4.readLine()     // Catch: java.io.IOException -> L4f java.lang.Throwable -> La6
            if (r6 == 0) goto L40
            r5.append(r6)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> La6
            goto L36
        L40:
            java.lang.String r5 = r5.toString()     // Catch: java.io.IOException -> L4f java.lang.Throwable -> La6
            java.util.Map r5 = r8.z(r5)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> La6
            r0.putAll(r5)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> La6
            r4.close()     // Catch: java.io.IOException -> La1
            goto La5
        L4f:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            r5.<init>()     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            java.lang.String r6 = "read failed from file: "
            r5.append(r6)     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            java.lang.String r6 = r2.getAbsolutePath()     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            r5.append(r6)     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            java.lang.String r5 = r5.toString()     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            com.beetalk.sdk.x.a.c(r5, r6)     // Catch: java.io.FileNotFoundException -> L76 java.lang.Throwable -> La6
            r4.close()     // Catch: java.io.IOException -> L71
            goto L75
        L71:
            r0 = move-exception
            r0.printStackTrace()
        L75:
            return r3
        L76:
            r3 = move-exception
            goto L7e
        L78:
            r0 = move-exception
            goto La8
        L7a:
            r4 = move-exception
            r7 = r4
            r4 = r3
            r3 = r7
        L7e:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r3.<init>()     // Catch: java.lang.Throwable -> La6
            java.lang.String r5 = "fail to read from file: "
            r3.append(r5)     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> La6
            r3.append(r2)     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> La6
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> La6
            com.beetalk.sdk.x.a.c(r2, r1)     // Catch: java.lang.Throwable -> La6
            if (r4 == 0) goto La5
            r4.close()     // Catch: java.io.IOException -> La1
            goto La5
        La1:
            r1 = move-exception
            r1.printStackTrace()
        La5:
            return r0
        La6:
            r0 = move-exception
            r3 = r4
        La8:
            if (r3 == 0) goto Lb2
            r3.close()     // Catch: java.io.IOException -> Lae
            goto Lb2
        Lae:
            r1 = move-exception
            r1.printStackTrace()
        Lb2:
            goto Lb4
        Lb3:
            throw r0
        Lb4:
            goto Lb3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.t.g.v():java.util.Map");
    }

    private String w(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("guest_account_info", new JSONObject(map));
        } catch (JSONException e) {
            com.beetalk.sdk.x.a.b(e);
        }
        return jSONObject.toString();
    }

    private void x(Map<String, String> map) throws IOException {
        y(w(map));
    }

    private void y(String str) throws IOException {
        File file = new File(q());
        if (!file.exists() && !file.mkdir()) {
            com.beetalk.sdk.x.a.c("can't create dir: " + file.getAbsolutePath(), new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, r()));
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            printWriter.write(str);
            printWriter.flush();
            printWriter.close();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            com.beetalk.sdk.x.a.c("******* File not found. Did you add a WRITE_EXTERNAL_STORAGE permission to the   manifest?", new Object[0]);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private Map<String, String> z(String str) throws JSONException {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("guest_account_info");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
        } catch (JSONException e) {
            com.beetalk.sdk.x.a.b(e);
        }
        return map;
    }

    @Override // com.beetalk.sdk.t.k
    public Map i() throws IOException {
        Map<String, String> mapI = this.a.i();
        if (u()) {
            A(mapI, v());
        }
        return mapI;
    }

    @Override // com.beetalk.sdk.t.k
    public void m(String str) throws Throwable {
        this.a.m(str);
        if (u()) {
            Map<String, String> mapV = v();
            if (mapV.remove(str) != null) {
                x(mapV);
            }
        }
    }

    @Override // com.beetalk.sdk.t.k
    public void o(Map<String, String> map) throws IOException {
        this.a.o(map);
        if (!u()) {
            com.beetalk.sdk.x.a.a("external storage not accessible, save in internal storage only", new Object[0]);
            return;
        }
        HashMap map2 = (HashMap) i();
        for (String str : map.keySet()) {
            map2.put(str, map.get(str));
        }
        x(map2);
    }

    public String p() {
        if (!u()) {
            return super.b();
        }
        Map<String, String> mapI = this.a.i();
        Map<String, String> mapV = v();
        if (mapV == null) {
            return super.b();
        }
        String strG = g();
        String strD = d();
        String str = mapV.get(strG);
        String str2 = mapI.get(strG);
        String str3 = mapV.get(strD);
        String str4 = mapI.get(strD);
        if ((TextUtils.isEmpty(str2) || h.h.k.c.a(str2, str)) && (TextUtils.isEmpty(str4) || h.h.k.c.a(str4, str3))) {
            return super.b();
        }
        this.a.m(strG);
        this.a.m(strD);
        return str2;
    }
}
