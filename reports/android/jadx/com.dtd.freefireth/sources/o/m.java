package o;

import java.lang.reflect.Method;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import l.m;

/* loaded from: classes.dex */
public final class m {

    static final class a extends l.y.c.j implements l.y.b.l<Throwable, l.s> {
        final /* synthetic */ o.d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o.d dVar) {
            super(1);
            this.a = dVar;
        }

        @Override // l.y.b.l
        public /* bridge */ /* synthetic */ l.s c(Throwable th) {
            d(th);
            return l.s.a;
        }

        public final void d(Throwable th) {
            this.a.cancel();
        }
    }

    static final class b extends l.y.c.j implements l.y.b.l<Throwable, l.s> {
        final /* synthetic */ o.d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o.d dVar) {
            super(1);
            this.a = dVar;
        }

        @Override // l.y.b.l
        public /* bridge */ /* synthetic */ l.s c(Throwable th) {
            d(th);
            return l.s.a;
        }

        public final void d(Throwable th) {
            this.a.cancel();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class c<T> implements o.f<T> {
        final /* synthetic */ CancellableContinuation a;

        c(CancellableContinuation cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // o.f
        public void a(o.d<T> dVar, t<T> tVar) {
            l.v.a aVar;
            Object objA;
            l.y.c.i.f(dVar, "call");
            l.y.c.i.f(tVar, "response");
            if (tVar.f()) {
                objA = tVar.a();
                if (objA == null) {
                    Object objI = dVar.c().i(l.class);
                    if (objI == null) {
                        l.y.c.i.m();
                        throw null;
                    }
                    l.y.c.i.b(objI, "call.request().tag(Invocation::class.java)!!");
                    Method methodA = ((l) objI).a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Response from ");
                    l.y.c.i.b(methodA, "method");
                    Class<?> declaringClass = methodA.getDeclaringClass();
                    l.y.c.i.b(declaringClass, "method.declaringClass");
                    sb.append(declaringClass.getName());
                    sb.append('.');
                    sb.append(methodA.getName());
                    sb.append(" was null but response body type was declared as non-null");
                    l.d dVar2 = new l.d(sb.toString());
                    aVar = (l.v.a) this.a;
                    m.a aVar2 = l.m.a;
                    objA = l.n.a(dVar2);
                } else {
                    aVar = (l.v.a) this.a;
                    m.a aVar3 = l.m.a;
                }
            } else {
                aVar = this.a;
                j jVar = new j(tVar);
                m.a aVar4 = l.m.a;
                objA = l.n.a(jVar);
            }
            l.m.a(objA);
            aVar.b(objA);
        }

        @Override // o.f
        public void b(o.d<T> dVar, Throwable th) {
            l.y.c.i.f(dVar, "call");
            l.y.c.i.f(th, "t");
            l.v.a aVar = this.a;
            m.a aVar2 = l.m.a;
            Object objA = l.n.a(th);
            l.m.a(objA);
            aVar.b(objA);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class d<T> implements o.f<T> {
        final /* synthetic */ CancellableContinuation a;

        d(CancellableContinuation cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // o.f
        public void a(o.d<T> dVar, t<T> tVar) {
            l.v.a aVar;
            Object objA;
            l.y.c.i.f(dVar, "call");
            l.y.c.i.f(tVar, "response");
            if (tVar.f()) {
                aVar = (l.v.a) this.a;
                objA = tVar.a();
                m.a aVar2 = l.m.a;
            } else {
                aVar = this.a;
                j jVar = new j(tVar);
                m.a aVar3 = l.m.a;
                objA = l.n.a(jVar);
            }
            l.m.a(objA);
            aVar.b(objA);
        }

        @Override // o.f
        public void b(o.d<T> dVar, Throwable th) {
            l.y.c.i.f(dVar, "call");
            l.y.c.i.f(th, "t");
            l.v.a aVar = this.a;
            m.a aVar2 = l.m.a;
            Object objA = l.n.a(th);
            l.m.a(objA);
            aVar.b(objA);
        }
    }

    static final class e extends l.y.c.j implements l.y.b.l<Throwable, l.s> {
        final /* synthetic */ o.d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(o.d dVar) {
            super(1);
            this.a = dVar;
        }

        @Override // l.y.b.l
        public /* bridge */ /* synthetic */ l.s c(Throwable th) {
            d(th);
            return l.s.a;
        }

        public final void d(Throwable th) {
            this.a.cancel();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class f<T> implements o.f<T> {
        final /* synthetic */ CancellableContinuation a;

        f(CancellableContinuation cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // o.f
        public void a(o.d<T> dVar, t<T> tVar) {
            l.y.c.i.f(dVar, "call");
            l.y.c.i.f(tVar, "response");
            l.v.a aVar = this.a;
            m.a aVar2 = l.m.a;
            l.m.a(tVar);
            aVar.b(tVar);
        }

        @Override // o.f
        public void b(o.d<T> dVar, Throwable th) {
            l.y.c.i.f(dVar, "call");
            l.y.c.i.f(th, "t");
            l.v.a aVar = this.a;
            m.a aVar2 = l.m.a;
            Object objA = l.n.a(th);
            l.m.a(objA);
            aVar.b(objA);
        }
    }

    static final class g implements Runnable {
        final /* synthetic */ l.v.a a;
        final /* synthetic */ Exception b;

        g(l.v.a aVar, Exception exc) {
            this.a = aVar;
            this.b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l.v.a aVarA = l.v.d.c.a(this.a);
            Exception exc = this.b;
            m.a aVar = l.m.a;
            Object objA = l.n.a(exc);
            l.m.a(objA);
            aVarA.b(objA);
        }
    }

    @l.v.e.a.d(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    static final class h extends l.v.e.a.c {
        /* synthetic */ Object d;
        int e;
        Object f;

        h(l.v.a aVar) {
            super(aVar);
        }

        @Override // l.v.e.a.a
        public final Object d(Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return m.d(null, this);
        }
    }

    public static final <T> Object a(o.d<T> dVar, l.v.a<? super T> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(l.v.d.c.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new a(dVar));
        dVar.Q(new c(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == l.v.d.d.b()) {
            l.v.e.a.f.b(aVar);
        }
        return result;
    }

    public static final <T> Object b(o.d<T> dVar, l.v.a<? super T> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(l.v.d.c.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new b(dVar));
        dVar.Q(new d(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == l.v.d.d.b()) {
            l.v.e.a.f.b(aVar);
        }
        return result;
    }

    public static final <T> Object c(o.d<T> dVar, l.v.a<? super t<T>> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(l.v.d.c.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new e(dVar));
        dVar.Q(new f(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == l.v.d.d.b()) {
            l.v.e.a.f.b(aVar);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(java.lang.Exception r4, l.v.a<?> r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof o.m.h
            if (r0 == 0) goto L13
            r0 = r5
            o.m$h r0 = (o.m.h) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            o.m$h r0 = new o.m$h
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.d
            java.lang.Object r1 = l.v.d.b.b()
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f
            java.lang.Exception r4 = (java.lang.Exception) r4
            l.n.b(r5)
            goto L5c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            l.n.b(r5)
            r0.f = r4
            r0.e = r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getDefault()
            l.v.c r2 = r0.a()
            o.m$g r3 = new o.m$g
            r3.<init>(r0, r4)
            r5.dispatch(r2, r3)
            java.lang.Object r4 = l.v.d.b.b()
            java.lang.Object r5 = l.v.d.b.b()
            if (r4 != r5) goto L59
            l.v.e.a.f.b(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            l.s r4 = l.s.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o.m.d(java.lang.Exception, l.v.a):java.lang.Object");
    }
}
