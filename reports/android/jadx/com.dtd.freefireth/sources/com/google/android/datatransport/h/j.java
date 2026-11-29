package com.google.android.datatransport.h;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
abstract class j {
    static Executor a() {
        return new l(Executors.newSingleThreadExecutor());
    }
}
