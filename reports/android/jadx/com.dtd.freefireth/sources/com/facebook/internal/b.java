package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class b {
    private static final String f = "com.facebook.internal.b";

    /* renamed from: g, reason: collision with root package name */
    public static b f596g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f597h = new a(null);
    private String a;
    private long b;
    private String c;
    private String d;
    private boolean e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(l.y.c.f fVar) {
            this();
        }

        private final b a(b bVar) {
            bVar.b = System.currentTimeMillis();
            b.f596g = bVar;
            return bVar;
        }

        private final b b(Context context) {
            b bVarC = c(context);
            if (bVarC != null) {
                return bVarC;
            }
            b bVarD = d(context);
            return bVarD == null ? new b() : bVarD;
        }

        private final b c(Context context) {
            Object objP;
            try {
                if (!g(context)) {
                    return null;
                }
                Method methodG = h0.G("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class);
                if (methodG != null && (objP = h0.P(null, methodG, context)) != null) {
                    Method methodF = h0.F(objP.getClass(), "getId", new Class[0]);
                    Method methodF2 = h0.F(objP.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                    if (methodF != null && methodF2 != null) {
                        b bVar = new b();
                        bVar.a = (String) h0.P(objP, methodF, new Object[0]);
                        Boolean bool = (Boolean) h0.P(objP, methodF2, new Object[0]);
                        bVar.e = bool != null ? bool.booleanValue() : false;
                        return bVar;
                    }
                }
                return null;
            } catch (Exception e) {
                h0.e0("android_id", e);
                return null;
            }
        }

        private final b d(Context context) {
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                if (context.bindService(intent, cVar, 1)) {
                    try {
                        C0056b c0056b = new C0056b(cVar.a());
                        b bVar = new b();
                        bVar.a = c0056b.j();
                        bVar.e = c0056b.m();
                        return bVar;
                    } catch (Exception e) {
                        h0.e0("android_id", e);
                    } finally {
                        context.unbindService(cVar);
                    }
                }
            } catch (SecurityException unused) {
            }
            return null;
        }

        private final String f(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getInstallerPackageName(context.getPackageName());
            }
            return null;
        }

        private final boolean g(Context context) throws ClassNotFoundException {
            Method methodG = h0.G("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            if (methodG == null) {
                return false;
            }
            Object objP = h0.P(null, methodG, context);
            return (objP instanceof Integer) && !(l.y.c.i.a(objP, 0) ^ true);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0083 A[Catch: all -> 0x00f0, Exception -> 0x00f2, TryCatch #5 {Exception -> 0x00f2, all -> 0x00f0, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:10:0x0033, B:12:0x0055, B:15:0x0064, B:21:0x007d, B:23:0x0083, B:25:0x0088, B:27:0x008c, B:17:0x006c, B:48:0x00e8, B:49:0x00ef), top: B:67:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0088 A[Catch: all -> 0x00f0, Exception -> 0x00f2, TryCatch #5 {Exception -> 0x00f2, all -> 0x00f0, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:10:0x0033, B:12:0x0055, B:15:0x0064, B:21:0x007d, B:23:0x0083, B:25:0x0088, B:27:0x008c, B:17:0x006c, B:48:0x00e8, B:49:0x00ef), top: B:67:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x00f0, Exception -> 0x00f2, TRY_LEAVE, TryCatch #5 {Exception -> 0x00f2, all -> 0x00f0, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:10:0x0033, B:12:0x0055, B:15:0x0064, B:21:0x007d, B:23:0x0083, B:25:0x0088, B:27:0x008c, B:17:0x006c, B:48:0x00e8, B:49:0x00ef), top: B:67:0x0010 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.facebook.internal.b e(android.content.Context r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.b.a.e(android.content.Context):com.facebook.internal.b");
        }

        public final boolean h(Context context) throws Throwable {
            l.y.c.i.e(context, "context");
            b bVarE = e(context);
            return bVarE != null && bVarE.k();
        }
    }

    /* renamed from: com.facebook.internal.b$b, reason: collision with other inner class name */
    private static final class C0056b implements IInterface {
        private final IBinder a;

        public C0056b(IBinder iBinder) {
            l.y.c.i.e(iBinder, "binder");
            this.a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.a;
        }

        public final String j() {
            Parcel parcelObtain = Parcel.obtain();
            l.y.c.i.d(parcelObtain, "Parcel.obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            l.y.c.i.d(parcelObtain2, "Parcel.obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final boolean m() {
            Parcel parcelObtain = Parcel.obtain();
            l.y.c.i.d(parcelObtain, "Parcel.obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            l.y.c.i.d(parcelObtain2, "Parcel.obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    private static final class c implements ServiceConnection {
        private final AtomicBoolean a = new AtomicBoolean(false);
        private final BlockingQueue<IBinder> b = new LinkedBlockingDeque();

        public final IBinder a() throws InterruptedException {
            if (!(!this.a.compareAndSet(true, true))) {
                throw new IllegalStateException("Binder already consumed".toString());
            }
            IBinder iBinderTake = this.b.take();
            l.y.c.i.d(iBinderTake, "queue.take()");
            return iBinderTake;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            if (iBinder != null) {
                try {
                    this.b.put(iBinder);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public final String h() {
        if (com.facebook.r.x() && com.facebook.r.e()) {
            return this.a;
        }
        return null;
    }

    public final String i() {
        return this.d;
    }

    public final String j() {
        return this.c;
    }

    public final boolean k() {
        return this.e;
    }
}
