package com.appsflyer.internal;

import android.content.Context;

/* loaded from: classes.dex */
final class x {

    static final class d {
        static final x AFInAppEventType = new x();
    }

    x() {
    }

    private static boolean AFKeystoreWrapper(Context context, String[] strArr) {
        for (String str : strArr) {
            if (ac.AFKeystoreWrapper(context, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final android.location.Location AFInAppEventType(android.content.Context r9) {
        /*
            r8 = this;
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            r1 = 0
            java.lang.String r2 = "location"
            java.lang.Object r2 = r9.getSystemService(r2)     // Catch: java.lang.Throwable -> L5a
            android.location.LocationManager r2 = (android.location.LocationManager) r2     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "network"
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L5a
            r5 = 0
            r4[r5] = r0     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = "android.permission.ACCESS_COARSE_LOCATION"
            r7 = 1
            r4[r7] = r6     // Catch: java.lang.Throwable -> L5a
            boolean r4 = AFKeystoreWrapper(r9, r4)     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L23
            android.location.Location r3 = r2.getLastKnownLocation(r3)     // Catch: java.lang.Throwable -> L5a
            goto L24
        L23:
            r3 = r1
        L24:
            java.lang.String r4 = "gps"
            java.lang.String[] r6 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L5a
            r6[r5] = r0     // Catch: java.lang.Throwable -> L5a
            boolean r9 = AFKeystoreWrapper(r9, r6)     // Catch: java.lang.Throwable -> L5a
            if (r9 == 0) goto L35
            android.location.Location r9 = r2.getLastKnownLocation(r4)     // Catch: java.lang.Throwable -> L5a
            goto L36
        L35:
            r9 = r1
        L36:
            if (r9 != 0) goto L3c
            if (r3 != 0) goto L3c
            r3 = r1
            goto L57
        L3c:
            if (r9 != 0) goto L41
            if (r3 == 0) goto L41
            goto L57
        L41:
            if (r3 != 0) goto L45
            if (r9 != 0) goto L56
        L45:
            long r4 = r3.getTime()     // Catch: java.lang.Throwable -> L5a
            long r6 = r9.getTime()     // Catch: java.lang.Throwable -> L5a
            long r4 = r4 - r6
            r6 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L56
            goto L57
        L56:
            r3 = r9
        L57:
            if (r3 == 0) goto L5a
            r1 = r3
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.x.AFInAppEventType(android.content.Context):android.location.Location");
    }
}
