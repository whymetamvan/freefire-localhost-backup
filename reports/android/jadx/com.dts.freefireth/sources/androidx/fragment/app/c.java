package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.c0;
import androidx.fragment.app.f;
import h.h.h.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class c extends c0 {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c0.e.c.values().length];
            a = iArr;
            try {
                iArr[c0.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c0.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c0.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c0.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ c0.e b;

        b(List list, c0.e eVar) {
            this.a = list;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.contains(this.b)) {
                this.a.remove(this.b);
                c.this.s(this.b);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    class C0021c extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;
        final /* synthetic */ boolean c;
        final /* synthetic */ c0.e d;
        final /* synthetic */ k e;

        C0021c(c cVar, ViewGroup viewGroup, View view, boolean z, c0.e eVar, k kVar) {
            this.a = viewGroup;
            this.b = view;
            this.c = z;
            this.d = eVar;
            this.e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.endViewTransition(this.b);
            if (this.c) {
                this.d.e().a(this.b);
            }
            this.e.a();
        }
    }

    class d implements b.a {
        final /* synthetic */ Animator a;

        d(c cVar, Animator animator) {
            this.a = animator;
        }

        @Override // h.h.h.b.a
        public void a() {
            this.a.end();
        }
    }

    class e implements Animation.AnimationListener {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;
        final /* synthetic */ k c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.a.endViewTransition(eVar.b);
                e.this.c.a();
            }
        }

        e(c cVar, ViewGroup viewGroup, View view, k kVar) {
            this.a = viewGroup;
            this.b = view;
            this.c = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f implements b.a {
        final /* synthetic */ View a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ k c;

        f(c cVar, View view, ViewGroup viewGroup, k kVar) {
            this.a = view;
            this.b = viewGroup;
            this.c = kVar;
        }

        @Override // h.h.h.b.a
        public void a() {
            this.a.clearAnimation();
            this.b.endViewTransition(this.a);
            this.c.a();
        }
    }

    class g implements Runnable {
        final /* synthetic */ c0.e a;
        final /* synthetic */ c0.e b;
        final /* synthetic */ boolean c;
        final /* synthetic */ h.f.a d;

        g(c cVar, c0.e eVar, c0.e eVar2, boolean z, h.f.a aVar) {
            this.a = eVar;
            this.b = eVar2;
            this.c = z;
            this.d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(this.a.f(), this.b.f(), this.c, this.d, false);
        }
    }

    class h implements Runnable {
        final /* synthetic */ z a;
        final /* synthetic */ View b;
        final /* synthetic */ Rect c;

        h(c cVar, z zVar, View view, Rect rect) {
            this.a = zVar;
            this.b = view;
            this.c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.k(this.b, this.c);
        }
    }

    class i implements Runnable {
        final /* synthetic */ ArrayList a;

        i(c cVar, ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.B(this.a, 4);
        }
    }

    class j implements Runnable {
        final /* synthetic */ m a;

        j(c cVar, m mVar) {
            this.a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    private static class k extends l {
        private boolean c;
        private boolean d;
        private f.d e;

        k(c0.e eVar, h.h.h.b bVar, boolean z) {
            super(eVar, bVar);
            this.d = false;
            this.c = z;
        }

        f.d e(Context context) {
            if (this.d) {
                return this.e;
            }
            f.d dVarC = androidx.fragment.app.f.c(context, b().f(), b().e() == c0.e.c.VISIBLE, this.c);
            this.e = dVarC;
            this.d = true;
            return dVarC;
        }
    }

    private static class l {
        private final c0.e a;
        private final h.h.h.b b;

        l(c0.e eVar, h.h.h.b bVar) {
            this.a = eVar;
            this.b = bVar;
        }

        void a() {
            this.a.d(this.b);
        }

        c0.e b() {
            return this.a;
        }

        h.h.h.b c() {
            return this.b;
        }

        boolean d() {
            c0.e.c cVar;
            c0.e.c cVarD = c0.e.c.d(this.a.f().Q);
            c0.e.c cVarE = this.a.e();
            return cVarD == cVarE || !(cVarD == (cVar = c0.e.c.VISIBLE) || cVarE == cVar);
        }
    }

    private static class m extends l {
        private final Object c;
        private final boolean d;
        private final Object e;

        m(c0.e eVar, h.h.h.b bVar, boolean z, boolean z2) {
            boolean zO;
            Object objQ;
            super(eVar, bVar);
            if (eVar.e() == c0.e.c.VISIBLE) {
                Fragment fragmentF = eVar.f();
                this.c = z ? fragmentF.L() : fragmentF.u();
                Fragment fragmentF2 = eVar.f();
                zO = z ? fragmentF2.o() : fragmentF2.n();
            } else {
                Fragment fragmentF3 = eVar.f();
                this.c = z ? fragmentF3.O() : fragmentF3.x();
                zO = true;
            }
            this.d = zO;
            if (z2) {
                Fragment fragmentF4 = eVar.f();
                objQ = z ? fragmentF4.Q() : fragmentF4.P();
            } else {
                objQ = null;
            }
            this.e = objQ;
        }

        private z f(Object obj) {
            if (obj == null) {
                return null;
            }
            z zVar = x.b;
            if (zVar != null && zVar.e(obj)) {
                return zVar;
            }
            z zVar2 = x.c;
            if (zVar2 != null && zVar2.e(obj)) {
                return zVar2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        z e() {
            z zVarF = f(this.c);
            z zVarF2 = f(this.e);
            if (zVarF == null || zVarF2 == null || zVarF == zVarF2) {
                return zVarF != null ? zVarF : zVarF2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.c + " which uses a different Transition  type than its shared element transition " + this.e);
        }

        public Object g() {
            return this.e;
        }

        Object h() {
            return this.c;
        }

        public boolean i() {
            return this.e != null;
        }

        boolean j() {
            return this.d;
        }
    }

    c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List<k> list, List<c0.e> list2, boolean z, Map<c0.e, Boolean> map) {
        StringBuilder sb;
        String str;
        f.d dVarE;
        ViewGroup viewGroupM = m();
        Context context = viewGroupM.getContext();
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (k kVar : list) {
            if (kVar.d() || (dVarE = kVar.e(context)) == null) {
                kVar.a();
            } else {
                Animator animator = dVarE.b;
                if (animator == null) {
                    arrayList.add(kVar);
                } else {
                    c0.e eVarB = kVar.b();
                    Fragment fragmentF = eVarB.f();
                    if (Boolean.TRUE.equals(map.get(eVarB))) {
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + fragmentF + " as this Fragment was involved in a Transition.");
                        }
                        kVar.a();
                    } else {
                        boolean z3 = eVarB.e() == c0.e.c.GONE;
                        if (z3) {
                            list2.remove(eVarB);
                        }
                        View view = fragmentF.Q;
                        viewGroupM.startViewTransition(view);
                        animator.addListener(new C0021c(this, viewGroupM, view, z3, eVarB, kVar));
                        animator.setTarget(view);
                        animator.start();
                        kVar.c().c(new d(this, animator));
                        z2 = true;
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            c0.e eVarB2 = kVar2.b();
            Fragment fragmentF2 = eVarB2.f();
            if (z) {
                if (n.F0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(fragmentF2);
                    str = " as Animations cannot run alongside Transitions.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar2.a();
            } else if (z2) {
                if (n.F0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(fragmentF2);
                    str = " as Animations cannot run alongside Animators.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar2.a();
            } else {
                View view2 = fragmentF2.Q;
                f.d dVarE2 = kVar2.e(context);
                h.h.k.e.f(dVarE2);
                Animation animation = dVarE2.a;
                h.h.k.e.f(animation);
                Animation animation2 = animation;
                if (eVarB2.e() != c0.e.c.REMOVED) {
                    view2.startAnimation(animation2);
                    kVar2.a();
                } else {
                    viewGroupM.startViewTransition(view2);
                    f.e eVar = new f.e(animation2, viewGroupM, view2);
                    eVar.setAnimationListener(new e(this, viewGroupM, view2, kVar2));
                    view2.startAnimation(eVar);
                }
                kVar2.c().c(new f(this, view2, viewGroupM, kVar2));
            }
        }
    }

    private Map<c0.e, Boolean> x(List<m> list, List<c0.e> list2, boolean z, c0.e eVar, c0.e eVar2) {
        View view;
        Iterator<m> it;
        Boolean bool;
        View view2;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        View view3;
        h.f.a aVar;
        ArrayList<View> arrayList2;
        Rect rect;
        Boolean bool2;
        HashMap map;
        View view4;
        z zVar;
        ArrayList<View> arrayList3;
        c cVar;
        c0.e eVar3;
        Boolean bool3;
        androidx.core.app.o oVarV;
        androidx.core.app.o oVarY;
        Boolean bool4;
        int i2;
        View view5;
        View view6;
        String strQ;
        Boolean bool5;
        c cVar2 = this;
        boolean z2 = z;
        c0.e eVar4 = eVar;
        c0.e eVar5 = eVar2;
        Boolean bool6 = Boolean.TRUE;
        Boolean bool7 = Boolean.FALSE;
        HashMap map2 = new HashMap();
        z zVar2 = null;
        for (m mVar : list) {
            if (!mVar.d()) {
                z zVarE = mVar.e();
                if (zVar2 == null) {
                    zVar2 = zVarE;
                } else if (zVarE != null && zVar2 != zVarE) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (zVar2 == null) {
            for (m mVar2 : list) {
                map2.put(mVar2.b(), bool7);
                mVar2.a();
            }
            return map2;
        }
        View view7 = new View(m().getContext());
        Rect rect2 = new Rect();
        ArrayList<View> arrayList4 = new ArrayList<>();
        ArrayList<View> arrayList5 = new ArrayList<>();
        h.f.a aVar2 = new h.f.a();
        Iterator<m> it2 = list.iterator();
        Object obj3 = null;
        View view8 = null;
        boolean z3 = false;
        while (true) {
            view = view8;
            if (!it2.hasNext()) {
                break;
            }
            m next = it2.next();
            if (!next.i() || eVar4 == null || eVar5 == null) {
                aVar = aVar2;
                arrayList2 = arrayList4;
                rect = rect2;
                bool2 = bool7;
                map = map2;
                view4 = view7;
                zVar = zVar2;
                arrayList3 = arrayList5;
                cVar = cVar2;
                eVar3 = eVar4;
                bool3 = bool6;
                view8 = view;
            } else {
                Object objB = zVar2.B(zVar2.g(next.g()));
                ArrayList<String> arrayListR = eVar2.f().R();
                ArrayList<String> arrayListR2 = eVar.f().R();
                ArrayList<String> arrayListS = eVar.f().S();
                Rect rect3 = rect2;
                bool2 = bool7;
                int i3 = 0;
                while (i3 < arrayListS.size()) {
                    int iIndexOf = arrayListR.indexOf(arrayListS.get(i3));
                    ArrayList<String> arrayList6 = arrayListS;
                    if (iIndexOf != -1) {
                        arrayListR.set(iIndexOf, arrayListR2.get(i3));
                    }
                    i3++;
                    arrayListS = arrayList6;
                }
                ArrayList<String> arrayListS2 = eVar2.f().S();
                Fragment fragmentF = eVar.f();
                if (z2) {
                    oVarV = fragmentF.v();
                    oVarY = eVar2.f().y();
                } else {
                    oVarV = fragmentF.y();
                    oVarY = eVar2.f().v();
                }
                int i4 = 0;
                for (int size = arrayListR.size(); i4 < size; size = size) {
                    aVar2.put(arrayListR.get(i4), arrayListS2.get(i4));
                    i4++;
                }
                h.f.a<String, View> aVar3 = new h.f.a<>();
                cVar2.u(aVar3, eVar.f().Q);
                aVar3.n(arrayListR);
                if (oVarV != null) {
                    oVarV.a(arrayListR, aVar3);
                    int size2 = arrayListR.size() - 1;
                    while (size2 >= 0) {
                        String str = arrayListR.get(size2);
                        View view9 = aVar3.get(str);
                        if (view9 == null) {
                            aVar2.remove(str);
                            bool5 = bool6;
                        } else {
                            bool5 = bool6;
                            if (!str.equals(h.h.l.y.v(view9))) {
                                aVar2.put(h.h.l.y.v(view9), (String) aVar2.remove(str));
                            }
                        }
                        size2--;
                        bool6 = bool5;
                    }
                    bool4 = bool6;
                } else {
                    bool4 = bool6;
                    aVar2.n(aVar3.keySet());
                }
                h.f.a<String, View> aVar4 = new h.f.a<>();
                cVar2.u(aVar4, eVar2.f().Q);
                aVar4.n(arrayListS2);
                aVar4.n(aVar2.values());
                if (oVarY != null) {
                    oVarY.a(arrayListS2, aVar4);
                    for (int size3 = arrayListS2.size() - 1; size3 >= 0; size3--) {
                        String str2 = arrayListS2.get(size3);
                        View view10 = aVar4.get(str2);
                        if (view10 == null) {
                            String strQ2 = x.q(aVar2, str2);
                            if (strQ2 != null) {
                                aVar2.remove(strQ2);
                            }
                        } else if (!str2.equals(h.h.l.y.v(view10)) && (strQ = x.q(aVar2, str2)) != null) {
                            aVar2.put(strQ, h.h.l.y.v(view10));
                        }
                    }
                } else {
                    x.y(aVar2, aVar4);
                }
                cVar2.v(aVar3, aVar2.keySet());
                cVar2.v(aVar4, aVar2.values());
                if (aVar2.isEmpty()) {
                    arrayList4.clear();
                    arrayList5.clear();
                    eVar5 = eVar2;
                    aVar = aVar2;
                    arrayList2 = arrayList4;
                    map = map2;
                    view4 = view7;
                    zVar = zVar2;
                    rect = rect3;
                    view8 = view;
                    bool3 = bool4;
                    obj3 = null;
                    arrayList3 = arrayList5;
                    cVar = cVar2;
                    eVar3 = eVar;
                } else {
                    x.f(eVar2.f(), eVar.f(), z2, aVar3, true);
                    aVar = aVar2;
                    HashMap map3 = map2;
                    arrayList3 = arrayList5;
                    View view11 = view7;
                    ArrayList<View> arrayList7 = arrayList4;
                    h.h.l.w.a(m(), new g(this, eVar2, eVar, z, aVar4));
                    arrayList7.addAll(aVar3.values());
                    if (arrayListR.isEmpty()) {
                        i2 = 0;
                        view8 = view;
                    } else {
                        i2 = 0;
                        View view12 = aVar3.get(arrayListR.get(0));
                        zVar2.v(objB, view12);
                        view8 = view12;
                    }
                    arrayList3.addAll(aVar4.values());
                    if (arrayListS2.isEmpty() || (view6 = aVar4.get(arrayListS2.get(i2))) == null) {
                        cVar = this;
                        rect = rect3;
                        view5 = view11;
                    } else {
                        cVar = this;
                        rect = rect3;
                        h.h.l.w.a(m(), new h(cVar, zVar2, view6, rect));
                        view5 = view11;
                        z3 = true;
                    }
                    zVar2.z(objB, view5, arrayList7);
                    view4 = view5;
                    arrayList2 = arrayList7;
                    zVar = zVar2;
                    zVar2.t(objB, null, null, null, null, objB, arrayList3);
                    eVar3 = eVar;
                    bool3 = bool4;
                    map = map3;
                    map.put(eVar3, bool3);
                    eVar5 = eVar2;
                    map.put(eVar5, bool3);
                    obj3 = objB;
                }
            }
            view7 = view4;
            zVar2 = zVar;
            bool6 = bool3;
            bool7 = bool2;
            rect2 = rect;
            eVar4 = eVar3;
            arrayList4 = arrayList2;
            cVar2 = cVar;
            arrayList5 = arrayList3;
            aVar2 = aVar;
            map2 = map;
            z2 = z;
        }
        h.f.a aVar5 = aVar2;
        ArrayList<View> arrayList8 = arrayList4;
        Rect rect4 = rect2;
        Boolean bool8 = bool7;
        HashMap map4 = map2;
        View view13 = view7;
        z zVar3 = zVar2;
        ArrayList<View> arrayList9 = arrayList5;
        c cVar3 = cVar2;
        c0.e eVar6 = eVar4;
        Boolean bool9 = bool6;
        ArrayList arrayList10 = new ArrayList();
        Iterator<m> it3 = list.iterator();
        Object objN = null;
        Object objN2 = null;
        while (it3.hasNext()) {
            m next2 = it3.next();
            if (next2.d()) {
                it = it3;
                map4.put(next2.b(), bool8);
                next2.a();
            } else {
                it = it3;
                Boolean bool10 = bool8;
                Object objG = zVar3.g(next2.h());
                Object obj4 = objN;
                c0.e eVarB = next2.b();
                boolean z4 = obj3 != null && (eVarB == eVar6 || eVarB == eVar5);
                if (objG == null) {
                    if (!z4) {
                        map4.put(eVarB, bool10);
                        next2.a();
                    }
                    view2 = view13;
                    arrayList = arrayList8;
                    bool = bool10;
                    view3 = view;
                    objN = obj4;
                } else {
                    bool = bool10;
                    ArrayList<View> arrayList11 = new ArrayList<>();
                    Object obj5 = objN2;
                    cVar3.t(arrayList11, eVarB.f().Q);
                    if (z4) {
                        if (eVarB == eVar6) {
                            arrayList11.removeAll(arrayList8);
                        } else {
                            arrayList11.removeAll(arrayList9);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        zVar3.a(objG, view13);
                        view2 = view13;
                        arrayList = arrayList8;
                        obj2 = objG;
                        obj = obj5;
                    } else {
                        zVar3.b(objG, arrayList11);
                        view2 = view13;
                        obj = obj5;
                        zVar3.t(objG, objG, arrayList11, null, null, null, null);
                        if (eVarB.e() == c0.e.c.GONE) {
                            list2.remove(eVarB);
                            ArrayList<View> arrayList12 = new ArrayList<>(arrayList11);
                            arrayList12.remove(eVarB.f().Q);
                            arrayList = arrayList8;
                            obj2 = objG;
                            zVar3.r(obj2, eVarB.f().Q, arrayList12);
                            h.h.l.w.a(m(), new i(cVar3, arrayList11));
                        } else {
                            arrayList = arrayList8;
                            obj2 = objG;
                        }
                    }
                    if (eVarB.e() == c0.e.c.VISIBLE) {
                        arrayList10.addAll(arrayList11);
                        if (z3) {
                            zVar3.u(obj2, rect4);
                        }
                        view3 = view;
                    } else {
                        view3 = view;
                        zVar3.v(obj2, view3);
                    }
                    map4.put(eVarB, bool9);
                    if (next2.j()) {
                        objN2 = obj;
                        objN = zVar3.n(obj4, obj2, null);
                    } else {
                        objN = obj4;
                        objN2 = zVar3.n(obj, obj2, null);
                    }
                }
                view = view3;
                arrayList8 = arrayList;
                bool8 = bool;
                view13 = view2;
            }
            it3 = it;
        }
        ArrayList<View> arrayList13 = arrayList8;
        Object objM = zVar3.m(objN, objN2, obj3);
        for (m mVar3 : list) {
            if (!mVar3.d()) {
                Object objH = mVar3.h();
                c0.e eVarB2 = mVar3.b();
                boolean z5 = obj3 != null && (eVarB2 == eVar6 || eVarB2 == eVar5);
                if (objH != null || z5) {
                    if (h.h.l.y.A(m())) {
                        zVar3.w(mVar3.b().f(), objM, mVar3.c(), new j(cVar3, mVar3));
                    } else {
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + eVarB2);
                        }
                        mVar3.a();
                    }
                }
            }
        }
        if (!h.h.l.y.A(m())) {
            return map4;
        }
        x.B(arrayList10, 4);
        ArrayList<String> arrayListO = zVar3.o(arrayList9);
        zVar3.c(m(), objM);
        zVar3.y(m(), arrayList13, arrayList9, arrayListO, aVar5);
        x.B(arrayList10, 0);
        zVar3.A(obj3, arrayList13, arrayList9);
        return map4;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    @Override // androidx.fragment.app.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void f(java.util.List<androidx.fragment.app.c0.e> r11, boolean r12) {
        /*
            r10 = this;
            java.util.Iterator r0 = r11.iterator()
            r1 = 0
            r6 = r1
            r7 = r6
        L7:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L44
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.c0$e r1 = (androidx.fragment.app.c0.e) r1
            androidx.fragment.app.Fragment r3 = r1.f()
            android.view.View r3 = r3.Q
            androidx.fragment.app.c0$e$c r3 = androidx.fragment.app.c0.e.c.d(r3)
            int[] r4 = androidx.fragment.app.c.a.a
            androidx.fragment.app.c0$e$c r5 = r1.e()
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r2) goto L3c
            r2 = 2
            if (r4 == r2) goto L3c
            r2 = 3
            if (r4 == r2) goto L3c
            r2 = 4
            if (r4 == r2) goto L36
            goto L7
        L36:
            androidx.fragment.app.c0$e$c r2 = androidx.fragment.app.c0.e.c.VISIBLE
            if (r3 == r2) goto L7
            r7 = r1
            goto L7
        L3c:
            androidx.fragment.app.c0$e$c r2 = androidx.fragment.app.c0.e.c.VISIBLE
            if (r3 != r2) goto L7
            if (r6 != 0) goto L7
            r6 = r1
            goto L7
        L44:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r11)
            java.util.Iterator r11 = r11.iterator()
        L57:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L95
            java.lang.Object r4 = r11.next()
            androidx.fragment.app.c0$e r4 = (androidx.fragment.app.c0.e) r4
            h.h.h.b r5 = new h.h.h.b
            r5.<init>()
            r4.j(r5)
            androidx.fragment.app.c$k r8 = new androidx.fragment.app.c$k
            r8.<init>(r4, r5, r12)
            r0.add(r8)
            h.h.h.b r5 = new h.h.h.b
            r5.<init>()
            r4.j(r5)
            androidx.fragment.app.c$m r8 = new androidx.fragment.app.c$m
            r9 = 0
            if (r12 == 0) goto L83
            if (r4 != r6) goto L86
            goto L85
        L83:
            if (r4 != r7) goto L86
        L85:
            r9 = 1
        L86:
            r8.<init>(r4, r5, r12, r9)
            r3.add(r8)
            androidx.fragment.app.c$b r5 = new androidx.fragment.app.c$b
            r5.<init>(r1, r4)
            r4.a(r5)
            goto L57
        L95:
            r2 = r10
            r4 = r1
            r5 = r12
            java.util.Map r11 = r2.x(r3, r4, r5, r6, r7)
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r12 = r11.containsValue(r12)
            r10.w(r0, r1, r12, r11)
            java.util.Iterator r11 = r1.iterator()
        La9:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lb9
            java.lang.Object r12 = r11.next()
            androidx.fragment.app.c0$e r12 = (androidx.fragment.app.c0.e) r12
            r10.s(r12)
            goto La9
        Lb9:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.c.f(java.util.List, boolean):void");
    }

    void s(c0.e eVar) {
        eVar.e().a(eVar.f().Q);
    }

    void t(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (h.h.l.a0.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    void u(Map<String, View> map, View view) {
        String strV = h.h.l.y.v(view);
        if (strV != null) {
            map.put(strV, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(h.f.a<String, View> aVar, Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(h.h.l.y.v(it.next().getValue()))) {
                it.remove();
            }
        }
    }
}
