package com.appsflyer.internal;

import com.android.billingclient.api.d;
import com.appsflyer.AFLogger;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class av implements Runnable {
    private bh AFInAppEventParameterName;
    com.android.billingclient.api.d AFInAppEventType;
    public final bd AFKeystoreWrapper;
    private final bg AFVersionDeclaration;
    final ba valueOf;
    public final ExecutorService values;

    public av(bd bdVar, bh bhVar, ba baVar, ExecutorService executorService, bg bgVar) {
        this.AFKeystoreWrapper = bdVar;
        this.AFInAppEventParameterName = bhVar;
        this.valueOf = baVar;
        this.values = executorService;
        this.AFVersionDeclaration = bgVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d6 A[LOOP:0: B:22:0x00d0->B:24:0x00d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void AFKeystoreWrapper(com.appsflyer.internal.av r8, final boolean r9, java.util.List r10) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.av.AFKeystoreWrapper(com.appsflyer.internal.av, boolean, java.util.List):void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.AFInAppEventType == null) {
                bh bhVar = this.AFInAppEventParameterName;
                at atVar = new at(this);
                d.a aVarE = com.android.billingclient.api.d.e(bhVar.values);
                aVarE.c(atVar);
                aVarE.b();
                com.android.billingclient.api.d dVarA = aVarE.a();
                this.AFInAppEventType = dVarA;
                dVarA.h(new aw(this));
            }
        } catch (Throwable th) {
            if ((th instanceof NoSuchMethodError) || (th instanceof NoClassDefFoundError)) {
                AFLogger.values("It seems your app uses different Play Billing library version than the SDK. Please use v.3.0.3");
            }
            AFLogger.values("Failed to setup Play billing", th);
        }
    }
}
