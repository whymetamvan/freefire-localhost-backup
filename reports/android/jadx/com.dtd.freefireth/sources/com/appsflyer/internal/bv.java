package com.appsflyer.internal;

import android.app.Application;
import com.appsflyer.AFLogger;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class bv implements Runnable {
    private static String AFInAppEventType = "https://%sgcdsdk.%s/install_data/v4.0/";
    private static final List<String> valueOf = Arrays.asList("googleplay", "playstore", "googleplaystore");
    private final Application AFInAppEventParameterName;
    final ScheduledExecutorService AFKeystoreWrapper;
    private final int AFVersionDeclaration;
    private final AtomicInteger AppsFlyer2dXConversionCallback;
    private final ai getLevel;
    private final String values;

    bv(ai aiVar, Application application, String str) {
        if (k.values == null) {
            k.values = new k();
        }
        this.AFKeystoreWrapper = k.values.AFInAppEventType();
        this.AppsFlyer2dXConversionCallback = new AtomicInteger(0);
        this.getLevel = aiVar;
        this.AFInAppEventParameterName = application;
        this.values = str;
        this.AFVersionDeclaration = 0;
    }

    private bv(bv bvVar) {
        if (k.values == null) {
            k.values = new k();
        }
        this.AFKeystoreWrapper = k.values.AFInAppEventType();
        this.AppsFlyer2dXConversionCallback = new AtomicInteger(0);
        this.getLevel = bvVar.getLevel;
        this.AFInAppEventParameterName = bvVar.AFInAppEventParameterName;
        this.values = bvVar.values;
        this.AFVersionDeclaration = bvVar.AFVersionDeclaration + 1;
    }

    static void AFInAppEventType(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder("[GCD-A02] Calling onConversionDataSuccess with:\n");
        sb.append(map.toString());
        AFLogger.AFInAppEventType(sb.toString());
        ai.AFInAppEventType.onConversionDataSuccess(map);
    }

    public static void valueOf(String str) {
        if (ai.AFInAppEventType != null) {
            AFLogger.AFInAppEventType("[GCD-A02] Calling onConversionFailure with:\n".concat(String.valueOf(str)));
            ai.AFInAppEventType.onConversionDataFail(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0124 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0152 A[Catch: all -> 0x0288, TryCatch #1 {all -> 0x0288, blocks: (B:26:0x00ef, B:37:0x0143, B:34:0x012f, B:36:0x0133, B:38:0x0152, B:40:0x0192, B:42:0x01a0, B:44:0x01ba, B:46:0x01c0, B:47:0x01cd, B:50:0x01d7, B:52:0x01dd, B:53:0x01ed, B:54:0x01f1, B:55:0x0200, B:57:0x0206, B:58:0x0219, B:61:0x022b, B:63:0x0236, B:65:0x023a, B:67:0x0242, B:69:0x0256, B:73:0x0263, B:72:0x025e, B:62:0x0231), top: B:99:0x00ef, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0192 A[Catch: all -> 0x0288, TryCatch #1 {all -> 0x0288, blocks: (B:26:0x00ef, B:37:0x0143, B:34:0x012f, B:36:0x0133, B:38:0x0152, B:40:0x0192, B:42:0x01a0, B:44:0x01ba, B:46:0x01c0, B:47:0x01cd, B:50:0x01d7, B:52:0x01dd, B:53:0x01ed, B:54:0x01f1, B:55:0x0200, B:57:0x0206, B:58:0x0219, B:61:0x022b, B:63:0x0236, B:65:0x023a, B:67:0x0242, B:69:0x0256, B:73:0x0263, B:72:0x025e, B:62:0x0231), top: B:99:0x00ef, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0284  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.bv.run():void");
    }
}
