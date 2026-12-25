package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.m0;
import androidx.core.view.q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f1696a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final f0 f1697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final f0 f1698c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f1699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f1700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t.b f1701c;

        a(g gVar, Fragment fragment, t.b bVar) {
            this.f1699a = gVar;
            this.f1700b = fragment;
            this.f1701c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1699a.a(this.f1700b, this.f1701c);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f1702a;

        b(ArrayList arrayList) {
            this.f1702a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.A(this.f1702a, 4);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f1703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f1704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t.b f1705c;

        c(g gVar, Fragment fragment, t.b bVar) {
            this.f1703a = gVar;
            this.f1704b = fragment;
            this.f1705c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1703a.a(this.f1704b, this.f1705c);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f1706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f0 f1707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f1708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Fragment f1709d;
        final /* synthetic */ ArrayList e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f1710f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f1711g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Object f1712h;

        d(Object obj, f0 f0Var, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f1706a = obj;
            this.f1707b = f0Var;
            this.f1708c = view;
            this.f1709d = fragment;
            this.e = arrayList;
            this.f1710f = arrayList2;
            this.f1711g = arrayList3;
            this.f1712h = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f1706a;
            if (obj != null) {
                this.f1707b.p(obj, this.f1708c);
                this.f1710f.addAll(y.k(this.f1707b, this.f1706a, this.f1709d, this.e, this.f1708c));
            }
            if (this.f1711g != null) {
                if (this.f1712h != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f1708c);
                    this.f1707b.q(this.f1712h, this.f1711g, arrayList);
                }
                this.f1711g.clear();
                this.f1711g.add(this.f1708c);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f1713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f1714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l.a f1716d;
        final /* synthetic */ View e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f0 f1717f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Rect f1718g;

        e(Fragment fragment, Fragment fragment2, boolean z2, l.a aVar, View view, f0 f0Var, Rect rect) {
            this.f1713a = fragment;
            this.f1714b = fragment2;
            this.f1715c = z2;
            this.f1716d = aVar;
            this.e = view;
            this.f1717f = f0Var;
            this.f1718g = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.f(this.f1713a, this.f1714b, this.f1715c, this.f1716d, false);
            View view = this.e;
            if (view != null) {
                this.f1717f.k(view, this.f1718g);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f1719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l.a f1720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f1721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f1722d;
        final /* synthetic */ ArrayList e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f1723f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Fragment f1724g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Fragment f1725h;
        final /* synthetic */ boolean i;
        final /* synthetic */ ArrayList j;
        final /* synthetic */ Object k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Rect f1726l;

        f(f0 f0Var, l.a aVar, Object obj, h hVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z2, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f1719a = f0Var;
            this.f1720b = aVar;
            this.f1721c = obj;
            this.f1722d = hVar;
            this.e = arrayList;
            this.f1723f = view;
            this.f1724g = fragment;
            this.f1725h = fragment2;
            this.i = z2;
            this.j = arrayList2;
            this.k = obj2;
            this.f1726l = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.a<String, View> aVarH = y.h(this.f1719a, this.f1720b, this.f1721c, this.f1722d);
            if (aVarH != null) {
                this.e.addAll(aVarH.values());
                this.e.add(this.f1723f);
            }
            y.f(this.f1724g, this.f1725h, this.i, aVarH, false);
            Object obj = this.f1721c;
            if (obj != null) {
                this.f1719a.A(obj, this.j, this.e);
                View viewS = y.s(aVarH, this.f1722d, this.k, this.i);
                if (viewS != null) {
                    this.f1719a.k(viewS, this.f1726l);
                }
            }
        }
    }

    interface g {
        void a(Fragment fragment, t.b bVar);

        void b(Fragment fragment, t.b bVar);
    }

    static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Fragment f1727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f1729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Fragment f1730d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f1731f;

        h() {
        }
    }

    private static Object m(f0 f0Var, ViewGroup viewGroup, View view, l.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = hVar.f1727a;
        Fragment fragment2 = hVar.f1730d;
        if (fragment != null) {
            fragment.M8().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z2 = hVar.f1728b;
        Object objT = aVar.isEmpty() ? null : t(f0Var, fragment, fragment2, z2);
        l.a<String, View> aVarI = i(f0Var, aVar, objT, hVar);
        l.a<String, View> aVarH = h(f0Var, aVar, objT, hVar);
        if (aVar.isEmpty()) {
            if (aVarI != null) {
                aVarI.clear();
            }
            if (aVarH != null) {
                aVarH.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, aVarI, aVar.keySet());
            a(arrayList2, aVarH, aVar.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z2, aVarI, true);
        if (obj3 != null) {
            arrayList2.add(view);
            f0Var.z(obj3, view, arrayList);
            z(f0Var, obj3, obj2, aVarI, hVar.e, hVar.f1731f);
            Rect rect2 = new Rect();
            View viewS = s(aVarH, hVar, obj, z2);
            if (viewS != null) {
                f0Var.u(obj, rect2);
            }
            rect = rect2;
            view2 = viewS;
        } else {
            view2 = null;
            rect = null;
        }
        m0.a(viewGroup, new e(fragment, fragment2, z2, aVarH, view2, f0Var, rect));
        return obj3;
    }

    static {
        f1697b = Build.VERSION.SDK_INT >= 21 ? new e0() : null;
        f1698c = w();
    }

    static void A(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    static void B(Context context, androidx.fragment.app.g gVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z2, g gVar2) {
        ViewGroup viewGroup;
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            androidx.fragment.app.a aVar = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                e(aVar, sparseArray, z2);
            } else {
                c(aVar, sparseArray, z2);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(context);
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                l.a<String, String> aVarD = d(iKeyAt, arrayList, arrayList2, i, i2);
                h hVar = (h) sparseArray.valueAt(i4);
                if (gVar.d() && (viewGroup = (ViewGroup) gVar.c(iKeyAt)) != null) {
                    if (z2) {
                        o(viewGroup, hVar, view, aVarD, gVar2);
                    } else {
                        n(viewGroup, hVar, view, aVarD, gVar2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x006e */
    /* JADX WARN: Code duplicated, block: B:57:0x0070 */
    /* JADX WARN: Code duplicated, block: B:64:0x007f */
    /* JADX WARN: Code duplicated, block: B:65:0x0081 */
    /* JADX WARN: Code duplicated, block: B:66:0x0084 */
    /* JADX WARN: Code duplicated, block: B:70:0x008c */
    /* JADX WARN: Code duplicated, block: B:71:0x008e */
    private static void b(androidx.fragment.app.a aVar, x.a aVar2, SparseArray<h> sparseArray, boolean z2, boolean z3) {
        int i;
        boolean z5;
        boolean z6;
        boolean z7;
        View view;
        boolean z8;
        Fragment fragment = aVar2.f1690b;
        if (fragment == null || (i = fragment.x) == 0) {
            return;
        }
        int i2 = z2 ? f1696a[aVar2.f1689a] : aVar2.f1689a;
        boolean z9 = false;
        boolean z10 = true;
        if (i2 == 1) {
            if (z3) {
                z5 = fragment.V;
            } else if (!fragment.f1433l || fragment.f1439z) {
                z5 = false;
            } else {
                z5 = true;
            }
            z9 = z5;
            z6 = false;
            z7 = false;
        } else if (i2 == 3) {
            if (z3 ? !fragment.f1433l || fragment.f1439z : fragment.f1433l || (view = fragment.H) == null || view.getVisibility() != 0 || fragment.X < 0.0f) {
                z8 = false;
            } else {
                z8 = true;
            }
            z7 = z8;
            z6 = true;
            z10 = false;
        } else if (i2 != 4) {
            if (i2 != 5) {
                if (i2 != 6) {
                    if (i2 != 7) {
                        z6 = false;
                        z10 = false;
                    } else {
                        if (z3) {
                            z5 = fragment.V;
                        } else {
                            if (fragment.f1433l) {
                            }
                            z5 = false;
                        }
                        z9 = z5;
                        z6 = false;
                    }
                }
                if (z3) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                z7 = z8;
                z6 = true;
                z10 = false;
            } else {
                if (!z3) {
                    z5 = fragment.f1439z;
                } else if (fragment.W && !fragment.f1439z && fragment.f1433l) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z9 = z5;
                z6 = false;
            }
            z7 = false;
        } else {
            if (!z3 ? !(!fragment.f1433l || fragment.f1439z) : fragment.W && fragment.f1433l && fragment.f1439z) {
                z8 = false;
            } else {
                z8 = true;
            }
            z7 = z8;
            z6 = true;
            z10 = false;
        }
        h hVarP = sparseArray.get(i);
        if (z9) {
            hVarP = p(hVarP, sparseArray, i);
            hVarP.f1727a = fragment;
            hVarP.f1728b = z2;
            hVarP.f1729c = aVar;
        }
        if (!z3 && z10) {
            if (hVarP != null && hVarP.f1730d == fragment) {
                hVarP.f1730d = null;
            }
            if (!aVar.f1688r) {
                o oVar = aVar.f1461t;
                oVar.r0().p(oVar.v(fragment));
                oVar.Q0(fragment);
            }
        }
        if (z7 && (hVarP == null || hVarP.f1730d == null)) {
            hVarP = p(hVarP, sparseArray, i);
            hVarP.f1730d = fragment;
            hVarP.e = z2;
            hVarP.f1731f = aVar;
        }
        if (z3 || !z6 || hVarP == null || hVarP.f1727a != fragment) {
            return;
        }
        hVarP.f1727a = null;
    }

    public static void c(androidx.fragment.app.a aVar, SparseArray<h> sparseArray, boolean z2) {
        int size = aVar.f1681c.size();
        for (int i = 0; i < size; i++) {
            b(aVar, aVar.f1681c.get(i), sparseArray, false, z2);
        }
    }

    private static l.a<String, String> d(int i, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        l.a<String, String> aVar = new l.a<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            androidx.fragment.app.a aVar2 = arrayList.get(i4);
            if (aVar2.D(i)) {
                boolean zBooleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = aVar2.p;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (zBooleanValue) {
                        arrayList3 = aVar2.p;
                        arrayList4 = aVar2.q;
                    } else {
                        ArrayList<String> arrayList6 = aVar2.p;
                        arrayList3 = aVar2.q;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String str3 = (String) aVar.remove(str2);
                        if (str3 != null) {
                            aVar.put(str, str3);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static void e(androidx.fragment.app.a aVar, SparseArray<h> sparseArray, boolean z2) {
        if (aVar.f1461t.n0().d()) {
            for (int size = aVar.f1681c.size() - 1; size >= 0; size--) {
                b(aVar, aVar.f1681c.get(size), sparseArray, true, z2);
            }
        }
    }

    static void f(Fragment fragment, Fragment fragment2, boolean z2, l.a<String, View> aVar, boolean z3) {
        if (z2) {
            fragment2.J6();
        } else {
            fragment.J6();
        }
    }

    static l.a<String, View> h(f0 f0Var, l.a<String, String> aVar, Object obj, h hVar) {
        ArrayList<String> arrayList;
        Fragment fragment = hVar.f1727a;
        View viewL7 = fragment.l7();
        if (aVar.isEmpty() || obj == null || viewL7 == null) {
            aVar.clear();
            return null;
        }
        l.a<String, View> aVar2 = new l.a<>();
        f0Var.j(aVar2, viewL7);
        androidx.fragment.app.a aVar3 = hVar.f1729c;
        if (hVar.f1728b) {
            fragment.M6();
            arrayList = aVar3.p;
        } else {
            fragment.J6();
            arrayList = aVar3.q;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
            aVar2.o(aVar.values());
        }
        x(aVar, aVar2);
        return aVar2;
    }

    private static f0 j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object objL6 = fragment.L6();
            if (objL6 != null) {
                arrayList.add(objL6);
            }
            Object objB7 = fragment.b7();
            if (objB7 != null) {
                arrayList.add(objB7);
            }
            Object objD7 = fragment.d7();
            if (objD7 != null) {
                arrayList.add(objD7);
            }
        }
        if (fragment2 != null) {
            Object objI6 = fragment2.I6();
            if (objI6 != null) {
                arrayList.add(objI6);
            }
            Object objZ6 = fragment2.Z6();
            if (objZ6 != null) {
                arrayList.add(objZ6);
            }
            Object objC7 = fragment2.c7();
            if (objC7 != null) {
                arrayList.add(objC7);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        f0 f0Var = f1697b;
        if (f0Var != null && g(f0Var, arrayList)) {
            return f0Var;
        }
        f0 f0Var2 = f1698c;
        if (f0Var2 != null && g(f0Var2, arrayList)) {
            return f0Var2;
        }
        if (f0Var == null && f0Var2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    static ArrayList<View> k(f0 f0Var, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View viewL7 = fragment.l7();
        if (viewL7 != null) {
            f0Var.f(arrayList2, viewL7);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        f0Var.b(obj, arrayList2);
        return arrayList2;
    }

    private static Object l(f0 f0Var, ViewGroup viewGroup, View view, l.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        Rect rect;
        Fragment fragment = hVar.f1727a;
        Fragment fragment2 = hVar.f1730d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z2 = hVar.f1728b;
        Object objT = aVar.isEmpty() ? null : t(f0Var, fragment, fragment2, z2);
        l.a<String, View> aVarI = i(f0Var, aVar, objT, hVar);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(aVarI.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z2, aVarI, true);
        if (obj3 != null) {
            rect = new Rect();
            f0Var.z(obj3, view, arrayList);
            z(f0Var, obj3, obj2, aVarI, hVar.e, hVar.f1731f);
            if (obj != null) {
                f0Var.u(obj, rect);
            }
        } else {
            rect = null;
        }
        m0.a(viewGroup, new f(f0Var, aVar, obj3, hVar, arrayList2, view, fragment, fragment2, z2, arrayList, obj, rect));
        return obj3;
    }

    private static void n(ViewGroup viewGroup, h hVar, View view, l.a<String, String> aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f1727a;
        Fragment fragment2 = hVar.f1730d;
        f0 f0VarJ = j(fragment2, fragment);
        if (f0VarJ == null) {
            return;
        }
        boolean z2 = hVar.f1728b;
        boolean z3 = hVar.e;
        Object objQ = q(f0VarJ, fragment, z2);
        Object objR = r(f0VarJ, fragment2, z3);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objL = l(f0VarJ, viewGroup, view, aVar, hVar, arrayList, arrayList2, objQ, objR);
        if (objQ == null && objL == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList<View> arrayListK = k(f0VarJ, obj, fragment2, arrayList, view);
        if (arrayListK == null || arrayListK.isEmpty()) {
            obj = null;
        }
        Object obj2 = obj;
        f0VarJ.a(objQ, view);
        Object objU = u(f0VarJ, objQ, obj2, objL, fragment, hVar.f1728b);
        if (fragment2 != null && arrayListK != null && (arrayListK.size() > 0 || arrayList.size() > 0)) {
            t.b bVar = new t.b();
            gVar.b(fragment2, bVar);
            f0VarJ.w(fragment2, objU, bVar, new c(gVar, fragment2, bVar));
        }
        if (objU != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            f0VarJ.t(objU, objQ, arrayList3, obj2, arrayListK, objL, arrayList2);
            y(f0VarJ, viewGroup, fragment, view, arrayList2, objQ, arrayList3, obj2, arrayListK);
            f0VarJ.x(viewGroup, arrayList2, aVar);
            f0VarJ.c(viewGroup, objU);
            f0VarJ.s(viewGroup, arrayList2, aVar);
        }
    }

    private static void o(ViewGroup viewGroup, h hVar, View view, l.a<String, String> aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f1727a;
        Fragment fragment2 = hVar.f1730d;
        f0 f0VarJ = j(fragment2, fragment);
        if (f0VarJ == null) {
            return;
        }
        boolean z2 = hVar.f1728b;
        boolean z3 = hVar.e;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objQ = q(f0VarJ, fragment, z2);
        Object objR = r(f0VarJ, fragment2, z3);
        Object objM = m(f0VarJ, viewGroup, view, aVar, hVar, arrayList2, arrayList, objQ, objR);
        if (objQ == null && objM == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList<View> arrayListK = k(f0VarJ, obj, fragment2, arrayList2, view);
        ArrayList<View> arrayListK2 = k(f0VarJ, objQ, fragment, arrayList, view);
        A(arrayListK2, 4);
        Object objU = u(f0VarJ, objQ, obj, objM, fragment, z2);
        if (fragment2 != null && arrayListK != null && (arrayListK.size() > 0 || arrayList2.size() > 0)) {
            t.b bVar = new t.b();
            gVar.b(fragment2, bVar);
            f0VarJ.w(fragment2, objU, bVar, new a(gVar, fragment2, bVar));
        }
        if (objU != null) {
            v(f0VarJ, obj, fragment2, arrayListK);
            ArrayList<String> arrayListO = f0VarJ.o(arrayList);
            f0VarJ.t(objU, objQ, arrayListK2, obj, arrayListK, objM, arrayList);
            f0VarJ.c(viewGroup, objU);
            f0VarJ.y(viewGroup, arrayList2, arrayList, arrayListO, aVar);
            A(arrayListK2, 0);
            f0VarJ.A(objM, arrayList2, arrayList);
        }
    }

    private static h p(h hVar, SparseArray<h> sparseArray, int i) {
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h();
        sparseArray.put(i, hVar2);
        return hVar2;
    }

    private static Object q(f0 f0Var, Fragment fragment, boolean z2) {
        if (fragment == null) {
            return null;
        }
        return f0Var.g(z2 ? fragment.Z6() : fragment.I6());
    }

    private static Object r(f0 f0Var, Fragment fragment, boolean z2) {
        if (fragment == null) {
            return null;
        }
        return f0Var.g(z2 ? fragment.b7() : fragment.L6());
    }

    static View s(l.a<String, View> aVar, h hVar, Object obj, boolean z2) {
        ArrayList<String> arrayList;
        androidx.fragment.app.a aVar2 = hVar.f1729c;
        if (obj == null || aVar == null || (arrayList = aVar2.p) == null || arrayList.isEmpty()) {
            return null;
        }
        return (View) aVar.get(z2 ? aVar2.p.get(0) : aVar2.q.get(0));
    }

    private static Object t(f0 f0Var, Fragment fragment, Fragment fragment2, boolean z2) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return f0Var.B(f0Var.g(z2 ? fragment2.d7() : fragment.c7()));
    }

    private static Object u(f0 f0Var, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z2) {
        boolean zB6;
        if (obj == null || obj2 == null || fragment == null) {
            zB6 = true;
        } else {
            zB6 = z2 ? fragment.B6() : fragment.A6();
        }
        return zB6 ? f0Var.n(obj2, obj, obj3) : f0Var.m(obj2, obj, obj3);
    }

    private static void v(f0 f0Var, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.f1433l && fragment.f1439z && fragment.W) {
            fragment.V8(true);
            f0Var.r(obj, fragment.l7(), arrayList);
            m0.a(fragment.G, new b(arrayList));
        }
    }

    private static f0 w() {
        try {
            return (f0) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void y(f0 f0Var, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        m0.a(viewGroup, new d(obj, f0Var, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    private static void z(f0 f0Var, Object obj, Object obj2, l.a<String, View> aVar, boolean z2, androidx.fragment.app.a aVar2) {
        ArrayList<String> arrayList = aVar2.p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = (View) aVar.get(z2 ? aVar2.q.get(0) : aVar2.p.get(0));
        f0Var.v(obj, view);
        if (obj2 != null) {
            f0Var.v(obj2, view);
        }
    }

    private static void a(ArrayList<View> arrayList, l.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.m(size);
            if (collection.contains(q0.D(view))) {
                arrayList.add(view);
            }
        }
    }

    private static boolean g(f0 f0Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!f0Var.e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static l.a<String, View> i(f0 f0Var, l.a<String, String> aVar, Object obj, h hVar) {
        ArrayList<String> arrayList;
        if (!aVar.isEmpty() && obj != null) {
            Fragment fragment = hVar.f1730d;
            l.a<String, View> aVar2 = new l.a<>();
            f0Var.j(aVar2, fragment.M8());
            androidx.fragment.app.a aVar3 = hVar.f1731f;
            if (hVar.e) {
                fragment.J6();
                arrayList = aVar3.q;
            } else {
                fragment.M6();
                arrayList = aVar3.p;
            }
            if (arrayList != null) {
                aVar2.o(arrayList);
            }
            aVar.o(aVar2.keySet());
            return aVar2;
        }
        aVar.clear();
        return null;
    }

    static void x(l.a<String, String> aVar, l.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey((String) aVar.m(size))) {
                aVar.k(size);
            }
        }
    }
}
