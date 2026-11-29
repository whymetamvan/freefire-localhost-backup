package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkListener;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i {
    public static Intent AFInAppEventParameterName;
    static final int AFInAppEventType = (int) TimeUnit.SECONDS.toMillis(2);
    static String[] AFKeystoreWrapper;
    private static i AFVersionDeclaration;
    static String[] AppsFlyer2dXConversionCallback;
    static volatile boolean values;
    public String AFLogger$LogLevel;
    public Map<String, String> getLevel;
    public List<List<String>> init = new ArrayList();
    public DeepLinkListener valueOf;

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[LOOP:0: B:21:0x0040->B:63:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean AFInAppEventParameterName(android.content.Intent r9, android.content.Context r10, java.util.Map<java.lang.String, java.lang.Object> r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.i.AFInAppEventParameterName(android.content.Intent, android.content.Context, java.util.Map):boolean");
    }

    static Uri AFKeystoreWrapper(Intent intent) {
        if (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) {
            return null;
        }
        return intent.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean AFKeystoreWrapper(String str) {
        if (AFKeystoreWrapper == null || str.contains("af_tranid=")) {
            return false;
        }
        StringBuilder sb = new StringBuilder("Validate if link ");
        sb.append(str);
        sb.append(" belongs to ESP domains: ");
        sb.append(Arrays.asList(AFKeystoreWrapper));
        AFLogger.AFInAppEventParameterName(sb.toString());
        try {
            return Arrays.asList(AFKeystoreWrapper).contains(new URL(str).getHost());
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    private Uri valueOf(Object obj, Iterator<String> it) throws JSONException {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri uri = Uri.parse(obj.toString());
                if (uri == null || uri.getScheme() == null || uri.getHost() == null) {
                    return null;
                }
                return uri;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException unused) {
                return null;
            }
        }
        return null;
    }

    public static i values() {
        if (AFVersionDeclaration == null) {
            AFVersionDeclaration = new i();
        }
        return AFVersionDeclaration;
    }

    final void AFKeystoreWrapper(final Context context, final Map<String, Object> map, final Uri uri) {
        if (AFKeystoreWrapper(uri.toString())) {
            values = true;
            if (k.values == null) {
                k.values = new k();
            }
            k kVar = k.values;
            if (kVar.AFInAppEventParameterName == null) {
                kVar.AFInAppEventParameterName = Executors.newSingleThreadScheduledExecutor(kVar.AFInAppEventType);
            }
            kVar.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.i.2
                private static Map<String, Object> values(Uri uri2) {
                    HashMap map2 = new HashMap();
                    try {
                        StringBuilder sb = new StringBuilder("ESP deeplink resolving is started: ");
                        sb.append(uri2.toString());
                        AFLogger.AFInAppEventType(sb.toString());
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri2.toString()).openConnection();
                        httpURLConnection.setInstanceFollowRedirects(false);
                        int i2 = i.AFInAppEventType;
                        httpURLConnection.setReadTimeout(i2);
                        httpURLConnection.setConnectTimeout(i2);
                        httpURLConnection.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");
                        httpURLConnection.setRequestProperty("af-esp", "6.4.0");
                        int responseCode = httpURLConnection.getResponseCode();
                        map2.put("status", Integer.valueOf(responseCode));
                        if (300 <= responseCode && responseCode <= 305) {
                            map2.put("res", httpURLConnection.getHeaderField("Location"));
                        }
                        httpURLConnection.disconnect();
                        AFLogger.AFInAppEventType("ESP deeplink resolving is finished");
                    } catch (Throwable th) {
                        map2.put("error", th.getLocalizedMessage());
                        AFLogger.valueOf(th.getMessage(), th);
                    }
                    return map2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String string = uri.toString();
                    ArrayList arrayList = new ArrayList();
                    Integer num = null;
                    String str = null;
                    int i2 = 0;
                    while (i2 < 5) {
                        Map<String, Object> mapValues = values(Uri.parse(string));
                        String str2 = (String) mapValues.get("res");
                        Integer num2 = (Integer) mapValues.get("status");
                        String str3 = (String) mapValues.get("error");
                        if (str2 == null || !i.AFKeystoreWrapper(str2)) {
                            str = str3;
                            string = str2;
                            num = num2;
                            break;
                        } else {
                            if (i2 < 4) {
                                arrayList.add(str2);
                            }
                            i2++;
                            str = str3;
                            string = str2;
                            num = num2;
                        }
                    }
                    HashMap map2 = new HashMap();
                    map2.put("res", string != null ? string : "");
                    map2.put("status", Integer.valueOf(num != null ? num.intValue() : -1));
                    if (str != null) {
                        map2.put("error", str);
                    }
                    if (!arrayList.isEmpty()) {
                        map2.put("redirects", arrayList);
                    }
                    map2.put("latency", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    synchronized (map) {
                        map.put("af_deeplink_r", map2);
                        map.put("af_deeplink", uri.toString());
                    }
                    ai.valueOf().valueOf(context, map, string != null ? Uri.parse(string) : uri);
                    i.values = false;
                }
            });
        } else {
            ai.valueOf().valueOf(context, map, uri);
        }
        AFInAppEventParameterName = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void AFKeystoreWrapper(java.util.Map<java.lang.String, java.lang.Object> r5, com.appsflyer.internal.au r6, android.content.Intent r7, android.content.Context r8) {
        /*
            r4 = this;
            android.content.SharedPreferences r0 = com.appsflyer.internal.ai.values(r8)
            boolean r5 = r4.AFInAppEventParameterName(r7, r8, r5)
            java.lang.String r7 = "ddl_sent"
            if (r5 != 0) goto L97
            com.appsflyer.deeplink.DeepLinkListener r5 = r4.valueOf
            if (r5 == 0) goto L97
            com.appsflyer.internal.ai.valueOf()
            java.lang.String r5 = "appsFlyerCount"
            r1 = 0
            int r5 = com.appsflyer.internal.ai.AFInAppEventParameterName(r0, r5, r1)
            if (r5 != 0) goto L97
            boolean r5 = r0.getBoolean(r7, r1)
            if (r5 != 0) goto L97
            com.appsflyer.internal.ar r5 = new com.appsflyer.internal.ar
            r5.<init>(r8, r6)
            java.lang.String r6 = "[DDL] start"
            com.appsflyer.AFLogger.AFInAppEventType(r6)
            java.util.concurrent.FutureTask r6 = new java.util.concurrent.FutureTask
            com.appsflyer.internal.ar$5 r8 = new com.appsflyer.internal.ar$5
            r8.<init>()
            r6.<init>(r8)
            java.lang.Thread r8 = new java.lang.Thread
            r8.<init>(r6)
            r8.start()
            r8 = 0
            long r1 = com.appsflyer.internal.ar.onInstallConversionDataLoadedNative     // Catch: java.util.concurrent.TimeoutException -> L4d java.lang.InterruptedException -> L7a java.util.concurrent.ExecutionException -> L7c
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L4d java.lang.InterruptedException -> L7a java.util.concurrent.ExecutionException -> L7c
            java.lang.Object r6 = r6.get(r1, r3)     // Catch: java.util.concurrent.TimeoutException -> L4d java.lang.InterruptedException -> L7a java.util.concurrent.ExecutionException -> L7c
            com.appsflyer.deeplink.DeepLinkResult r6 = (com.appsflyer.deeplink.DeepLinkResult) r6     // Catch: java.util.concurrent.TimeoutException -> L4d java.lang.InterruptedException -> L7a java.util.concurrent.ExecutionException -> L7c
            r5.valueOf(r6)     // Catch: java.util.concurrent.TimeoutException -> L4d java.lang.InterruptedException -> L7a java.util.concurrent.ExecutionException -> L7c
            goto L97
        L4d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "[DDL] Timeout, didn't manage to find deferred deep link after "
            r6.<init>(r1)
            int r1 = r5.onInstallConversionFailureNative
            r6.append(r1)
            java.lang.String r1 = " attempt(s) within "
            r6.append(r1)
            long r1 = com.appsflyer.internal.ar.onInstallConversionDataLoadedNative
            r6.append(r1)
            java.lang.String r1 = " milliseconds"
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            com.appsflyer.AFLogger.AFInAppEventType(r6)
            com.appsflyer.deeplink.DeepLinkResult r6 = new com.appsflyer.deeplink.DeepLinkResult
            com.appsflyer.deeplink.DeepLinkResult$Error r1 = com.appsflyer.deeplink.DeepLinkResult.Error.TIMEOUT
            r6.<init>(r8, r1)
            r5.valueOf(r6)
            goto L97
        L7a:
            r6 = move-exception
            goto L7d
        L7c:
            r6 = move-exception
        L7d:
            java.lang.String r1 = "[DDL] Error occurred"
            com.appsflyer.AFLogger.values(r1, r6)
            com.appsflyer.deeplink.DeepLinkResult r1 = new com.appsflyer.deeplink.DeepLinkResult
            java.lang.Throwable r6 = r6.getCause()
            boolean r6 = r6 instanceof java.io.IOException
            if (r6 == 0) goto L8f
            com.appsflyer.deeplink.DeepLinkResult$Error r6 = com.appsflyer.deeplink.DeepLinkResult.Error.NETWORK
            goto L91
        L8f:
            com.appsflyer.deeplink.DeepLinkResult$Error r6 = com.appsflyer.deeplink.DeepLinkResult.Error.UNEXPECTED
        L91:
            r1.<init>(r8, r6)
            r5.valueOf(r1)
        L97:
            android.content.SharedPreferences$Editor r5 = r0.edit()
            r6 = 1
            android.content.SharedPreferences$Editor r5 = r5.putBoolean(r7, r6)
            r5.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.i.AFKeystoreWrapper(java.util.Map, com.appsflyer.internal.au, android.content.Intent, android.content.Context):void");
    }
}
