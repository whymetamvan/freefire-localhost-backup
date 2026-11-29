package com.google.android.gms.common.n;

import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;

@Deprecated
/* loaded from: classes.dex */
public class b {
    public static String a(PowerManager.WakeLock wakeLock, String str) {
        String strValueOf = String.valueOf((Process.myPid() << 32) | System.identityHashCode(wakeLock));
        if (true == TextUtils.isEmpty(str)) {
            str = "";
        }
        return String.valueOf(strValueOf).concat(String.valueOf(str));
    }
}
