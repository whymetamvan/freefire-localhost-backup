package com.facebook.j0.r;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import com.facebook.internal.h0;
import com.facebook.internal.t;
import com.facebook.internal.u;
import com.facebook.internal.y;
import com.facebook.n;
import com.facebook.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import l.d0.p;
import l.y.c.i;

/* loaded from: classes.dex */
public final class c {
    private static final String f = "com.facebook.j0.r.c";

    /* renamed from: g, reason: collision with root package name */
    private static c f649g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f650h = new a(null);
    private final Handler a;
    private final Set<Activity> b;
    private final Set<ViewTreeObserverOnGlobalLayoutListenerC0075c> c;
    private HashSet<String> d;
    private final HashMap<Integer, HashSet<String>> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(l.y.c.f fVar) {
            this();
        }

        public final synchronized c a() {
            c cVarA;
            if (c.a() == null) {
                c.d(new c(null));
            }
            cVarA = c.a();
            if (cVarA == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            }
            return cVarA;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final android.os.Bundle b(com.facebook.j0.r.g.a r15, android.view.View r16, android.view.View r17) {
            /*
                r14 = this;
                java.lang.String r0 = "rootView"
                r8 = r16
                l.y.c.i.e(r8, r0)
                java.lang.String r0 = "hostView"
                r9 = r17
                l.y.c.i.e(r9, r0)
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                if (r15 != 0) goto L16
                return r0
            L16:
                java.util.List r1 = r15.c()
                if (r1 == 0) goto Lca
                java.util.Iterator r10 = r1.iterator()
            L20:
                boolean r1 = r10.hasNext()
                if (r1 == 0) goto Lca
                java.lang.Object r1 = r10.next()
                r11 = r1
                com.facebook.j0.r.g.b r11 = (com.facebook.j0.r.g.b) r11
                java.lang.String r1 = r11.d()
                r12 = 1
                r13 = 0
                if (r1 == 0) goto L50
                java.lang.String r1 = r11.d()
                int r1 = r1.length()
                if (r1 <= 0) goto L41
                r1 = 1
                goto L42
            L41:
                r1 = 0
            L42:
                if (r1 == 0) goto L50
                java.lang.String r1 = r11.a()
                java.lang.String r2 = r11.d()
            L4c:
                r0.putString(r1, r2)
                goto L20
            L50:
                java.util.List r1 = r11.b()
                int r1 = r1.size()
                if (r1 <= 0) goto L20
                java.lang.String r1 = r11.c()
                java.lang.String r2 = "relative"
                boolean r1 = l.y.c.i.a(r1, r2)
                if (r1 == 0) goto L7f
                com.facebook.j0.r.c$c$a r1 = com.facebook.j0.r.c.ViewTreeObserverOnGlobalLayoutListenerC0075c.f
                java.util.List r4 = r11.b()
                r5 = 0
                r6 = -1
                java.lang.Class r2 = r17.getClass()
                java.lang.String r7 = r2.getSimpleName()
                java.lang.String r2 = "hostView.javaClass.simpleName"
                l.y.c.i.d(r7, r2)
                r2 = r15
                r3 = r17
                goto L97
            L7f:
                com.facebook.j0.r.c$c$a r1 = com.facebook.j0.r.c.ViewTreeObserverOnGlobalLayoutListenerC0075c.f
                java.util.List r4 = r11.b()
                r5 = 0
                r6 = -1
                java.lang.Class r2 = r16.getClass()
                java.lang.String r7 = r2.getSimpleName()
                java.lang.String r2 = "rootView.javaClass.simpleName"
                l.y.c.i.d(r7, r2)
                r2 = r15
                r3 = r16
            L97:
                java.util.List r1 = r1.a(r2, r3, r4, r5, r6, r7)
                java.util.Iterator r1 = r1.iterator()
            L9f:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L20
                java.lang.Object r2 = r1.next()
                com.facebook.j0.r.c$b r2 = (com.facebook.j0.r.c.b) r2
                android.view.View r3 = r2.a()
                if (r3 != 0) goto Lb2
                goto L9f
            Lb2:
                android.view.View r2 = r2.a()
                java.lang.String r2 = com.facebook.j0.r.g.f.k(r2)
                int r3 = r2.length()
                if (r3 <= 0) goto Lc2
                r3 = 1
                goto Lc3
            Lc2:
                r3 = 0
            Lc3:
                if (r3 == 0) goto L9f
                java.lang.String r1 = r11.a()
                goto L4c
            Lca:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.r.c.a.b(com.facebook.j0.r.g.a, android.view.View, android.view.View):android.os.Bundle");
        }
    }

    public static final class b {
        private final WeakReference<View> a;
        private final String b;

        public b(View view, String str) {
            i.e(view, "view");
            i.e(str, "viewMapKey");
            this.a = new WeakReference<>(view);
            this.b = str;
        }

        public final View a() {
            WeakReference<View> weakReference = this.a;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        public final String b() {
            return this.b;
        }
    }

    /* renamed from: com.facebook.j0.r.c$c, reason: collision with other inner class name */
    public static final class ViewTreeObserverOnGlobalLayoutListenerC0075c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
        public static final a f = new a(null);
        private final WeakReference<View> a;
        private List<com.facebook.j0.r.g.a> b;
        private final Handler c;
        private final HashSet<String> d;
        private final String e;

        /* renamed from: com.facebook.j0.r.c$c$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(l.y.c.f fVar) {
                this();
            }

            private final List<View> b(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    i.d(childAt, "child");
                    if (childAt.getVisibility() == 0) {
                        arrayList.add(childAt);
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
            
                if ((!l.y.c.i.a(r9.getClass().getSimpleName(), (java.lang.String) r11.get(r11.size() - 1))) == false) goto L16;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private final boolean c(android.view.View r9, com.facebook.j0.r.g.c r10, int r11) {
                /*
                    Method dump skipped, instructions count: 331
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.r.c.ViewTreeObserverOnGlobalLayoutListenerC0075c.a.c(android.view.View, com.facebook.j0.r.g.c, int):boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<com.facebook.j0.r.c.b> a(com.facebook.j0.r.g.a r10, android.view.View r11, java.util.List<com.facebook.j0.r.g.c> r12, int r13, int r14, java.lang.String r15) {
                /*
                    r9 = this;
                    java.lang.String r0 = "path"
                    l.y.c.i.e(r12, r0)
                    java.lang.String r0 = "mapKey"
                    l.y.c.i.e(r15, r0)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    r0.append(r15)
                    r15 = 46
                    r0.append(r15)
                    r0.append(r14)
                    java.lang.String r15 = r0.toString()
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    if (r11 != 0) goto L26
                    return r0
                L26:
                    int r1 = r12.size()
                    r2 = 0
                    if (r13 < r1) goto L37
                    com.facebook.j0.r.c$b r14 = new com.facebook.j0.r.c$b
                    r14.<init>(r11, r15)
                L32:
                    r0.add(r14)
                    goto La1
                L37:
                    java.lang.Object r1 = r12.get(r13)
                    com.facebook.j0.r.g.c r1 = (com.facebook.j0.r.g.c) r1
                    java.lang.String r3 = r1.a()
                    java.lang.String r4 = ".."
                    boolean r3 = l.y.c.i.a(r3, r4)
                    if (r3 == 0) goto L77
                    android.view.ViewParent r11 = r11.getParent()
                    boolean r14 = r11 instanceof android.view.ViewGroup
                    if (r14 == 0) goto L76
                    android.view.ViewGroup r11 = (android.view.ViewGroup) r11
                    java.util.List r11 = r9.b(r11)
                    int r14 = r11.size()
                    r8 = 0
                L5c:
                    if (r8 >= r14) goto L76
                    java.lang.Object r1 = r11.get(r8)
                    r3 = r1
                    android.view.View r3 = (android.view.View) r3
                    int r5 = r13 + 1
                    r1 = r9
                    r2 = r10
                    r4 = r12
                    r6 = r8
                    r7 = r15
                    java.util.List r1 = r1.a(r2, r3, r4, r5, r6, r7)
                    r0.addAll(r1)
                    int r8 = r8 + 1
                    goto L5c
                L76:
                    return r0
                L77:
                    java.lang.String r3 = r1.a()
                    java.lang.String r4 = "."
                    boolean r3 = l.y.c.i.a(r3, r4)
                    if (r3 == 0) goto L8c
                    com.facebook.j0.r.c$b r10 = new com.facebook.j0.r.c$b
                    r10.<init>(r11, r15)
                    r0.add(r10)
                    return r0
                L8c:
                    boolean r14 = r9.c(r11, r1, r14)
                    if (r14 != 0) goto L93
                    return r0
                L93:
                    int r14 = r12.size()
                    int r14 = r14 + (-1)
                    if (r13 != r14) goto La1
                    com.facebook.j0.r.c$b r14 = new com.facebook.j0.r.c$b
                    r14.<init>(r11, r15)
                    goto L32
                La1:
                    boolean r14 = r11 instanceof android.view.ViewGroup
                    if (r14 == 0) goto Lca
                    android.view.ViewGroup r11 = (android.view.ViewGroup) r11
                    java.util.List r11 = r9.b(r11)
                    int r14 = r11.size()
                    r8 = 0
                Lb0:
                    if (r8 >= r14) goto Lca
                    java.lang.Object r1 = r11.get(r8)
                    r3 = r1
                    android.view.View r3 = (android.view.View) r3
                    int r5 = r13 + 1
                    r1 = r9
                    r2 = r10
                    r4 = r12
                    r6 = r8
                    r7 = r15
                    java.util.List r1 = r1.a(r2, r3, r4, r5, r6, r7)
                    r0.addAll(r1)
                    int r8 = r8 + 1
                    goto Lb0
                Lca:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.r.c.ViewTreeObserverOnGlobalLayoutListenerC0075c.a.a(com.facebook.j0.r.g.a, android.view.View, java.util.List, int, int, java.lang.String):java.util.List");
            }
        }

        public ViewTreeObserverOnGlobalLayoutListenerC0075c(View view, Handler handler, HashSet<String> hashSet, String str) {
            i.e(handler, "handler");
            i.e(hashSet, "listenerSet");
            i.e(str, "activityName");
            this.a = new WeakReference<>(view);
            this.c = handler;
            this.d = hashSet;
            this.e = str;
            handler.postDelayed(this, 200L);
        }

        private final void a(b bVar, View view, com.facebook.j0.r.g.a aVar) {
            if (aVar == null) {
                return;
            }
            try {
                View viewA = bVar.a();
                if (viewA != null) {
                    View viewA2 = com.facebook.j0.r.g.f.a(viewA);
                    if (viewA2 != null && com.facebook.j0.r.g.f.d.p(viewA, viewA2)) {
                        d(bVar, view, aVar);
                        return;
                    }
                    String name = viewA.getClass().getName();
                    i.d(name, "view.javaClass.name");
                    if (p.x(name, "com.facebook.react", false, 2, null)) {
                        return;
                    }
                    if (!(viewA instanceof AdapterView)) {
                        b(bVar, view, aVar);
                    } else if (viewA instanceof ListView) {
                        c(bVar, view, aVar);
                    }
                }
            } catch (Exception e) {
                h0.e0(c.b(), e);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void b(com.facebook.j0.r.c.b r4, android.view.View r5, com.facebook.j0.r.g.a r6) {
            /*
                r3 = this;
                android.view.View r0 = r4.a()
                if (r0 == 0) goto L3d
                java.lang.String r4 = r4.b()
                android.view.View$OnClickListener r1 = com.facebook.j0.r.g.f.g(r0)
                boolean r2 = r1 instanceof com.facebook.j0.r.a.ViewOnClickListenerC0073a
                if (r2 == 0) goto L26
                if (r1 == 0) goto L1e
                com.facebook.j0.r.a$a r1 = (com.facebook.j0.r.a.ViewOnClickListenerC0073a) r1
                boolean r1 = r1.a()
                if (r1 == 0) goto L26
                r1 = 1
                goto L27
            L1e:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r5 = "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener"
                r4.<init>(r5)
                throw r4
            L26:
                r1 = 0
            L27:
                java.util.HashSet<java.lang.String> r2 = r3.d
                boolean r2 = r2.contains(r4)
                if (r2 != 0) goto L3d
                if (r1 != 0) goto L3d
                com.facebook.j0.r.a$a r5 = com.facebook.j0.r.a.a(r6, r5, r0)
                r0.setOnClickListener(r5)
                java.util.HashSet<java.lang.String> r5 = r3.d
                r5.add(r4)
            L3d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.r.c.ViewTreeObserverOnGlobalLayoutListenerC0075c.b(com.facebook.j0.r.c$b, android.view.View, com.facebook.j0.r.g.a):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void c(com.facebook.j0.r.c.b r4, android.view.View r5, com.facebook.j0.r.g.a r6) {
            /*
                r3 = this;
                android.view.View r0 = r4.a()
                android.widget.AdapterView r0 = (android.widget.AdapterView) r0
                if (r0 == 0) goto L3f
                java.lang.String r4 = r4.b()
                android.widget.AdapterView$OnItemClickListener r1 = r0.getOnItemClickListener()
                boolean r2 = r1 instanceof com.facebook.j0.r.a.b
                if (r2 == 0) goto L28
                if (r1 == 0) goto L20
                com.facebook.j0.r.a$b r1 = (com.facebook.j0.r.a.b) r1
                boolean r1 = r1.a()
                if (r1 == 0) goto L28
                r1 = 1
                goto L29
            L20:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r5 = "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener"
                r4.<init>(r5)
                throw r4
            L28:
                r1 = 0
            L29:
                java.util.HashSet<java.lang.String> r2 = r3.d
                boolean r2 = r2.contains(r4)
                if (r2 != 0) goto L3f
                if (r1 != 0) goto L3f
                com.facebook.j0.r.a$b r5 = com.facebook.j0.r.a.b(r6, r5, r0)
                r0.setOnItemClickListener(r5)
                java.util.HashSet<java.lang.String> r5 = r3.d
                r5.add(r4)
            L3f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.r.c.ViewTreeObserverOnGlobalLayoutListenerC0075c.c(com.facebook.j0.r.c$b, android.view.View, com.facebook.j0.r.g.a):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void d(com.facebook.j0.r.c.b r4, android.view.View r5, com.facebook.j0.r.g.a r6) {
            /*
                r3 = this;
                android.view.View r0 = r4.a()
                if (r0 == 0) goto L3d
                java.lang.String r4 = r4.b()
                android.view.View$OnTouchListener r1 = com.facebook.j0.r.g.f.h(r0)
                boolean r2 = r1 instanceof com.facebook.j0.r.d.a
                if (r2 == 0) goto L26
                if (r1 == 0) goto L1e
                com.facebook.j0.r.d$a r1 = (com.facebook.j0.r.d.a) r1
                boolean r1 = r1.a()
                if (r1 == 0) goto L26
                r1 = 1
                goto L27
            L1e:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r5 = "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener"
                r4.<init>(r5)
                throw r4
            L26:
                r1 = 0
            L27:
                java.util.HashSet<java.lang.String> r2 = r3.d
                boolean r2 = r2.contains(r4)
                if (r2 != 0) goto L3d
                if (r1 != 0) goto L3d
                com.facebook.j0.r.d$a r5 = com.facebook.j0.r.d.a(r6, r5, r0)
                r0.setOnTouchListener(r5)
                java.util.HashSet<java.lang.String> r5 = r3.d
                r5.add(r4)
            L3d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.r.c.ViewTreeObserverOnGlobalLayoutListenerC0075c.d(com.facebook.j0.r.c$b, android.view.View, com.facebook.j0.r.g.a):void");
        }

        private final void e(com.facebook.j0.r.g.a aVar, View view) {
            if (aVar == null || view == null) {
                return;
            }
            String strA = aVar.a();
            if ((strA == null || strA.length() == 0) || !(!i.a(aVar.a(), this.e))) {
                List<com.facebook.j0.r.g.c> listD = aVar.d();
                if (listD.size() > 25) {
                    return;
                }
                Iterator<b> it = f.a(aVar, view, listD, 0, -1, this.e).iterator();
                while (it.hasNext()) {
                    a(it.next(), view, aVar);
                }
            }
        }

        private final void f() {
            List<com.facebook.j0.r.g.a> list = this.b;
            if (list == null || this.a.get() == null) {
                return;
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                e(list.get(i2), this.a.get());
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            f();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            f();
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (com.facebook.internal.m0.i.a.d(this)) {
                return;
            }
            try {
                t tVarJ = u.j(r.g());
                if (tVarJ != null && tVarJ.b()) {
                    List<com.facebook.j0.r.g.a> listB = com.facebook.j0.r.g.a.e.b(tVarJ.e());
                    this.b = listB;
                    if (listB == null || (view = this.a.get()) == null) {
                        return;
                    }
                    i.d(view, "rootView.get() ?: return");
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    i.d(viewTreeObserver, "observer");
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(this);
                        viewTreeObserver.addOnScrollChangedListener(this);
                    }
                    f();
                }
            } catch (Throwable th) {
                com.facebook.internal.m0.i.a.b(th, this);
            }
        }
    }

    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (com.facebook.internal.m0.i.a.d(this)) {
                return;
            }
            try {
                c.c(c.this);
            } catch (Throwable th) {
                com.facebook.internal.m0.i.a.b(th, this);
            }
        }
    }

    private c() {
        this.a = new Handler(Looper.getMainLooper());
        Set<Activity> setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        i.d(setNewSetFromMap, "Collections.newSetFromMap(WeakHashMap())");
        this.b = setNewSetFromMap;
        this.c = new LinkedHashSet();
        this.d = new HashSet<>();
        this.e = new HashMap<>();
    }

    public /* synthetic */ c(l.y.c.f fVar) {
        this();
    }

    public static final /* synthetic */ c a() {
        if (com.facebook.internal.m0.i.a.d(c.class)) {
            return null;
        }
        try {
            return f649g;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, c.class);
            return null;
        }
    }

    public static final /* synthetic */ String b() {
        if (com.facebook.internal.m0.i.a.d(c.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, c.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(c cVar) {
        if (com.facebook.internal.m0.i.a.d(c.class)) {
            return;
        }
        try {
            cVar.g();
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, c.class);
        }
    }

    public static final /* synthetic */ void d(c cVar) {
        if (com.facebook.internal.m0.i.a.d(c.class)) {
            return;
        }
        try {
            f649g = cVar;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, c.class);
        }
    }

    private final void g() {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return;
        }
        try {
            for (Activity activity : this.b) {
                if (activity != null) {
                    View viewE = com.facebook.j0.v.b.e(activity);
                    String simpleName = activity.getClass().getSimpleName();
                    i.d(simpleName, "activity.javaClass.simpleName");
                    this.c.add(new ViewTreeObserverOnGlobalLayoutListenerC0075c(viewE, this.a, this.d, simpleName));
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
        }
    }

    private final void i() {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return;
        }
        try {
            Thread threadCurrentThread = Thread.currentThread();
            Looper mainLooper = Looper.getMainLooper();
            i.d(mainLooper, "Looper.getMainLooper()");
            if (threadCurrentThread == mainLooper.getThread()) {
                g();
            } else {
                this.a.post(new d());
            }
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
        }
    }

    public final void e(Activity activity) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return;
        }
        try {
            i.e(activity, "activity");
            if (y.b()) {
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            Looper mainLooper = Looper.getMainLooper();
            i.d(mainLooper, "Looper.getMainLooper()");
            if (threadCurrentThread != mainLooper.getThread()) {
                throw new n("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.b.add(activity);
            this.d.clear();
            HashSet<String> hashSet = this.e.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                i.d(hashSet, "it");
                this.d = hashSet;
            }
            i();
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
        }
    }

    public final void f(Activity activity) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return;
        }
        try {
            i.e(activity, "activity");
            this.e.remove(Integer.valueOf(activity.hashCode()));
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
        }
    }

    public final void h(Activity activity) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return;
        }
        try {
            i.e(activity, "activity");
            if (y.b()) {
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            Looper mainLooper = Looper.getMainLooper();
            i.d(mainLooper, "Looper.getMainLooper()");
            if (threadCurrentThread != mainLooper.getThread()) {
                throw new n("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.b.remove(activity);
            this.c.clear();
            HashMap<Integer, HashSet<String>> map = this.e;
            Integer numValueOf = Integer.valueOf(activity.hashCode());
            Object objClone = this.d.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.HashSet<kotlin.String> /* = java.util.HashSet<kotlin.String> */");
            }
            map.put(numValueOf, (HashSet) objClone);
            this.d.clear();
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
        }
    }
}
