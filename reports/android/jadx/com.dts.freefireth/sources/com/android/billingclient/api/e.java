package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.h;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONException;

/* loaded from: classes.dex */
class e extends d {
    private volatile int a;
    private final String b;
    private final Handler c;
    private volatile y0 d;
    private Context e;
    private volatile j.d.a.c.f.h.n f;

    /* renamed from: g, reason: collision with root package name */
    private volatile b0 f456g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f457h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f458i;

    /* renamed from: j, reason: collision with root package name */
    private int f459j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f460k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f461l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f462m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f463n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f464o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private ExecutorService v;

    private e(Context context, boolean z, m mVar, String str, String str2, t0 t0Var) {
        this.a = 0;
        this.c = new Handler(Looper.getMainLooper());
        this.f459j = 0;
        this.b = str;
        i(context, mVar, z, null);
    }

    e(String str, boolean z, Context context, l0 l0Var) {
        this.a = 0;
        this.c = new Handler(Looper.getMainLooper());
        this.f459j = 0;
        this.b = s();
        Context applicationContext = context.getApplicationContext();
        this.e = applicationContext;
        this.d = new y0(applicationContext, null);
        this.t = z;
    }

    e(String str, boolean z, Context context, m mVar, t0 t0Var) {
        this(context, z, mVar, s(), null, null);
    }

    static /* bridge */ /* synthetic */ m0 B(e eVar, String str) {
        j.d.a.c.f.h.k.l("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        Bundle bundleG = j.d.a.c.f.h.k.g(eVar.f462m, eVar.t, eVar.b);
        String string = null;
        do {
            try {
                Bundle bundleG0 = eVar.f462m ? eVar.f.G0(9, eVar.e.getPackageName(), str, string, bundleG) : eVar.f.z0(3, eVar.e.getPackageName(), str, string);
                h hVarA = n0.a(bundleG0, "BillingClient", "getPurchase()");
                if (hVarA != i0.f470k) {
                    return new m0(hVarA, null);
                }
                ArrayList<String> stringArrayList = bundleG0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundleG0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundleG0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                for (int i2 = 0; i2 < stringArrayList2.size(); i2++) {
                    String str2 = stringArrayList2.get(i2);
                    String str3 = stringArrayList3.get(i2);
                    j.d.a.c.f.h.k.l("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i2))));
                    try {
                        Purchase purchase = new Purchase(str2, str3);
                        if (TextUtils.isEmpty(purchase.e())) {
                            j.d.a.c.f.h.k.m("BillingClient", "BUG: empty/null token!");
                        }
                        arrayList.add(purchase);
                    } catch (JSONException e) {
                        j.d.a.c.f.h.k.n("BillingClient", "Got an exception trying to decode the purchase!", e);
                        return new m0(i0.f469j, null);
                    }
                }
                string = bundleG0.getString("INAPP_CONTINUATION_TOKEN");
                j.d.a.c.f.h.k.l("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (Exception e2) {
                j.d.a.c.f.h.k.n("BillingClient", "Got exception trying to get purchasesm try to reconnect", e2);
                return new m0(i0.f471l, null);
            }
        } while (!TextUtils.isEmpty(string));
        return new m0(i0.f470k, arrayList);
    }

    private void i(Context context, m mVar, boolean z, t0 t0Var) {
        Context applicationContext = context.getApplicationContext();
        this.e = applicationContext;
        this.d = new y0(applicationContext, mVar, t0Var);
        this.t = z;
        this.u = t0Var != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler p() {
        return Looper.myLooper() == null ? this.c : new Handler(Looper.myLooper());
    }

    private final h q(final h hVar) {
        if (Thread.interrupted()) {
            return hVar;
        }
        this.c.post(new Runnable() { // from class: com.android.billingclient.api.v
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(hVar);
            }
        });
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h r() {
        return (this.a == 0 || this.a == 3) ? i0.f471l : i0.f469j;
    }

    @SuppressLint({"PrivateApi"})
    private static String s() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return "5.0.0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Future t(Callable callable, long j2, final Runnable runnable, Handler handler) {
        double d = j2;
        Double.isNaN(d);
        long j3 = (long) (d * 0.95d);
        if (this.v == null) {
            this.v = Executors.newFixedThreadPool(j.d.a.c.f.h.k.a, new x(this));
        }
        try {
            final Future futureSubmit = this.v.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.u
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    Runnable runnable2 = runnable;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    future.cancel(true);
                    j.d.a.c.f.h.k.m("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, j3);
            return futureSubmit;
        } catch (Exception e) {
            j.d.a.c.f.h.k.n("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    private final void u(String str, final l lVar) {
        h hVarR;
        if (!j()) {
            hVarR = i0.f471l;
        } else if (TextUtils.isEmpty(str)) {
            j.d.a.c.f.h.k.m("BillingClient", "Please provide a valid product type.");
            hVarR = i0.f466g;
        } else if (t(new w(this, str, lVar), 30000L, new Runnable() { // from class: com.android.billingclient.api.t
            @Override // java.lang.Runnable
            public final void run() {
                lVar.a(i0.f472m, j.d.a.c.f.h.b0.t());
            }
        }, p()) != null) {
            return;
        } else {
            hVarR = r();
        }
        lVar.a(hVarR, j.d.a.c.f.h.b0.t());
    }

    final /* synthetic */ Object D(b bVar, c cVar) {
        h hVarA;
        try {
            Bundle bundleB1 = this.f.b1(9, this.e.getPackageName(), bVar.a(), j.d.a.c.f.h.k.c(bVar, this.b));
            int iB = j.d.a.c.f.h.k.b(bundleB1, "BillingClient");
            String strI = j.d.a.c.f.h.k.i(bundleB1, "BillingClient");
            h.a aVarC = h.c();
            aVarC.c(iB);
            aVarC.b(strI);
            hVarA = aVarC.a();
        } catch (Exception e) {
            j.d.a.c.f.h.k.n("BillingClient", "Error acknowledge purchase!", e);
            hVarA = i0.f471l;
        }
        cVar.a(hVarA);
        return null;
    }

    final /* synthetic */ Object E(i iVar, j jVar) {
        int iH;
        String strI;
        String strA = iVar.a();
        try {
            j.d.a.c.f.h.k.l("BillingClient", "Consuming purchase with token: " + strA);
            if (this.f462m) {
                Bundle bundleL = this.f.L(9, this.e.getPackageName(), strA, j.d.a.c.f.h.k.d(iVar, this.f462m, this.b));
                iH = bundleL.getInt("RESPONSE_CODE");
                strI = j.d.a.c.f.h.k.i(bundleL, "BillingClient");
            } else {
                iH = this.f.H(3, this.e.getPackageName(), strA);
                strI = "";
            }
            h.a aVarC = h.c();
            aVarC.c(iH);
            aVarC.b(strI);
            h hVarA = aVarC.a();
            if (iH == 0) {
                j.d.a.c.f.h.k.l("BillingClient", "Successfully consumed purchase.");
            } else {
                j.d.a.c.f.h.k.m("BillingClient", "Error consuming purchase with token. Response code: " + iH);
            }
            jVar.a(hVarA, strA);
            return null;
        } catch (Exception e) {
            j.d.a.c.f.h.k.n("BillingClient", "Error consuming purchase!", e);
            jVar.a(i0.f471l, strA);
            return null;
        }
    }

    final /* synthetic */ Object F(String str, List list, String str2, o oVar) {
        String strI;
        int i2;
        String str3;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i3 = 0;
        while (true) {
            strI = "Item is unavailable for purchase.";
            if (i3 >= size) {
                strI = "";
                i2 = 0;
                break;
            }
            int i4 = i3 + 20;
            ArrayList arrayList2 = new ArrayList(list.subList(i3, i4 > size ? size : i4));
            ArrayList<String> arrayList3 = new ArrayList<>();
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                arrayList3.add(((s0) arrayList2.get(i5)).a());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList3);
            bundle.putString("playBillingLibraryVersion", this.b);
            try {
                Bundle bundleE = this.f463n ? this.f.E(10, this.e.getPackageName(), str, bundle, j.d.a.c.f.h.k.e(this.f459j, this.t, this.b, null, arrayList2)) : this.f.X(3, this.e.getPackageName(), str, bundle);
                if (bundleE == null) {
                    str3 = "querySkuDetailsAsync got null sku details list";
                    break;
                }
                if (bundleE.containsKey("DETAILS_LIST")) {
                    ArrayList<String> stringArrayList = bundleE.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList == null) {
                        str3 = "querySkuDetailsAsync got null response list";
                        break;
                    }
                    for (int i6 = 0; i6 < stringArrayList.size(); i6++) {
                        try {
                            SkuDetails skuDetails = new SkuDetails(stringArrayList.get(i6));
                            j.d.a.c.f.h.k.l("BillingClient", "Got sku details: ".concat(skuDetails.toString()));
                            arrayList.add(skuDetails);
                        } catch (JSONException e) {
                            j.d.a.c.f.h.k.n("BillingClient", "Got a JSON exception trying to decode SkuDetails.", e);
                            strI = "Error trying to decode SkuDetails.";
                            arrayList = null;
                            i2 = 6;
                            h.a aVarC = h.c();
                            aVarC.c(i2);
                            aVarC.b(strI);
                            oVar.onSkuDetailsResponse(aVarC.a(), arrayList);
                            return null;
                        }
                    }
                    i3 = i4;
                } else {
                    int iB = j.d.a.c.f.h.k.b(bundleE, "BillingClient");
                    strI = j.d.a.c.f.h.k.i(bundleE, "BillingClient");
                    if (iB != 0) {
                        j.d.a.c.f.h.k.m("BillingClient", "getSkuDetails() failed. Response code: " + iB);
                        i2 = iB;
                    } else {
                        j.d.a.c.f.h.k.m("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a detail list.");
                    }
                }
            } catch (Exception e2) {
                j.d.a.c.f.h.k.n("BillingClient", "querySkuDetailsAsync got a remote exception (try to reconnect).", e2);
                i2 = -1;
                strI = "Service connection is disconnected.";
                arrayList = null;
            }
        }
        j.d.a.c.f.h.k.m("BillingClient", str3);
        arrayList = null;
        i2 = 4;
        h.a aVarC2 = h.c();
        aVarC2.c(i2);
        aVarC2.b(strI);
        oVar.onSkuDetailsResponse(aVarC2.a(), arrayList);
        return null;
    }

    @Override // com.android.billingclient.api.d
    public final void a(final b bVar, final c cVar) {
        h hVarR;
        if (!j()) {
            hVarR = i0.f471l;
        } else if (TextUtils.isEmpty(bVar.a())) {
            j.d.a.c.f.h.k.m("BillingClient", "Please provide a valid purchase token.");
            hVarR = i0.f468i;
        } else if (!this.f462m) {
            hVarR = i0.b;
        } else if (t(new Callable() { // from class: com.android.billingclient.api.d1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                this.a.D(bVar, cVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.e1
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(i0.f472m);
            }
        }, p()) != null) {
            return;
        } else {
            hVarR = r();
        }
        cVar.a(hVarR);
    }

    @Override // com.android.billingclient.api.d
    public final void b(final i iVar, final j jVar) {
        h hVarR;
        if (!j()) {
            hVarR = i0.f471l;
        } else if (t(new Callable() { // from class: com.android.billingclient.api.b1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                this.a.E(iVar, jVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.c1
            @Override // java.lang.Runnable
            public final void run() {
                jVar.a(i0.f472m, iVar.a());
            }
        }, p()) != null) {
            return;
        } else {
            hVarR = r();
        }
        jVar.a(hVarR, iVar.a());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    @Override // com.android.billingclient.api.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.billingclient.api.h c(java.lang.String r2) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.e.c(java.lang.String):com.android.billingclient.api.h");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f5 A[Catch: Exception -> 0x0335, CancellationException -> 0x033d, TimeoutException -> 0x033f, TryCatch #4 {CancellationException -> 0x033d, TimeoutException -> 0x033f, Exception -> 0x0335, blocks: (B:122:0x02e3, B:124:0x02f5, B:126:0x031b), top: B:143:0x02e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x031b A[Catch: Exception -> 0x0335, CancellationException -> 0x033d, TimeoutException -> 0x033f, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x033d, TimeoutException -> 0x033f, Exception -> 0x0335, blocks: (B:122:0x02e3, B:124:0x02f5, B:126:0x031b), top: B:143:0x02e3 }] */
    @Override // com.android.billingclient.api.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.billingclient.api.h d(android.app.Activity r32, final com.android.billingclient.api.g r33) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.e.d(android.app.Activity, com.android.billingclient.api.g):com.android.billingclient.api.h");
    }

    @Override // com.android.billingclient.api.d
    public void f(String str, l lVar) {
        u(str, lVar);
    }

    @Override // com.android.billingclient.api.d
    public final void g(n nVar, final o oVar) {
        h hVarR;
        if (j()) {
            final String strA = nVar.a();
            List<String> listB = nVar.b();
            if (TextUtils.isEmpty(strA)) {
                j.d.a.c.f.h.k.m("BillingClient", "Please fix the input params. SKU type can't be empty.");
                hVarR = i0.f;
            } else if (listB != null) {
                final ArrayList arrayList = new ArrayList();
                for (String str : listB) {
                    q0 q0Var = new q0(null);
                    q0Var.a(str);
                    arrayList.add(q0Var.b());
                }
                final String str2 = null;
                if (t(new Callable(strA, arrayList, str2, oVar) { // from class: com.android.billingclient.api.a1
                    public final /* synthetic */ String b;
                    public final /* synthetic */ List c;
                    public final /* synthetic */ o d;

                    {
                        this.d = oVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        this.a.F(this.b, this.c, null, this.d);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        oVar.onSkuDetailsResponse(i0.f472m, null);
                    }
                }, p()) != null) {
                    return;
                } else {
                    hVarR = r();
                }
            } else {
                j.d.a.c.f.h.k.m("BillingClient", "Please fix the input params. The list of SKUs can't be empty - set SKU list or SkuWithOffer list.");
                hVarR = i0.e;
            }
        } else {
            hVarR = i0.f471l;
        }
        oVar.onSkuDetailsResponse(hVarR, null);
    }

    @Override // com.android.billingclient.api.d
    public final void h(f fVar) {
        ServiceInfo serviceInfo;
        String str;
        if (j()) {
            j.d.a.c.f.h.k.l("BillingClient", "Service connection is valid. No need to re-initialize.");
            fVar.onBillingSetupFinished(i0.f470k);
            return;
        }
        if (this.a == 1) {
            j.d.a.c.f.h.k.m("BillingClient", "Client is already in the process of connecting to billing service.");
            fVar.onBillingSetupFinished(i0.d);
            return;
        }
        if (this.a == 3) {
            j.d.a.c.f.h.k.m("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            fVar.onBillingSetupFinished(i0.f471l);
            return;
        }
        this.a = 1;
        this.d.d();
        j.d.a.c.f.h.k.l("BillingClient", "Starting in-app billing setup.");
        this.f456g = new b0(this, fVar, null);
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
        List<ResolveInfo> listQueryIntentServices = this.e.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty() && (serviceInfo = listQueryIntentServices.get(0).serviceInfo) != null) {
            String str2 = serviceInfo.packageName;
            String str3 = serviceInfo.name;
            if (!GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE.equals(str2) || str3 == null) {
                str = "The device doesn't have valid Play Store.";
            } else {
                ComponentName componentName = new ComponentName(str2, str3);
                Intent intent2 = new Intent(intent);
                intent2.setComponent(componentName);
                intent2.putExtra("playBillingLibraryVersion", this.b);
                if (this.e.bindService(intent2, this.f456g, 1)) {
                    j.d.a.c.f.h.k.l("BillingClient", "Service was bonded successfully.");
                    return;
                }
                str = "Connection to Billing service is blocked.";
            }
            j.d.a.c.f.h.k.m("BillingClient", str);
        }
        this.a = 0;
        j.d.a.c.f.h.k.l("BillingClient", "Billing service unavailable on device.");
        fVar.onBillingSetupFinished(i0.c);
    }

    public final boolean j() {
        return (this.a != 2 || this.f == null || this.f456g == null) ? false : true;
    }

    final /* synthetic */ void o(h hVar) {
        if (this.d.c() != null) {
            this.d.c().onPurchasesUpdated(hVar, null);
        } else {
            this.d.b();
            j.d.a.c.f.h.k.m("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    final /* synthetic */ Bundle x(int i2, String str, String str2, g gVar, Bundle bundle) {
        return this.f.S(i2, this.e.getPackageName(), str, str2, null, bundle);
    }

    final /* synthetic */ Bundle y(String str, String str2) {
        return this.f.K0(3, this.e.getPackageName(), str, str2, null);
    }
}
