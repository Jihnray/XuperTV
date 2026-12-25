package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.m0;
import androidx.core.view.q0;
import androidx.core.view.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class c extends i0 {

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f1471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0.e f1472b;

        b(List list, i0.e eVar) {
            this.f1471a = list;
            this.f1472b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1471a.contains(this.f1472b)) {
                this.f1471a.remove(this.f1472b);
                c.this.s(this.f1472b);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    class C0024c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i0.e f1477d;
        final /* synthetic */ k e;

        C0024c(ViewGroup viewGroup, View view, boolean z2, i0.e eVar, k kVar) {
            this.f1474a = viewGroup;
            this.f1475b = view;
            this.f1476c = z2;
            this.f1477d = eVar;
            this.e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1474a.endViewTransition(this.f1475b);
            if (this.f1476c) {
                this.f1477d.e().a(this.f1475b);
            }
            this.e.a();
        }
    }

    class d implements t.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Animator f1479a;

        d(Animator animator) {
            this.f1479a = animator;
        }

        @Override // t.b.a
        public void a() {
            this.f1479a.end();
        }
    }

    class e implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f1483c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f1481a.endViewTransition(eVar.f1482b);
                e.this.f1483c.a();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        e(ViewGroup viewGroup, View view, k kVar) {
            this.f1481a = viewGroup;
            this.f1482b = view;
            this.f1483c = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f1481a.post(new a());
        }
    }

    class f implements t.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f1488c;

        f(View view, ViewGroup viewGroup, k kVar) {
            this.f1486a = view;
            this.f1487b = viewGroup;
            this.f1488c = kVar;
        }

        @Override // t.b.a
        public void a() {
            this.f1486a.clearAnimation();
            this.f1487b.endViewTransition(this.f1486a);
            this.f1488c.a();
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i0.e f1490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0.e f1491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l.a f1493d;

        g(i0.e eVar, i0.e eVar2, boolean z2, l.a aVar) {
            this.f1490a = eVar;
            this.f1491b = eVar2;
            this.f1492c = z2;
            this.f1493d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.f(this.f1490a.f(), this.f1491b.f(), this.f1492c, this.f1493d, false);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f1494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f1496c;

        h(f0 f0Var, View view, Rect rect) {
            this.f1494a = f0Var;
            this.f1495b = view;
            this.f1496c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1494a.k(this.f1495b, this.f1496c);
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f1498a;

        i(ArrayList arrayList) {
            this.f1498a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.A(this.f1498a, 4);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f1500a;

        j(m mVar) {
            this.f1500a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1500a.a();
        }
    }

    private static class k extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1503d;
        private androidx.fragment.app.f.d e;

        androidx.fragment.app.f.d e(Context context) {
            if (this.f1503d) {
                return this.e;
            }
            androidx.fragment.app.f.d dVarC = androidx.fragment.app.f.c(context, b().f(), b().e() == i0.e.c.VISIBLE, this.f1502c);
            this.e = dVarC;
            this.f1503d = true;
            return dVarC;
        }

        k(i0.e eVar, t.b bVar, boolean z2) {
            super(eVar, bVar);
            this.f1503d = false;
            this.f1502c = z2;
        }
    }

    private static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i0.e f1504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t.b f1505b;

        void a() {
            this.f1504a.d(this.f1505b);
        }

        i0.e b() {
            return this.f1504a;
        }

        t.b c() {
            return this.f1505b;
        }

        boolean d() {
            i0.e.c cVar;
            i0.e.c cVarF = i0.e.c.f(this.f1504a.f().H);
            i0.e.c cVarE = this.f1504a.e();
            return cVarF == cVarE || !(cVarF == (cVar = i0.e.c.VISIBLE) || cVarE == cVar);
        }

        l(i0.e eVar, t.b bVar) {
            this.f1504a = eVar;
            this.f1505b = bVar;
        }
    }

    private static class m extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f1506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f1507d;
        private final Object e;

        private f0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            f0 f0Var = y.f1697b;
            if (f0Var != null && f0Var.e(obj)) {
                return f0Var;
            }
            f0 f0Var2 = y.f1698c;
            if (f0Var2 != null && f0Var2.e(obj)) {
                return f0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        f0 e() {
            f0 f0VarF = f(this.f1506c);
            f0 f0VarF2 = f(this.e);
            if (f0VarF == null || f0VarF2 == null || f0VarF == f0VarF2) {
                return f0VarF != null ? f0VarF : f0VarF2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f1506c + " which uses a different Transition  type than its shared element transition " + this.e);
        }

        public Object g() {
            return this.e;
        }

        Object h() {
            return this.f1506c;
        }

        public boolean i() {
            return this.e != null;
        }

        boolean j() {
            return this.f1507d;
        }

        m(i0.e eVar, t.b bVar, boolean z2, boolean z3) {
            Object objL6;
            Object objI6;
            boolean zA6;
            super(eVar, bVar);
            if (eVar.e() == i0.e.c.VISIBLE) {
                if (z2) {
                    objI6 = eVar.f().Z6();
                } else {
                    objI6 = eVar.f().I6();
                }
                this.f1506c = objI6;
                if (z2) {
                    zA6 = eVar.f().B6();
                } else {
                    zA6 = eVar.f().A6();
                }
                this.f1507d = zA6;
            } else {
                if (z2) {
                    objL6 = eVar.f().b7();
                } else {
                    objL6 = eVar.f().L6();
                }
                this.f1506c = objL6;
                this.f1507d = true;
            }
            if (z3) {
                if (z2) {
                    this.e = eVar.f().d7();
                    return;
                } else {
                    this.e = eVar.f().c7();
                    return;
                }
            }
            this.e = null;
        }
    }

    private Map<i0.e, Boolean> x(List<m> list, List<i0.e> list2, boolean z2, i0.e eVar, i0.e eVar2) {
        View view;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        ArrayList<View> arrayList2;
        i0.e eVar3;
        i0.e eVar4;
        View view2;
        Object objN;
        ArrayList<View> arrayList3;
        i0.e eVar5;
        i0.e eVar6;
        View view3;
        i0.e eVar7 = eVar;
        i0.e eVar8 = eVar2;
        HashMap map = new HashMap();
        f0 f0Var = null;
        for (m mVar : list) {
            if (!mVar.d()) {
                f0 f0VarE = mVar.e();
                if (f0Var == null) {
                    f0Var = f0VarE;
                } else if (f0VarE != null && f0Var != f0VarE) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (f0Var == null) {
            for (m mVar2 : list) {
                map.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
            return map;
        }
        View view4 = new View(m().getContext());
        Rect rect = new Rect();
        ArrayList<View> arrayList4 = new ArrayList<>();
        ArrayList<View> arrayList5 = new ArrayList<>();
        l.a aVar = new l.a();
        Object obj3 = null;
        View view5 = null;
        boolean z3 = false;
        for (m mVar3 : list) {
            if (!mVar3.i() || eVar7 == null || eVar8 == null) {
                arrayList3 = arrayList5;
                eVar5 = eVar7;
                eVar6 = eVar8;
                view5 = view5;
            } else {
                Object objB = f0Var.B(f0Var.g(mVar3.g()));
                ArrayList<String> arrayListE7 = eVar2.f().e7();
                ArrayList<String> arrayListE8 = eVar.f().e7();
                ArrayList<String> arrayListF7 = eVar.f().f7();
                View view6 = view5;
                int i2 = 0;
                while (i2 < arrayListF7.size()) {
                    int iIndexOf = arrayListE7.indexOf(arrayListF7.get(i2));
                    ArrayList<String> arrayList6 = arrayListF7;
                    if (iIndexOf != -1) {
                        arrayListE7.set(iIndexOf, arrayListE8.get(i2));
                    }
                    i2++;
                    arrayListF7 = arrayList6;
                }
                ArrayList<String> arrayListF8 = eVar2.f().f7();
                if (z2) {
                    eVar.f().J6();
                    eVar2.f().M6();
                } else {
                    eVar.f().M6();
                    eVar2.f().J6();
                }
                int i3 = 0;
                for (int size = arrayListE7.size(); i3 < size; size = size) {
                    aVar.put(arrayListE7.get(i3), arrayListF8.get(i3));
                    i3++;
                }
                l.a<String, View> aVar2 = new l.a<>();
                u(aVar2, eVar.f().H);
                aVar2.o(arrayListE7);
                aVar.o(aVar2.keySet());
                l.a<String, View> aVar3 = new l.a<>();
                u(aVar3, eVar2.f().H);
                aVar3.o(arrayListF8);
                aVar3.o(aVar.values());
                y.x(aVar, aVar3);
                v(aVar2, aVar.keySet());
                v(aVar3, aVar.values());
                if (aVar.isEmpty()) {
                    arrayList4.clear();
                    arrayList5.clear();
                    arrayList3 = arrayList5;
                    eVar5 = eVar7;
                    view5 = view6;
                    obj3 = null;
                    eVar6 = eVar8;
                } else {
                    y.f(eVar2.f(), eVar.f(), z2, aVar2, true);
                    ArrayList<View> arrayList7 = arrayList5;
                    m0.a(m(), new g(eVar2, eVar, z2, aVar3));
                    arrayList4.addAll(aVar2.values());
                    if (arrayListE7.isEmpty()) {
                        view5 = view6;
                    } else {
                        View view7 = (View) aVar2.get((String) arrayListE7.get(0));
                        f0Var.v(objB, view7);
                        view5 = view7;
                    }
                    arrayList3 = arrayList7;
                    arrayList3.addAll(aVar3.values());
                    if (!arrayListF8.isEmpty() && (view3 = (View) aVar3.get((String) arrayListF8.get(0))) != null) {
                        m0.a(m(), new h(f0Var, view3, rect));
                        z3 = true;
                    }
                    f0Var.z(objB, view4, arrayList4);
                    f0Var.t(objB, null, null, null, null, objB, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    eVar5 = eVar;
                    map.put(eVar5, bool);
                    eVar6 = eVar2;
                    map.put(eVar6, bool);
                    obj3 = objB;
                }
            }
            eVar7 = eVar5;
            arrayList4 = arrayList4;
            rect = rect;
            view4 = view4;
            eVar8 = eVar6;
            aVar = aVar;
            arrayList5 = arrayList3;
            f0Var = f0Var;
        }
        View view8 = view5;
        l.a aVar4 = aVar;
        ArrayList<View> arrayList8 = arrayList5;
        i0.e eVar9 = eVar7;
        ArrayList<View> arrayList9 = arrayList4;
        Rect rect2 = rect;
        View view9 = view4;
        f0 f0Var2 = f0Var;
        i0.e eVar10 = eVar8;
        ArrayList arrayList10 = new ArrayList();
        Object obj4 = null;
        Object objN2 = null;
        for (m mVar4 : list) {
            if (mVar4.d()) {
                map.put(mVar4.b(), Boolean.FALSE);
                mVar4.a();
            } else {
                Object objG = f0Var2.g(mVar4.h());
                i0.e eVarB = mVar4.b();
                boolean z5 = obj3 != null && (eVarB == eVar9 || eVarB == eVar10);
                if (objG == null) {
                    if (!z5) {
                        map.put(eVarB, Boolean.FALSE);
                        mVar4.a();
                    }
                    arrayList2 = arrayList8;
                    arrayList = arrayList9;
                    view = view9;
                    objN = obj4;
                    eVar3 = eVar10;
                    view2 = view8;
                } else {
                    ArrayList<View> arrayList11 = new ArrayList<>();
                    Object obj5 = obj4;
                    t(arrayList11, eVarB.f().H);
                    if (z5) {
                        if (eVarB == eVar9) {
                            arrayList11.removeAll(arrayList9);
                        } else {
                            arrayList11.removeAll(arrayList8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        f0Var2.a(objG, view9);
                        arrayList2 = arrayList8;
                        arrayList = arrayList9;
                        view = view9;
                        eVar4 = eVarB;
                        obj2 = objN2;
                        eVar3 = eVar10;
                        obj = obj5;
                    } else {
                        f0Var2.b(objG, arrayList11);
                        view = view9;
                        obj = obj5;
                        arrayList = arrayList9;
                        obj2 = objN2;
                        arrayList2 = arrayList8;
                        eVar3 = eVar10;
                        f0Var2.t(objG, objG, arrayList11, null, null, null, null);
                        if (eVarB.e() == i0.e.c.GONE) {
                            eVar4 = eVarB;
                            list2.remove(eVar4);
                            ArrayList<View> arrayList12 = new ArrayList<>(arrayList11);
                            arrayList12.remove(eVar4.f().H);
                            f0Var2.r(objG, eVar4.f().H, arrayList12);
                            m0.a(m(), new i(arrayList11));
                        } else {
                            eVar4 = eVarB;
                        }
                    }
                    if (eVar4.e() == i0.e.c.VISIBLE) {
                        arrayList10.addAll(arrayList11);
                        if (z3) {
                            f0Var2.u(objG, rect2);
                        }
                        view2 = view8;
                    } else {
                        view2 = view8;
                        f0Var2.v(objG, view2);
                    }
                    map.put(eVar4, Boolean.TRUE);
                    if (mVar4.j()) {
                        objN2 = f0Var2.n(obj2, objG, null);
                        objN = obj;
                    } else {
                        objN = f0Var2.n(obj, objG, null);
                        objN2 = obj2;
                    }
                }
                eVar10 = eVar3;
                obj4 = objN;
                view8 = view2;
                view9 = view;
                arrayList9 = arrayList;
                arrayList8 = arrayList2;
            }
        }
        ArrayList<View> arrayList13 = arrayList8;
        ArrayList<View> arrayList14 = arrayList9;
        i0.e eVar11 = eVar10;
        Object objM = f0Var2.m(objN2, obj4, obj3);
        for (m mVar5 : list) {
            if (!mVar5.d()) {
                Object objH = mVar5.h();
                i0.e eVarB2 = mVar5.b();
                boolean z6 = obj3 != null && (eVarB2 == eVar9 || eVarB2 == eVar11);
                if (objH != null || z6) {
                    if (q0.J(m())) {
                        f0Var2.w(mVar5.b().f(), objM, mVar5.c(), new j(mVar5));
                    } else {
                        if (o.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + eVarB2);
                        }
                        mVar5.a();
                    }
                }
            }
        }
        if (!q0.J(m())) {
            return map;
        }
        y.A(arrayList10, 4);
        ArrayList<String> arrayListO = f0Var2.o(arrayList13);
        f0Var2.c(m(), objM);
        f0Var2.y(m(), arrayList14, arrayList13, arrayListO, aVar4);
        y.A(arrayList10, 0);
        f0Var2.A(obj3, arrayList14, arrayList13);
        return map;
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1470a;

        static {
            int[] iArr = new int[i0.e.c.values().length];
            f1470a = iArr;
            try {
                iArr[i0.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1470a[i0.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1470a[i0.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1470a[i0.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void w(List<k> list, List<i0.e> list2, boolean z2, Map<i0.e, Boolean> map) {
        ViewGroup viewGroupM = m();
        Context context = viewGroupM.getContext();
        ArrayList<k> arrayList = new ArrayList();
        boolean z3 = false;
        for (k kVar : list) {
            if (kVar.d()) {
                kVar.a();
            } else {
                androidx.fragment.app.f.d dVarE = kVar.e(context);
                if (dVarE == null) {
                    kVar.a();
                } else {
                    Animator animator = dVarE.f1545b;
                    if (animator == null) {
                        arrayList.add(kVar);
                    } else {
                        i0.e eVarB = kVar.b();
                        Fragment fragmentF = eVarB.f();
                        if (Boolean.TRUE.equals(map.get(eVarB))) {
                            if (o.F0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragmentF + " as this Fragment was involved in a Transition.");
                            }
                            kVar.a();
                        } else {
                            boolean z5 = eVarB.e() == i0.e.c.GONE;
                            if (z5) {
                                list2.remove(eVarB);
                            }
                            View view = fragmentF.H;
                            viewGroupM.startViewTransition(view);
                            animator.addListener(new C0024c(viewGroupM, view, z5, eVarB, kVar));
                            animator.setTarget(view);
                            animator.start();
                            kVar.c().c(new d(animator));
                            z3 = true;
                        }
                    }
                }
            }
        }
        for (k kVar2 : arrayList) {
            i0.e eVarB2 = kVar2.b();
            Fragment fragmentF2 = eVarB2.f();
            if (z2) {
                if (o.F0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Transitions.");
                }
                kVar2.a();
            } else if (z3) {
                if (o.F0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Animators.");
                }
                kVar2.a();
            } else {
                View view2 = fragmentF2.H;
                Animation animation = (Animation) w.g.g(((androidx.fragment.app.f.d) w.g.g(kVar2.e(context))).f1544a);
                if (eVarB2.e() != i0.e.c.REMOVED) {
                    view2.startAnimation(animation);
                    kVar2.a();
                } else {
                    viewGroupM.startViewTransition(view2);
                    androidx.fragment.app.f.e eVar = new androidx.fragment.app.f.e(animation, viewGroupM, view2);
                    eVar.setAnimationListener(new e(viewGroupM, view2, kVar2));
                    view2.startAnimation(eVar);
                }
                kVar2.c().c(new f(view2, viewGroupM, kVar2));
            }
        }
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
        if (y0.a(viewGroup)) {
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

    c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085 */
    @Override // androidx.fragment.app.i0
    void f(List<i0.e> list, boolean z2) {
        i0.e eVar = null;
        i0.e eVar2 = null;
        for (i0.e eVar3 : list) {
            i0.e.c cVarF = i0.e.c.f(eVar3.f().H);
            int i2 = a.f1470a[eVar3.e().ordinal()];
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                if (i2 == 4 && cVarF != i0.e.c.VISIBLE) {
                    eVar2 = eVar3;
                }
            } else if (cVarF == i0.e.c.VISIBLE && eVar == null) {
                eVar = eVar3;
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        for (i0.e eVar4 : list) {
            t.b bVar = new t.b();
            eVar4.j(bVar);
            arrayList.add(new k(eVar4, bVar, z2));
            t.b bVar2 = new t.b();
            eVar4.j(bVar2);
            boolean z3 = false;
            if (z2) {
                if (eVar4 == eVar) {
                    z3 = true;
                }
            } else if (eVar4 == eVar2) {
                z3 = true;
            }
            arrayList2.add(new m(eVar4, bVar2, z2, z3));
            eVar4.a(new b(arrayList3, eVar4));
        }
        Map<i0.e, Boolean> mapX = x(arrayList2, arrayList3, z2, eVar, eVar2);
        w(arrayList, arrayList3, mapX.containsValue(Boolean.TRUE), mapX);
        Iterator<i0.e> it = arrayList3.iterator();
        while (it.hasNext()) {
            s(it.next());
        }
        arrayList3.clear();
    }

    void s(i0.e eVar) {
        eVar.e().a(eVar.f().H);
    }

    void u(Map<String, View> map, View view) {
        String strD = q0.D(view);
        if (strD != null) {
            map.put(strD, view);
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

    void v(l.a<String, View> aVar, Collection<String> collection) {
        Iterator it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(q0.D((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }
}
