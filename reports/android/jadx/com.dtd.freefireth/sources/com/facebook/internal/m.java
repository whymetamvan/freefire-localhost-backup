package com.facebook.internal;

import com.facebook.q;

/* loaded from: classes.dex */
public final /* synthetic */ class m {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[q.a.values().length];
        a = iArr;
        iArr[q.a.OTHER.ordinal()] = 1;
        iArr[q.a.LOGIN_RECOVERABLE.ordinal()] = 2;
        iArr[q.a.TRANSIENT.ordinal()] = 3;
    }
}
