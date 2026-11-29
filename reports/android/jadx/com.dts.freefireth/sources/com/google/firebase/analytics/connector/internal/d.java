package com.google.firebase.analytics.connector.internal;

import com.google.firebase.analytics.a.a;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class d {
    final Set<String> a;
    private final a.b b;
    private final com.google.android.gms.measurement.a.a c;
    private final c d;

    public d(com.google.android.gms.measurement.a.a aVar, a.b bVar) {
        this.b = bVar;
        this.c = aVar;
        c cVar = new c(this);
        this.d = cVar;
        aVar.b(cVar);
        this.a = new HashSet();
    }
}
