package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
class TopicsSubscriber {

    /* renamed from: j, reason: collision with root package name */
    private static final long f1455j = TimeUnit.HOURS.toSeconds(8);
    private final Context a;
    private final Metadata b;
    private final GmsRpc c;
    private final FirebaseMessaging d;
    private final FirebaseInstallationsApi e;

    /* renamed from: g, reason: collision with root package name */
    private final ScheduledExecutorService f1456g;

    /* renamed from: i, reason: collision with root package name */
    private final t0 f1458i;
    private final Map<String, ArrayDeque<TaskCompletionSource<Void>>> f = new h.f.a();

    /* renamed from: h, reason: collision with root package name */
    private boolean f1457h = false;

    private TopicsSubscriber(FirebaseMessaging firebaseMessaging, FirebaseInstallationsApi firebaseInstallationsApi, Metadata metadata, t0 t0Var, GmsRpc gmsRpc, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = firebaseMessaging;
        this.e = firebaseInstallationsApi;
        this.b = metadata;
        this.f1458i = t0Var;
        this.c = gmsRpc;
        this.a = context;
        this.f1456g = scheduledExecutorService;
    }

    private void a(s0 s0Var, TaskCompletionSource<Void> taskCompletionSource) {
        ArrayDeque<TaskCompletionSource<Void>> arrayDeque;
        synchronized (this.f) {
            String strE = s0Var.e();
            if (this.f.containsKey(strE)) {
                arrayDeque = this.f.get(strE);
            } else {
                ArrayDeque<TaskCompletionSource<Void>> arrayDeque2 = new ArrayDeque<>();
                this.f.put(strE, arrayDeque2);
                arrayDeque = arrayDeque2;
            }
            arrayDeque.add(taskCompletionSource);
        }
    }

    private static <T> T b(Task<T> task) throws IOException {
        try {
            return (T) com.google.android.gms.tasks.d.b(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        } catch (TimeoutException e3) {
            e = e3;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    private void c(String str) throws IOException {
        b(this.c.k((String) b(this.e.e()), this.d.blockingGetToken(), str));
    }

    private void d(String str) throws IOException {
        b(this.c.l((String) b(this.e.e()), this.d.blockingGetToken(), str));
    }

    static Task<TopicsSubscriber> e(final FirebaseMessaging firebaseMessaging, final FirebaseInstallationsApi firebaseInstallationsApi, final Metadata metadata, final GmsRpc gmsRpc, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return com.google.android.gms.tasks.d.c(scheduledExecutorService, new Callable(context, scheduledExecutorService, firebaseMessaging, firebaseInstallationsApi, metadata, gmsRpc) { // from class: com.google.firebase.messaging.u0
            private final Context a;
            private final ScheduledExecutorService b;
            private final FirebaseMessaging c;
            private final FirebaseInstallationsApi d;
            private final Metadata e;
            private final GmsRpc f;

            {
                this.a = context;
                this.b = scheduledExecutorService;
                this.c = firebaseMessaging;
                this.d = firebaseInstallationsApi;
                this.e = metadata;
                this.f = gmsRpc;
            }

            @Override // java.util.concurrent.Callable
            public Object call() {
                return TopicsSubscriber.i(this.a, this.b, this.c, this.d, this.e, this.f);
            }
        });
    }

    static boolean g() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    static final /* synthetic */ TopicsSubscriber i(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, FirebaseInstallationsApi firebaseInstallationsApi, Metadata metadata, GmsRpc gmsRpc) {
        return new TopicsSubscriber(firebaseMessaging, firebaseInstallationsApi, metadata, t0.b(context, scheduledExecutorService), gmsRpc, context, scheduledExecutorService);
    }

    private void j(s0 s0Var) {
        synchronized (this.f) {
            String strE = s0Var.e();
            if (this.f.containsKey(strE)) {
                ArrayDeque<TaskCompletionSource<Void>> arrayDeque = this.f.get(strE);
                TaskCompletionSource<Void> taskCompletionSourcePoll = arrayDeque.poll();
                if (taskCompletionSourcePoll != null) {
                    taskCompletionSourcePoll.c(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.f.remove(strE);
                }
            }
        }
    }

    private void o() {
        if (h()) {
            return;
        }
        s(0L);
    }

    boolean f() {
        return this.f1458i.c() != null;
    }

    synchronized boolean h() {
        return this.f1457h;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean k(com.google.firebase.messaging.s0 r7) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.k(com.google.firebase.messaging.s0):boolean");
    }

    void l(Runnable runnable, long j2) {
        this.f1456g.schedule(runnable, j2, TimeUnit.SECONDS);
    }

    Task<Void> m(s0 s0Var) {
        this.f1458i.a(s0Var);
        TaskCompletionSource<Void> taskCompletionSource = new TaskCompletionSource<>();
        a(s0Var, taskCompletionSource);
        return taskCompletionSource.a();
    }

    synchronized void n(boolean z) {
        this.f1457h = z;
    }

    void p() {
        if (f()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> q(String str) {
        Task<Void> taskM = m(s0.f(str));
        p();
        return taskM;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (g() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean r() {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.t0 r0 = r2.f1458i     // Catch: java.lang.Throwable -> L2b
            com.google.firebase.messaging.s0 r0 = r0.c()     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L19
            boolean r0 = g()     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L16
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "topic sync succeeded"
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L2b
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            r0 = 1
            return r0
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            boolean r1 = r2.k(r0)
            if (r1 != 0) goto L22
            r0 = 0
            return r0
        L22:
            com.google.firebase.messaging.t0 r1 = r2.f1458i
            r1.e(r0)
            r2.j(r0)
            goto L0
        L2b:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            goto L2f
        L2e:
            throw r0
        L2f:
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.r():boolean");
    }

    void s(long j2) {
        l(new v0(this, this.a, this.b, Math.min(Math.max(30L, j2 + j2), f1455j)), j2);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> t(String str) {
        Task<Void> taskM = m(s0.g(str));
        p();
        return taskM;
    }
}
