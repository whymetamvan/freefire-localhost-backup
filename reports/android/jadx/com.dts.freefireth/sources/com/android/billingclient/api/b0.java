package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class b0 implements ServiceConnection {
    private final Object a = new Object();
    private boolean b = false;
    private f c;
    final /* synthetic */ e d;

    /* synthetic */ b0(e eVar, f fVar, a0 a0Var) {
        this.d = eVar;
        this.c = fVar;
    }

    private final void c(h hVar) {
        synchronized (this.a) {
            f fVar = this.c;
            if (fVar != null) {
                fVar.onBillingSetupFinished(hVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final /* synthetic */ java.lang.Object a() {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.b0.a():java.lang.Object");
    }

    final /* synthetic */ void b() {
        this.d.a = 0;
        this.d.f = null;
        c(i0.f472m);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        j.d.a.c.f.h.k.l("BillingClient", "Billing service connected.");
        this.d.f = j.d.a.c.f.h.m.j(iBinder);
        e eVar = this.d;
        if (eVar.t(new Callable() { // from class: com.android.billingclient.api.y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                this.a.a();
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.z
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        }, eVar.p()) == null) {
            c(this.d.r());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        j.d.a.c.f.h.k.m("BillingClient", "Billing service disconnected.");
        this.d.f = null;
        this.d.a = 0;
        synchronized (this.a) {
            f fVar = this.c;
            if (fVar != null) {
                fVar.onBillingServiceDisconnected();
            }
        }
    }
}
