package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public final class bt {
    public static boolean values(Context context) throws ClassNotFoundException {
        if (Build.VERSION.SDK_INT >= 26) {
            return context.getPackageManager().isInstantApp();
        }
        try {
            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
