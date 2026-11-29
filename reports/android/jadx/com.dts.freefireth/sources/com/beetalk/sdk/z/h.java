package com.beetalk.sdk.z;

import android.text.TextUtils;
import android.util.Log;
import com.beetalk.sdk.p;
import com.beetalk.sdk.t.i;
import com.beetalk.sdk.x.j;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h {
    private static volatile h a;

    private h() {
    }

    private void a(HttpURLConnection httpURLConnection, String str) {
        if (p.f513m.contains(str)) {
            String strD = new i().d();
            if (TextUtils.isEmpty(strD)) {
                return;
            }
            httpURLConnection.setRequestProperty("Cookie", strD);
        }
    }

    private static LinkedHashMap<String, List<String>> b(HttpURLConnection httpURLConnection) {
        LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap<>();
        int i2 = 0;
        while (true) {
            String headerFieldKey = httpURLConnection.getHeaderFieldKey(i2);
            String headerField = httpURLConnection.getHeaderField(i2);
            if (headerFieldKey == null && headerField == null) {
                return linkedHashMap;
            }
            i2++;
            if (headerFieldKey != null && headerField != null) {
                if (linkedHashMap.containsKey(headerFieldKey)) {
                    linkedHashMap.get(headerFieldKey).add(headerField);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(headerField);
                    linkedHashMap.put(headerFieldKey, arrayList);
                }
            }
        }
    }

    public static h c() {
        if (a == null) {
            synchronized (h.class) {
                if (a == null) {
                    a = new h();
                }
            }
        }
        return a;
    }

    private static boolean d() {
        return p.p() == p.c.TEST;
    }

    private void e(String str) {
        if (d()) {
            Log.d("SimpleNetworkClient", str);
        }
    }

    private void f(HttpURLConnection httpURLConnection) {
        List<String> value;
        if (d()) {
            for (Map.Entry<String, List<String>> entry : b(httpURLConnection).entrySet()) {
                String key = entry.getKey();
                if (key != null && (value = entry.getValue()) != null) {
                    e(key + ": " + TextUtils.join("; ", value));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject i(java.lang.String r8, java.util.List<com.beetalk.sdk.z.d> r9, java.lang.String r10, boolean r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.z.h.i(java.lang.String, java.util.List, java.lang.String, boolean):org.json.JSONObject");
    }

    private String o(String str) {
        return str == null ? "" : str;
    }

    private void p(HttpURLConnection httpURLConnection, int i2) {
        List<String> list;
        LinkedHashMap<String, List<String>> linkedHashMapB = b(httpURLConnection);
        if (!linkedHashMapB.containsKey("Set-Cookie") || (list = linkedHashMapB.get("Set-Cookie")) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(str);
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        i iVar = new i();
        if (TextUtils.isEmpty(iVar.d()) || i2 == 4) {
            iVar.i(string);
        }
    }

    public JSONObject g(String str, Map<String, String> map) {
        return h(str, map, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject h(java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, boolean r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.z.h.h(java.lang.String, java.util.Map, boolean):org.json.JSONObject");
    }

    public JSONObject j(String str, List<d> list, Map<String, String> map) {
        return k(str, list, map, false, "");
    }

    public JSONObject k(String str, List<d> list, Map<String, String> map, boolean z, String str2) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (String str3 : map.keySet()) {
                arrayList.add(new d(str3, o(map.get(str3))));
            }
        }
        try {
            String strA = j.a(arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new d("Content-Type", "application/x-www-form-urlencoded"));
            if (list != null) {
                arrayList2.addAll(list);
            }
            if (TextUtils.isEmpty(str2)) {
                com.beetalk.sdk.x.a.i("Making Request for url %s & params %s", str, strA);
            } else {
                String strA2 = com.beetalk.sdk.x.i.a(str2, strA);
                arrayList2.add(new d("Authorization", "Signature " + strA2));
                com.beetalk.sdk.x.a.i("Making Request for url %s & params %s & signature %s", str, strA, strA2);
            }
            return i(str, arrayList2, strA, z);
        } catch (Exception e) {
            com.beetalk.sdk.x.a.b(e);
            return null;
        }
    }

    public JSONObject l(String str, List<d> list, JSONObject jSONObject) {
        return m(str, list, jSONObject, false);
    }

    public JSONObject m(String str, List<d> list, JSONObject jSONObject, boolean z) {
        String string;
        if (jSONObject == null) {
            string = "";
        } else {
            try {
                string = jSONObject.toString();
            } catch (Exception e) {
                com.beetalk.sdk.x.a.b(e);
                return null;
            }
        }
        com.beetalk.sdk.x.a.i("Making Json Request for url %s & params %s", str, string);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d("Content-Type", "application/json"));
        if (list != null) {
            arrayList.addAll(list);
        }
        return i(str, arrayList, string, z);
    }

    public JSONObject n(String str, Map<String, String> map) {
        return j(str, null, map);
    }
}
