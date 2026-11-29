package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.c;
import com.appsflyer.internal.cl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ar extends bu {
    private static String onAttributionFailure = "https://%sdlsdk.%s/v1.0/android/";
    public static long onInstallConversionDataLoadedNative;
    private int AppsFlyerConversionListener;
    private int AppsFlyerInAppPurchaseValidatorListener;
    private final JSONObject AppsFlyerLib;
    private final au onAppOpenAttribution;
    private final CountDownLatch onConversionDataFail;
    private final List<cl> onDeepLinking;
    public int onInstallConversionFailureNative;
    private boolean onValidateInApp;

    /* renamed from: com.appsflyer.internal.ar$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] AFKeystoreWrapper;

        static {
            int[] iArr = new int[cl.a.values().length];
            AFKeystoreWrapper = iArr;
            try {
                iArr[cl.a.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFKeystoreWrapper[cl.a.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ar(Context context, au auVar) {
        super(null, onAttributionFailure, Boolean.FALSE, Boolean.TRUE, null, context);
        this.onDeepLinking = new ArrayList();
        this.onConversionDataFail = new CountDownLatch(1);
        this.AppsFlyerLib = new JSONObject();
        this.onAppOpenAttribution = auVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AFInAppEventParameterName(cl clVar) {
        if (AFInAppEventType(clVar)) {
            this.onDeepLinking.add(clVar);
            this.onConversionDataFail.countDown();
            StringBuilder sb = new StringBuilder("[DDL] Added non-organic ");
            sb.append(clVar.getClass().getSimpleName());
            AFLogger.AFInAppEventType(sb.toString());
            return;
        }
        int i2 = this.AppsFlyerInAppPurchaseValidatorListener + 1;
        this.AppsFlyerInAppPurchaseValidatorListener = i2;
        if (i2 == this.AppsFlyerConversionListener) {
            this.onConversionDataFail.countDown();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        return new com.appsflyer.deeplink.DeepLinkResult(null, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ com.appsflyer.deeplink.DeepLinkResult AFInAppEventType(com.appsflyer.internal.ar r9, android.content.Context r10) throws org.json.JSONException, java.lang.InterruptedException {
        /*
        L0:
            long r0 = java.lang.System.currentTimeMillis()
            int r2 = r9.onInstallConversionFailureNative
            r3 = 1
            if (r2 != r3) goto L1e
            org.json.JSONObject r2 = r9.AppsFlyerLib
            com.appsflyer.internal.au r4 = r9.onAppOpenAttribution
            android.content.SharedPreferences r4 = r4.values
            r5 = 0
            java.lang.String r7 = "fg_ts"
            long r4 = r4.getLong(r7, r5)
            long r4 = r0 - r4
            java.lang.String r6 = "from_fg"
            r2.put(r6, r4)
        L1e:
            com.appsflyer.internal.ah r2 = new com.appsflyer.internal.ah
            r2.<init>(r9)
            java.net.HttpURLConnection r2 = r2.AFInAppEventParameterName()
            org.json.JSONObject r4 = r9.AppsFlyerLib
            java.lang.String r5 = "net"
            org.json.JSONArray r4 = r4.optJSONArray(r5)
            if (r4 != 0) goto L36
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
        L36:
            long r6 = java.lang.System.currentTimeMillis()
            int r8 = r9.onInstallConversionFailureNative
            int r8 = r8 - r3
            long r0 = r6 - r0
            r4.put(r8, r0)
            org.json.JSONObject r0 = r9.AppsFlyerLib
            r0.put(r5, r4)
            int r0 = r2.getResponseCode()
            r1 = 200(0xc8, float:2.8E-43)
            r4 = 0
            if (r0 != r1) goto Lc2
            com.appsflyer.internal.ai.valueOf()
            java.lang.String r0 = com.appsflyer.internal.ai.AFInAppEventParameterName(r2)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            java.lang.String r0 = "is_second_ping"
            boolean r0 = r1.optBoolean(r0, r3)
            r9.onValidateInApp = r0
            java.lang.String r0 = "found"
            boolean r0 = r1.optBoolean(r0)
            if (r0 != 0) goto L6e
            r0 = r4
            goto L7f
        L6e:
            java.lang.String r0 = "click_event"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            com.appsflyer.deeplink.DeepLink r0 = com.appsflyer.deeplink.DeepLink.AFKeystoreWrapper(r0)
            org.json.JSONObject r1 = r0.values
            java.lang.String r2 = "is_deferred"
            r1.put(r2, r3)
        L7f:
            if (r0 == 0) goto L87
            com.appsflyer.deeplink.DeepLinkResult r9 = new com.appsflyer.deeplink.DeepLinkResult
            r9.<init>(r0, r4)
            return r9
        L87:
            int r0 = r9.onInstallConversionFailureNative
            if (r0 > r3) goto Lbc
            boolean r0 = r9.values()
            if (r0 == 0) goto Lbc
            boolean r0 = r9.onValidateInApp
            if (r0 == 0) goto Lbc
            java.lang.String r0 = "[DDL] Waiting for referrers..."
            com.appsflyer.AFLogger.AFInAppEventType(r0)
            java.util.concurrent.CountDownLatch r0 = r9.onConversionDataFail
            r0.await()
            org.json.JSONObject r0 = r9.AppsFlyerLib
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r6
            java.lang.String r3 = "rfr_wait"
            r0.put(r3, r1)
            int r0 = r9.AppsFlyerInAppPurchaseValidatorListener
            int r1 = r9.AppsFlyerConversionListener
            if (r0 != r1) goto Lb7
            com.appsflyer.deeplink.DeepLinkResult r9 = new com.appsflyer.deeplink.DeepLinkResult
            r9.<init>(r4, r4)
            return r9
        Lb7:
            r9.AFInAppEventType(r10)
            goto L0
        Lbc:
            com.appsflyer.deeplink.DeepLinkResult r9 = new com.appsflyer.deeplink.DeepLinkResult
            r9.<init>(r4, r4)
            return r9
        Lc2:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "[DDL] Error occurred. Server response code = "
            r9.<init>(r10)
            int r10 = r2.getResponseCode()
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            com.appsflyer.AFLogger.AFInAppEventType(r9)
            com.appsflyer.deeplink.DeepLinkResult r9 = new com.appsflyer.deeplink.DeepLinkResult
            com.appsflyer.deeplink.DeepLinkResult$Error r10 = com.appsflyer.deeplink.DeepLinkResult.Error.HTTP_STATUS_CODE
            r9.<init>(r4, r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.ar.AFInAppEventType(com.appsflyer.internal.ar, android.content.Context):com.appsflyer.deeplink.DeepLinkResult");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void AFInAppEventType(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.ar.AFInAppEventType(android.content.Context):void");
    }

    static /* synthetic */ void AFInAppEventType(ar arVar) {
        ArrayList<cl> arrayList = new ArrayList();
        for (cl clVar : ai.valueOf().init) {
            if (clVar != null && clVar.valueOf != cl.a.NOT_STARTED) {
                arrayList.add(clVar);
            }
        }
        arVar.AppsFlyerConversionListener = arrayList.size();
        for (final cl clVar2 : arrayList) {
            int i2 = AnonymousClass3.AFKeystoreWrapper[clVar2.valueOf.ordinal()];
            if (i2 == 1) {
                StringBuilder sb = new StringBuilder("[DDL] ");
                sb.append(clVar2.values.get("source"));
                sb.append(" referrer collected earlier");
                AFLogger.AFInAppEventType(sb.toString());
                arVar.AFInAppEventParameterName(clVar2);
            } else if (i2 == 2) {
                clVar2.addObserver(new Observer() { // from class: com.appsflyer.internal.ar.1
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        StringBuilder sb2 = new StringBuilder("[DDL] ");
                        sb2.append(clVar2.values.get("source"));
                        sb2.append(" referrer collected via observer");
                        AFLogger.AFInAppEventType(sb2.toString());
                        ar.this.AFInAppEventParameterName((cl) observable);
                    }
                });
            }
        }
    }

    private static boolean AFInAppEventType(cl clVar) {
        Long l2 = (Long) clVar.values.get("click_ts");
        return l2 != null && System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l2.longValue()) < TimeUnit.DAYS.toMillis(1L);
    }

    private Map<String, Object> valueOf(final c.d.b bVar) {
        Boolean bool;
        boolean z = false;
        if (bVar != null && bVar.values != null && ((bool = bVar.AFKeystoreWrapper) == null || !bool.booleanValue())) {
            z = true;
        }
        if (z) {
            return new HashMap<String, Object>() { // from class: com.appsflyer.internal.ar.2
                {
                    put("type", "unhashed");
                    put("value", bVar.values);
                }
            };
        }
        return null;
    }

    private boolean values() {
        List list = (List) this.AFInAppEventType.get("referrers");
        return (list != null ? list.size() : 0) < this.AppsFlyerConversionListener && !this.AFInAppEventType.containsKey("referrers");
    }

    public final void valueOf(DeepLinkResult deepLinkResult) throws JSONException {
        try {
            this.AppsFlyerLib.put("status", deepLinkResult.getStatus().toString());
            this.AppsFlyerLib.put("timeout_value", onInstallConversionDataLoadedNative);
        } catch (JSONException unused) {
        }
        au auVar = this.onAppOpenAttribution;
        auVar.values.edit().putString("ddl", this.AppsFlyerLib.toString()).apply();
        ap.values(deepLinkResult);
    }
}
