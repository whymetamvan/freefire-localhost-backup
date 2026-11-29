package com.google.firebase.installations.q;

import com.google.firebase.installations.n;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class e {
    private static final long d = TimeUnit.HOURS.toMillis(24);
    private static final long e = TimeUnit.MINUTES.toMillis(30);
    private final n a = n.c();
    private long b;
    private int c;

    e() {
    }

    private synchronized long a(int i2) {
        if (!c(i2)) {
            return d;
        }
        double dPow = Math.pow(2.0d, this.c);
        double dE = this.a.e();
        Double.isNaN(dE);
        return (long) Math.min(dPow + dE, e);
    }

    private static boolean c(int i2) {
        return i2 == 429 || (i2 >= 500 && i2 < 600);
    }

    private static boolean d(int i2) {
        return (i2 >= 200 && i2 < 300) || i2 == 401 || i2 == 404;
    }

    private synchronized void e() {
        this.c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean b() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.c     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L14
            com.google.firebase.installations.n r0 = r5.a     // Catch: java.lang.Throwable -> L17
            long r0 = r0.a()     // Catch: java.lang.Throwable -> L17
            long r2 = r5.b     // Catch: java.lang.Throwable -> L17
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            monitor-exit(r5)
            return r0
        L17:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.q.e.b():boolean");
    }

    public synchronized void f(int i2) {
        if (d(i2)) {
            e();
            return;
        }
        this.c++;
        this.b = this.a.a() + a(i2);
    }
}
