package j.d.a.e.a.a.i;

import android.app.PendingIntent;
import j.d.a.e.a.a.i.e;

/* loaded from: classes.dex */
public class i implements e.a {
    CharSequence a;
    CharSequence b;
    int c;
    long d = -1;
    long e = -1;
    long f;

    /* renamed from: g, reason: collision with root package name */
    PendingIntent f2020g;

    @Override // j.d.a.e.a.a.i.e.a
    public void a(long j2) {
        this.d = j2;
    }

    @Override // j.d.a.e.a.a.i.e.a
    public void b(long j2) {
        this.e = j2;
    }

    @Override // j.d.a.e.a.a.i.e.a
    public void c(PendingIntent pendingIntent) {
        this.f2020g = pendingIntent;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @Override // j.d.a.e.a.a.i.e.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.Notification d(android.content.Context r11) {
        /*
            r10 = this;
            android.app.Notification$Builder r0 = new android.app.Notification$Builder
            r0.<init>(r11)
            java.lang.CharSequence r1 = r10.a
            r0.setContentTitle(r1)
            long r1 = r10.d
            r3 = 1
            r4 = 0
            r5 = 0
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 <= 0) goto L27
            r5 = -1
            long r7 = r10.e
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 == 0) goto L27
            r5 = 8
            long r1 = r1 >> r5
            int r2 = (int) r1
            long r5 = r7 >> r5
            int r1 = (int) r5
            r0.setProgress(r2, r1, r4)
            goto L2a
        L27:
            r0.setProgress(r4, r4, r3)
        L2a:
            long r1 = r10.e
            long r5 = r10.d
            java.lang.String r1 = j.d.a.e.a.a.e.e(r1, r5)
            r0.setContentText(r1)
            java.lang.String r1 = "time_remaining_notification"
            int r1 = j.d.a.e.a.a.e.l(r11, r1)
            java.lang.Object[] r2 = new java.lang.Object[r3]
            long r5 = r10.f
            java.lang.String r5 = j.d.a.e.a.a.e.m(r5)
            r2[r4] = r5
            java.lang.String r11 = r11.getString(r1, r2)
            r0.setContentInfo(r11)
            int r11 = r10.c
            if (r11 == 0) goto L51
            goto L54
        L51:
            r11 = 17301633(0x1080081, float:2.4979616E-38)
        L54:
            r0.setSmallIcon(r11)
            r0.setOngoing(r3)
            java.lang.CharSequence r11 = r10.b
            r0.setTicker(r11)
            android.app.PendingIntent r11 = r10.f2020g
            r0.setContentIntent(r11)
            r0.setOnlyAlertOnce(r3)
            android.app.Notification r11 = r0.getNotification()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.a.e.a.a.i.i.d(android.content.Context):android.app.Notification");
    }

    @Override // j.d.a.e.a.a.i.e.a
    public void e(CharSequence charSequence) {
        this.b = charSequence;
    }

    @Override // j.d.a.e.a.a.i.e.a
    public void f(long j2) {
        this.f = j2;
    }

    @Override // j.d.a.e.a.a.i.e.a
    public void setIcon(int i2) {
        this.c = i2;
    }

    @Override // j.d.a.e.a.a.i.e.a
    public void setTitle(CharSequence charSequence) {
        this.a = charSequence;
    }
}
