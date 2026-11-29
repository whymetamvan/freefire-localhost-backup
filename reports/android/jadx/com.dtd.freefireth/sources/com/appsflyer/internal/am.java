package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.PointF;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.appsflyer.AppsFlyerProperties;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes.dex */
public abstract class am implements Runnable {
    private static String AFKeystoreWrapper = null;
    private static long AFLogger$LogLevel = 0;
    private static char[] getLevel = null;
    private static int onDeepLinkingNative = 0;
    private static int onInstallConversionDataLoadedNative = 1;
    protected static String values;
    private final ai AFInAppEventParameterName;
    public String AFInAppEventType;
    private final Context init;
    public final String valueOf;
    public final String AppsFlyer2dXConversionCallback = UUID.randomUUID().toString();
    public final Map<String, Object> AFVersionDeclaration = AFKeystoreWrapper();

    static {
        AFInAppEventType();
        AFKeystoreWrapper = "v2";
        StringBuilder sb = new StringBuilder("https://%sonelink.%s/shortlink-sdk/");
        sb.append(AFKeystoreWrapper);
        values = sb.toString();
        int i2 = onInstallConversionDataLoadedNative + 121;
        onDeepLinkingNative = i2 % 128;
        int i3 = i2 % 2;
    }

    public am(ai aiVar, Context context, String str) {
        this.AFInAppEventParameterName = aiVar;
        this.init = context;
        this.valueOf = str;
    }

    static void AFInAppEventType() {
        getLevel = new char[]{1452, 43551, 23272, 2818, 48084, 26734, 6395, 51328, 31033, 10668, 56919, 36564};
        AFLogger$LogLevel = -2488149479668928620L;
    }

    private Map<String, Object> AFKeystoreWrapper() {
        HashMap map = new HashMap();
        map.put("build_number", "6.4.0");
        map.put("counter", Integer.valueOf(ai.AFInAppEventParameterName(ai.values(this.init), "appsFlyerCount", false)));
        map.put("model", Build.MODEL);
        map.put("brand", Build.BRAND);
        map.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
        try {
            map.put("app_version_name", this.init.getPackageManager().getPackageInfo(this.init.getPackageName(), 0).versionName);
            int i2 = onDeepLinkingNative + 109;
            onInstallConversionDataLoadedNative = i2 % 128;
            int i3 = i2 % 2;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        map.put("app_id", this.init.getPackageName());
        map.put("platformextension", new an().AFKeystoreWrapper());
        int i4 = onInstallConversionDataLoadedNative + 91;
        onDeepLinkingNative = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    private static String valueOf(int i2, int i3, char c) {
        char[] cArr = new char[i3];
        int i4 = onDeepLinkingNative + 103;
        onInstallConversionDataLoadedNative = i4 % 128;
        int i5 = i4 % 2;
        int i6 = 0;
        while (true) {
            if ((i6 < i3 ? 'H' : (char) 5) != 'H') {
                break;
            }
            cArr[i6] = (char) ((getLevel[i2 + i6] ^ (i6 * AFLogger$LogLevel)) ^ c);
            i6++;
        }
        String str = new String(cArr);
        int i7 = onDeepLinkingNative + 53;
        onInstallConversionDataLoadedNative = i7 % 128;
        if (i7 % 2 != 0) {
            return str;
        }
        int i8 = 24 / 0;
        return str;
    }

    protected abstract void AFKeystoreWrapper(HttpsURLConnection httpsURLConnection);

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = r7.valueOf()
            java.lang.String r2 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "oneLinkUrl: "
            java.lang.String r2 = r3.concat(r2)
            com.appsflyer.AFLogger.AFInAppEventParameterName(r2)
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L73
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L73
            java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Throwable -> L73
            javax.net.ssl.HttpsURLConnection r2 = (javax.net.ssl.HttpsURLConnection) r2     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = "content-type"
            java.lang.String r4 = "application/json"
            r2.setRequestProperty(r3, r4)     // Catch: java.lang.Throwable -> L73
            r3 = 3000(0xbb8, float:4.204E-42)
            r2.setReadTimeout(r3)     // Catch: java.lang.Throwable -> L73
            r2.setConnectTimeout(r3)     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = r7.valueOf     // Catch: java.lang.Throwable -> L73
            r2.setRequestMethod(r3)     // Catch: java.lang.Throwable -> L73
            r7.AFKeystoreWrapper(r2)     // Catch: java.lang.Throwable -> L73
            int r3 = r2.getResponseCode()     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = com.appsflyer.internal.ai.AFInAppEventParameterName(r2)     // Catch: java.lang.Throwable -> L73
            r4 = 200(0xc8, float:2.8E-43)
            r5 = 81
            if (r3 != r4) goto L46
            r4 = 81
            goto L48
        L46:
            r4 = 85
        L48:
            if (r4 == r5) goto L63
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = "Response code = "
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L61
            r0.append(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r3 = " content = "
            r0.append(r3)     // Catch: java.lang.Throwable -> L61
            r0.append(r2)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L61
            goto L9c
        L61:
            r0 = move-exception
            goto L77
        L63:
            int r3 = com.appsflyer.internal.am.onDeepLinkingNative
            int r3 = r3 + 19
            int r4 = r3 % 128
            com.appsflyer.internal.am.onInstallConversionDataLoadedNative = r4
            int r3 = r3 % 2
            java.lang.String r3 = "Status 200 ok"
            com.appsflyer.AFLogger.valueOf(r3)     // Catch: java.lang.Throwable -> L61
            goto L9c
        L73:
            r2 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
        L77:
            java.lang.String r3 = java.lang.String.valueOf(r1)
            java.lang.String r4 = "Error while calling "
            java.lang.String r3 = r4.concat(r3)
            com.appsflyer.AFLogger.valueOf(r3, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " stacktrace: "
            r3.append(r1)
            java.lang.String r0 = r0.toString()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
        L9c:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto Ld6
            int r0 = com.appsflyer.internal.am.onInstallConversionDataLoadedNative
            int r0 = r0 + 45
            int r1 = r0 % 128
            com.appsflyer.internal.am.onDeepLinkingNative = r1
            int r0 = r0 % 2
            java.lang.String r0 = java.lang.String.valueOf(r2)
            java.lang.String r1 = "Connection call succeeded: "
            java.lang.String r0 = r1.concat(r0)
            com.appsflyer.AFLogger.valueOf(r0)
            r7.values(r2)
            int r0 = com.appsflyer.internal.am.onInstallConversionDataLoadedNative
            int r0 = r0 + 87
            int r1 = r0 % 128
            com.appsflyer.internal.am.onDeepLinkingNative = r1
            int r0 = r0 % 2
            r1 = 1
            if (r0 == 0) goto Lcb
            r0 = 0
            goto Lcc
        Lcb:
            r0 = 1
        Lcc:
            if (r0 == r1) goto Ld5
            r0 = 0
            super.hashCode()     // Catch: java.lang.Throwable -> Ld3
            return
        Ld3:
            r0 = move-exception
            throw r0
        Ld5:
            return
        Ld6:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "Connection error: "
            java.lang.String r0 = r1.concat(r0)
            com.appsflyer.AFLogger.AFLogger$LogLevel(r0)
            r7.values()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.am.run():void");
    }

    protected abstract String valueOf();

    protected abstract void values();

    protected abstract void values(String str);

    protected final void values(HttpsURLConnection httpsURLConnection, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, AFKeystoreWrapper);
        String strJoin = TextUtils.join("\u2063", arrayList.toArray());
        StringBuilder sb = new StringBuilder();
        sb.append(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_KEY));
        sb.append(this.AppsFlyer2dXConversionCallback);
        sb.append(AFKeystoreWrapper);
        httpsURLConnection.setRequestProperty(valueOf((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12, (char) (1516 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), ah.valueOf(strJoin, sb.toString()));
        int i2 = onInstallConversionDataLoadedNative + 41;
        onDeepLinkingNative = i2 % 128;
        if (!(i2 % 2 != 0)) {
            return;
        }
        Object[] objArr = null;
        int length = objArr.length;
    }
}
