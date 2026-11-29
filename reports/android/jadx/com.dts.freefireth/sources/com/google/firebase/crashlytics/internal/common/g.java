package com.google.firebase.crashlytics.internal.common;

import android.os.Process;

/* loaded from: classes.dex */
public abstract class g implements Runnable {
    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        a();
    }
}
