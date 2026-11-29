package j.d.a.e.a.a.i;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Messenger;

/* loaded from: classes.dex */
public class e implements j.d.a.e.a.a.f {

    /* renamed from: m, reason: collision with root package name */
    static final int f2005m = -908767821;
    private final Context b;
    private final NotificationManager c;
    private String d;
    private j.d.a.e.a.a.f e;

    /* renamed from: g, reason: collision with root package name */
    private Notification f2006g;

    /* renamed from: h, reason: collision with root package name */
    private Notification f2007h;

    /* renamed from: i, reason: collision with root package name */
    private CharSequence f2008i;

    /* renamed from: j, reason: collision with root package name */
    private String f2009j;

    /* renamed from: k, reason: collision with root package name */
    private PendingIntent f2010k;

    /* renamed from: l, reason: collision with root package name */
    private j.d.a.e.a.a.b f2011l;
    private int a = -1;
    final a f = c.a();

    public interface a {
        void a(long j2);

        void b(long j2);

        void c(PendingIntent pendingIntent);

        Notification d(Context context);

        void e(CharSequence charSequence);

        void f(long j2);

        void setIcon(int i2);

        void setTitle(CharSequence charSequence);
    }

    e(Context context, CharSequence charSequence) {
        this.b = context;
        this.f2008i = charSequence;
        this.c = (NotificationManager) context.getSystemService("notification");
        Notification notification = new Notification();
        this.f2006g = notification;
        this.f2007h = notification;
    }

    public void a() {
        j.d.a.e.a.a.f fVar = this.e;
        if (fVar != null) {
            fVar.onDownloadStateChanged(this.a);
        }
    }

    public void b(PendingIntent pendingIntent) {
        this.f2010k = pendingIntent;
    }

    public void c(Messenger messenger) {
        j.d.a.e.a.a.f fVarA = j.d.a.e.a.a.c.a(messenger);
        this.e = fVarA;
        j.d.a.e.a.a.b bVar = this.f2011l;
        if (bVar != null) {
            fVarA.onDownloadProgress(bVar);
        }
        int i2 = this.a;
        if (i2 != -1) {
            this.e.onDownloadStateChanged(i2);
        }
    }

    @Override // j.d.a.e.a.a.f
    public void onDownloadProgress(j.d.a.e.a.a.b bVar) {
        Notification notificationD;
        this.f2011l = bVar;
        j.d.a.e.a.a.f fVar = this.e;
        if (fVar != null) {
            fVar.onDownloadProgress(bVar);
        }
        if (bVar.a <= 0) {
            notificationD = new Notification.Builder(this.b).setSmallIcon(R.drawable.stat_sys_download).setTicker(this.d).setContentTitle(this.f2008i).setContentText(this.f2009j).setContentIntent(this.f2010k).build();
            this.f2006g = notificationD;
        } else {
            this.f.b(bVar.b);
            this.f.a(bVar.a);
            this.f.setIcon(R.drawable.stat_sys_download);
            this.f.c(this.f2010k);
            this.f.e(((Object) this.f2008i) + ": " + this.f2009j);
            this.f.setTitle(this.f2008i);
            this.f.f(bVar.c);
            notificationD = this.f.d(this.b);
        }
        this.f2007h = notificationD;
        this.c.notify(f2005m, this.f2007h);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    @Override // j.d.a.e.a.a.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDownloadStateChanged(int r7) {
        /*
            r6 = this;
            j.d.a.e.a.a.f r0 = r6.e
            if (r0 == 0) goto L7
            r0.onDownloadStateChanged(r7)
        L7:
            int r0 = r6.a
            if (r7 == r0) goto Lc4
            r6.a = r7
            r0 = 1
            if (r7 == r0) goto Lc4
            android.app.PendingIntent r1 = r6.f2010k
            if (r1 != 0) goto L16
            goto Lc4
        L16:
            r1 = 17301634(0x1080082, float:2.497962E-38)
            r2 = 2
            r3 = 0
            r4 = 17301642(0x108008a, float:2.4979642E-38)
            if (r7 == 0) goto L51
            r5 = 7
            if (r7 == r5) goto L49
            if (r7 == r2) goto L42
            r5 = 3
            if (r7 == r5) goto L42
            r5 = 4
            if (r7 == r5) goto L3f
            r5 = 5
            if (r7 == r5) goto L49
            switch(r7) {
                case 15: goto L38;
                case 16: goto L38;
                case 17: goto L38;
                case 18: goto L38;
                case 19: goto L38;
                default: goto L31;
            }
        L31:
            android.content.Context r1 = r6.b
            int r7 = j.d.a.e.a.a.e.f(r1, r7)
            goto L5a
        L38:
            android.content.Context r0 = r6.b
            int r7 = j.d.a.e.a.a.e.f(r0, r7)
            goto L59
        L3f:
            r1 = 17301633(0x1080081, float:2.4979616E-38)
        L42:
            android.content.Context r3 = r6.b
            int r7 = j.d.a.e.a.a.e.f(r3, r7)
            goto L5d
        L49:
            android.content.Context r0 = r6.b
            int r7 = j.d.a.e.a.a.e.f(r0, r7)
            r0 = 0
            goto L5d
        L51:
            android.content.Context r7 = r6.b
            java.lang.String r0 = "state_unknown"
            int r7 = j.d.a.e.a.a.e.l(r7, r0)
        L59:
            r0 = 0
        L5a:
            r1 = 17301642(0x108008a, float:2.4979642E-38)
        L5d:
            android.content.Context r3 = r6.b
            java.lang.String r7 = r3.getString(r7)
            r6.f2009j = r7
            java.lang.CharSequence r7 = r6.f2008i
            java.lang.String r7 = r7.toString()
            r6.d = r7
            android.app.Notification$Builder r7 = new android.app.Notification$Builder
            android.content.Context r3 = r6.b
            r7.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.CharSequence r4 = r6.f2008i
            r3.append(r4)
            java.lang.String r4 = ": "
            r3.append(r4)
            java.lang.String r4 = r6.f2009j
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.app.Notification$Builder r7 = r7.setTicker(r3)
            android.app.Notification$Builder r7 = r7.setSmallIcon(r1)
            java.lang.String r1 = r6.d
            android.app.Notification$Builder r7 = r7.setContentTitle(r1)
            java.lang.String r1 = r6.f2009j
            android.app.Notification$Builder r7 = r7.setContentText(r1)
            android.app.PendingIntent r1 = r6.f2010k
            android.app.Notification$Builder r7 = r7.setContentIntent(r1)
            android.app.Notification r7 = r7.build()
            r6.f2007h = r7
            if (r0 == 0) goto Lb2
            int r0 = r7.flags
            r0 = r0 | r2
            goto Lba
        Lb2:
            int r0 = r7.flags
            r0 = r0 & (-3)
            r7.flags = r0
            r0 = r0 | 16
        Lba:
            r7.flags = r0
            android.app.NotificationManager r0 = r6.c
            int r1 = j.d.a.e.a.a.i.e.f2005m
            r0.notify(r1, r7)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.a.e.a.a.i.e.onDownloadStateChanged(int):void");
    }

    @Override // j.d.a.e.a.a.f
    public void onServiceConnected(Messenger messenger) {
    }
}
