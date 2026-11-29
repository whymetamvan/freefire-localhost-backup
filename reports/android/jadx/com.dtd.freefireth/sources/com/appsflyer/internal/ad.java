package com.appsflyer.internal;

import android.content.ContentResolver;
import android.os.Build;
import android.provider.Settings;
import com.android.billingclient.api.Purchase;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.compat.function.Consumer;
import com.appsflyer.compat.function.Function;
import com.appsflyer.internal.c;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ad {
    static String AFInAppEventParameterName;
    static Boolean AFKeystoreWrapper;
    public final Consumer<String> AFInAppEventType;
    public final boolean init;
    public final Consumer<String> valueOf;
    public final Function<List<Purchase>, Map<String, String>> values;

    public ad() {
    }

    public ad(Function<List<Purchase>, Map<String, String>> function, Consumer<String> consumer, Consumer<String> consumer2, boolean z) {
        this.values = function;
        this.AFInAppEventType = consumer;
        this.valueOf = consumer2;
        this.init = z;
    }

    public static c.d.b AFInAppEventParameterName(ContentResolver contentResolver) {
        String string;
        if (!values() || contentResolver == null || AppsFlyerProperties.getInstance().getString("amazon_aid") != null || !"Amazon".equals(Build.MANUFACTURER)) {
            return null;
        }
        int i2 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 2);
        if (i2 == 0) {
            return new c.d.b(Settings.Secure.getString(contentResolver, "advertising_id"), Boolean.FALSE);
        }
        if (i2 == 2) {
            return null;
        }
        try {
            string = Settings.Secure.getString(contentResolver, "advertising_id");
        } catch (Throwable th) {
            AFLogger.valueOf("Couldn't fetch Amazon Advertising ID (Ad-Tracking is limited!)", th);
            string = "";
        }
        return new c.d.b(string, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:13:0x003a, B:15:0x0040), top: B:57:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb A[PHI: r7 r8
      0x00eb: PHI (r7v11 java.lang.Boolean) = (r7v3 java.lang.Boolean), (r7v10 java.lang.Boolean), (r7v10 java.lang.Boolean) binds: [B:27:0x0088, B:32:0x00a0, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r8v8 java.lang.String) = (r8v2 java.lang.String), (r8v7 java.lang.String), (r8v7 java.lang.String) binds: [B:27:0x0088, B:32:0x00a0, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.appsflyer.internal.c.d.b AFInAppEventType(android.content.Context r12, java.util.Map<java.lang.String, java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.ad.AFInAppEventType(android.content.Context, java.util.Map):com.appsflyer.internal.c$d$b");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.appsflyer.internal.c.d.b values(android.content.Context r5) {
        /*
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = com.appsflyer.internal.ad.AFInAppEventParameterName
            r2 = 1
            if (r1 == 0) goto Lb
            r3 = 1
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r4 = 0
            if (r3 == 0) goto L11
        Lf:
            r5 = r4
            goto L4e
        L11:
            java.lang.Boolean r1 = com.appsflyer.internal.ad.AFKeystoreWrapper
            if (r1 == 0) goto L1b
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L27
        L1b:
            java.lang.Boolean r1 = com.appsflyer.internal.ad.AFKeystoreWrapper
            if (r1 != 0) goto L4c
            java.lang.String r1 = "collectOAID"
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 == 0) goto L4c
        L27:
            com.appsflyer.oaid.OaidClient r1 = new com.appsflyer.oaid.OaidClient     // Catch: java.lang.Throwable -> L45
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L45
            boolean r5 = r0.isEnableLog()     // Catch: java.lang.Throwable -> L45
            r1.setLogging(r5)     // Catch: java.lang.Throwable -> L45
            com.appsflyer.oaid.OaidClient$Info r5 = r1.fetch()     // Catch: java.lang.Throwable -> L45
            if (r5 == 0) goto L4c
            java.lang.String r0 = r5.getId()     // Catch: java.lang.Throwable -> L45
            java.lang.Boolean r5 = r5.getLat()     // Catch: java.lang.Throwable -> L43
            r1 = r0
            goto L4e
        L43:
            r1 = r0
            goto L46
        L45:
            r1 = r4
        L46:
            java.lang.String r5 = "No OAID library"
            com.appsflyer.AFLogger.AFInAppEventType(r5)
            goto Lf
        L4c:
            r5 = r4
            r1 = r5
        L4e:
            if (r1 == 0) goto L5c
            com.appsflyer.internal.c$d$b r0 = new com.appsflyer.internal.c$d$b
            r0.<init>(r1, r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            r0.valueOf = r5
            return r0
        L5c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.ad.values(android.content.Context):com.appsflyer.internal.c$d$b");
    }

    private static boolean values() {
        Boolean bool = AFKeystoreWrapper;
        return bool == null || bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ad.class == obj.getClass()) {
            ad adVar = (ad) obj;
            if (this.init != adVar.init) {
                return false;
            }
            Function<List<Purchase>, Map<String, String>> function = this.values;
            if (function == null ? adVar.values != null : !function.equals(adVar.values)) {
                return false;
            }
            Consumer<String> consumer = this.AFInAppEventType;
            if (consumer == null ? adVar.AFInAppEventType != null : !consumer.equals(adVar.AFInAppEventType)) {
                return false;
            }
            Consumer<String> consumer2 = this.valueOf;
            Consumer<String> consumer3 = adVar.valueOf;
            if (consumer2 != null) {
                return consumer2.equals(consumer3);
            }
            if (consumer3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Function<List<Purchase>, Map<String, String>> function = this.values;
        int iHashCode = (function != null ? function.hashCode() : 0) * 31;
        Consumer<String> consumer = this.AFInAppEventType;
        int iHashCode2 = (iHashCode + (consumer != null ? consumer.hashCode() : 0)) * 31;
        Consumer<String> consumer2 = this.valueOf;
        return ((iHashCode2 + (consumer2 != null ? consumer2.hashCode() : 0)) * 31) + (this.init ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArsFeatureParams{additionalParameters=");
        sb.append(this.values);
        sb.append(", success=");
        sb.append(this.AFInAppEventType);
        sb.append(", failure=");
        sb.append(this.valueOf);
        sb.append(", sandbox=");
        sb.append(this.init);
        sb.append('}');
        return sb.toString();
    }
}
