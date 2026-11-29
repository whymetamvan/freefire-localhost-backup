package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult a(Task<TResult> task);
}
