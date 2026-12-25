package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.q0;
import androidx.fragment.R$id;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f1669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f1670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Fragment f1671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1672d = false;
    private int e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1673a;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        a(View view) {
            this.f1673a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f1673a.removeOnAttachStateChangeListener(this);
            q0.W(this.f1673a);
        }
    }

    v(n nVar, w wVar, Fragment fragment) {
        this.f1669a = nVar;
        this.f1670b = wVar;
        this.f1671c = fragment;
    }

    void a() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f1671c);
        }
        Fragment fragment = this.f1671c;
        fragment.k8(fragment.f1426b);
        n nVar = this.f1669a;
        Fragment fragment2 = this.f1671c;
        nVar.a(fragment2, fragment2.f1426b, false);
    }

    void c() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f1671c);
        }
        Fragment fragment = this.f1671c;
        Fragment fragment2 = fragment.f1431h;
        v vVarM = null;
        if (fragment2 != null) {
            v vVarM2 = this.f1670b.m(fragment2.f1429f);
            if (vVarM2 == null) {
                throw new IllegalStateException("Fragment " + this.f1671c + " declared target fragment " + this.f1671c.f1431h + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f1671c;
            fragment3.i = fragment3.f1431h.f1429f;
            fragment3.f1431h = null;
            vVarM = vVarM2;
        } else {
            String str = fragment.i;
            if (str != null && (vVarM = this.f1670b.m(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f1671c + " declared target fragment " + this.f1671c.i + " that does not belong to this FragmentManager!");
            }
        }
        if (vVarM != null && (o.P || vVarM.k().f1425a < 1)) {
            vVarM.m();
        }
        Fragment fragment4 = this.f1671c;
        fragment4.f1437t = fragment4.s.t0();
        Fragment fragment5 = this.f1671c;
        fragment5.v = fragment5.s.w0();
        this.f1669a.g(this.f1671c, false);
        this.f1671c.l8();
        this.f1669a.b(this.f1671c, false);
    }

    void e() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f1671c);
        }
        Fragment fragment = this.f1671c;
        if (fragment.Z) {
            fragment.N8(fragment.f1426b);
            this.f1671c.f1425a = 1;
            return;
        }
        this.f1669a.h(fragment, fragment.f1426b, false);
        Fragment fragment2 = this.f1671c;
        fragment2.o8(fragment2.f1426b);
        n nVar = this.f1669a;
        Fragment fragment3 = this.f1671c;
        nVar.c(fragment3, fragment3.f1426b, false);
    }

    void g() {
        Fragment fragmentF;
        if (o.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f1671c);
        }
        Fragment fragment = this.f1671c;
        boolean zIsChangingConfigurations = true;
        boolean z2 = fragment.m && !fragment.u7();
        if (!(z2 || this.f1670b.o().o(this.f1671c))) {
            String str = this.f1671c.i;
            if (str != null && (fragmentF = this.f1670b.f(str)) != null && fragmentF.B) {
                this.f1671c.f1431h = fragmentF;
            }
            this.f1671c.f1425a = 0;
            return;
        }
        l<?> lVar = this.f1671c.f1437t;
        if (lVar instanceof androidx.lifecycle.w) {
            zIsChangingConfigurations = this.f1670b.o().l();
        } else if (lVar.f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) lVar.f()).isChangingConfigurations();
        }
        if (z2 || zIsChangingConfigurations) {
            this.f1670b.o().f(this.f1671c);
        }
        this.f1671c.r8();
        this.f1669a.d(this.f1671c, false);
        for (v vVar : this.f1670b.k()) {
            if (vVar != null) {
                Fragment fragmentK = vVar.k();
                if (this.f1671c.f1429f.equals(fragmentK.i)) {
                    fragmentK.f1431h = this.f1671c;
                    fragmentK.i = null;
                }
            }
        }
        Fragment fragment2 = this.f1671c;
        String str2 = fragment2.i;
        if (str2 != null) {
            fragment2.f1431h = this.f1670b.f(str2);
        }
        this.f1670b.q(this);
    }

    void h() {
        View view;
        if (o.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f1671c);
        }
        Fragment fragment = this.f1671c;
        ViewGroup viewGroup = fragment.G;
        if (viewGroup != null && (view = fragment.H) != null) {
            viewGroup.removeView(view);
        }
        this.f1671c.s8();
        this.f1669a.n(this.f1671c, false);
        Fragment fragment2 = this.f1671c;
        fragment2.G = null;
        fragment2.H = null;
        fragment2.f0 = null;
        fragment2.g0.i(null);
        this.f1671c.f1435o = false;
    }

    void i() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f1671c);
        }
        this.f1671c.t8();
        boolean z2 = false;
        this.f1669a.e(this.f1671c, false);
        Fragment fragment = this.f1671c;
        fragment.f1425a = -1;
        fragment.f1437t = null;
        fragment.v = null;
        fragment.s = null;
        if (fragment.m && !fragment.u7()) {
            z2 = true;
        }
        if (z2 || this.f1670b.o().o(this.f1671c)) {
            if (o.F0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f1671c);
            }
            this.f1671c.o7();
        }
    }

    void n() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f1671c);
        }
        this.f1671c.z8();
        this.f1669a.f(this.f1671c, false);
    }

    void p() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f1671c);
        }
        View viewN6 = this.f1671c.N6();
        if (viewN6 != null && l(viewN6)) {
            boolean zRequestFocus = viewN6.requestFocus();
            if (o.F0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(viewN6);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f1671c);
                sb.append(" resulting in focused view ");
                sb.append(this.f1671c.H.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f1671c.U8(null);
        this.f1671c.D8();
        this.f1669a.i(this.f1671c, false);
        Fragment fragment = this.f1671c;
        fragment.f1426b = null;
        fragment.f1427c = null;
        fragment.f1428d = null;
    }

    void v() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f1671c);
        }
        this.f1671c.F8();
        this.f1669a.k(this.f1671c, false);
    }

    void w() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f1671c);
        }
        this.f1671c.G8();
        this.f1669a.l(this.f1671c, false);
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1675a;

        static {
            int[] iArr = new int[androidx.lifecycle.d.b.values().length];
            f1675a = iArr;
            try {
                iArr[androidx.lifecycle.d.b.e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1675a[androidx.lifecycle.d.b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1675a[androidx.lifecycle.d.b.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1675a[androidx.lifecycle.d.b.b.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private boolean l(View view) {
        if (view == this.f1671c.H) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f1671c.H) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f1671c.E8(bundle);
        this.f1669a.j(this.f1671c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f1671c.H != null) {
            t();
        }
        if (this.f1671c.f1427c != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f1671c.f1427c);
        }
        if (this.f1671c.f1428d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f1671c.f1428d);
        }
        if (!this.f1671c.J) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f1671c.J);
        }
        return bundle;
    }

    void b() {
        int iJ = this.f1670b.j(this.f1671c);
        Fragment fragment = this.f1671c;
        fragment.G.addView(fragment.H, iJ);
    }

    int d() {
        Fragment fragment;
        ViewGroup viewGroup;
        Fragment fragment2 = this.f1671c;
        if (fragment2.s == null) {
            return fragment2.f1425a;
        }
        int iMin = this.e;
        int i = b.f1675a[fragment2.d0.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i != 3) {
                iMin = i != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f1671c;
        if (fragment3.n) {
            if (fragment3.f1435o) {
                iMin = Math.max(this.e, 2);
                View view = this.f1671c.H;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.e < 4 ? Math.min(iMin, fragment3.f1425a) : Math.min(iMin, 1);
            }
        }
        if (!this.f1671c.f1433l) {
            iMin = Math.min(iMin, 1);
        }
        i0.e.b bVarL = (!o.P || (viewGroup = (fragment = this.f1671c).G) == null) ? null : i0.n(viewGroup, fragment.U6()).l(this);
        if (bVarL == i0.e.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVarL == i0.e.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f1671c;
            if (fragment4.m) {
                iMin = fragment4.u7() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f1671c;
        if (fragment5.I && fragment5.f1425a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (o.F0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f1671c);
        }
        return iMin;
    }

    void f() {
        String resourceName;
        if (this.f1671c.n) {
            return;
        }
        if (o.F0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f1671c);
        }
        Fragment fragment = this.f1671c;
        LayoutInflater layoutInflaterU8 = fragment.u8(fragment.f1426b);
        Fragment fragment2 = this.f1671c;
        ViewGroup viewGroup = fragment2.G;
        if (viewGroup == null) {
            int i = fragment2.x;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f1671c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.s.n0().c(this.f1671c.x);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f1671c;
                    if (!fragment3.p) {
                        try {
                            resourceName = fragment3.a7().getResourceName(this.f1671c.x);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f1671c.x) + " (" + resourceName + ") for fragment " + this.f1671c);
                    }
                }
            }
        }
        Fragment fragment4 = this.f1671c;
        fragment4.G = viewGroup;
        fragment4.q8(layoutInflaterU8, viewGroup, fragment4.f1426b);
        View view = this.f1671c.H;
        if (view != null) {
            boolean z2 = false;
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f1671c;
            fragment5.H.setTag(R$id.fragment_container_view_tag, fragment5);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment6 = this.f1671c;
            if (fragment6.f1439z) {
                fragment6.H.setVisibility(8);
            }
            if (q0.I(this.f1671c.H)) {
                q0.W(this.f1671c.H);
            } else {
                View view2 = this.f1671c.H;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f1671c.H8();
            n nVar = this.f1669a;
            Fragment fragment7 = this.f1671c;
            nVar.m(fragment7, fragment7.H, fragment7.f1426b, false);
            int visibility = this.f1671c.H.getVisibility();
            float alpha = this.f1671c.H.getAlpha();
            if (o.P) {
                this.f1671c.b9(alpha);
                Fragment fragment8 = this.f1671c;
                if (fragment8.G != null && visibility == 0) {
                    View viewFindFocus = fragment8.H.findFocus();
                    if (viewFindFocus != null) {
                        this.f1671c.U8(viewFindFocus);
                        if (o.F0(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f1671c);
                        }
                    }
                    this.f1671c.H.setAlpha(0.0f);
                }
            } else {
                Fragment fragment9 = this.f1671c;
                if (visibility == 0 && fragment9.G != null) {
                    z2 = true;
                }
                fragment9.V = z2;
            }
        }
        this.f1671c.f1425a = 2;
    }

    void j() {
        Fragment fragment = this.f1671c;
        if (fragment.n && fragment.f1435o && !fragment.q) {
            if (o.F0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f1671c);
            }
            Fragment fragment2 = this.f1671c;
            fragment2.q8(fragment2.u8(fragment2.f1426b), null, this.f1671c.f1426b);
            View view = this.f1671c.H;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f1671c;
                fragment3.H.setTag(R$id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f1671c;
                if (fragment4.f1439z) {
                    fragment4.H.setVisibility(8);
                }
                this.f1671c.H8();
                n nVar = this.f1669a;
                Fragment fragment5 = this.f1671c;
                nVar.m(fragment5, fragment5.H, fragment5.f1426b, false);
                this.f1671c.f1425a = 2;
            }
        }
    }

    Fragment k() {
        return this.f1671c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f1672d) {
            if (o.F0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f1672d = true;
            while (true) {
                int iD = d();
                Fragment fragment = this.f1671c;
                int i = fragment.f1425a;
                if (iD == i) {
                    if (o.P && fragment.W) {
                        if (fragment.H != null && (viewGroup = fragment.G) != null) {
                            i0 i0VarN = i0.n(viewGroup, fragment.U6());
                            if (this.f1671c.f1439z) {
                                i0VarN.c(this);
                            } else {
                                i0VarN.e(this);
                            }
                        }
                        Fragment fragment2 = this.f1671c;
                        o oVar = fragment2.s;
                        if (oVar != null) {
                            oVar.D0(fragment2);
                        }
                        Fragment fragment3 = this.f1671c;
                        fragment3.W = false;
                        fragment3.T7(fragment3.f1439z);
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            this.f1671c.f1425a = 1;
                            break;
                        case 2:
                            fragment.f1435o = false;
                            fragment.f1425a = 2;
                            break;
                        case 3:
                            if (o.F0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f1671c);
                            }
                            Fragment fragment4 = this.f1671c;
                            if (fragment4.H != null && fragment4.f1427c == null) {
                                t();
                            }
                            Fragment fragment5 = this.f1671c;
                            if (fragment5.H != null && (viewGroup3 = fragment5.G) != null) {
                                i0.n(viewGroup3, fragment5.U6()).d(this);
                            }
                            this.f1671c.f1425a = 3;
                            break;
                        case 4:
                            w();
                            break;
                        case 5:
                            fragment.f1425a = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.H != null && (viewGroup2 = fragment.G) != null) {
                                i0.n(viewGroup2, fragment.U6()).b(i0.e.c.e(this.f1671c.H.getVisibility()), this);
                            }
                            this.f1671c.f1425a = 4;
                            break;
                        case 5:
                            v();
                            break;
                        case 6:
                            fragment.f1425a = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
            }
        } finally {
            this.f1672d = false;
        }
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f1671c.f1426b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f1671c;
        fragment.f1427c = fragment.f1426b.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f1671c;
        fragment2.f1428d = fragment2.f1426b.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f1671c;
        fragment3.i = fragment3.f1426b.getString("android:target_state");
        Fragment fragment4 = this.f1671c;
        if (fragment4.i != null) {
            fragment4.j = fragment4.f1426b.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f1671c;
        Boolean bool = fragment5.e;
        if (bool != null) {
            fragment5.J = bool.booleanValue();
            this.f1671c.e = null;
        } else {
            fragment5.J = fragment5.f1426b.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f1671c;
        if (fragment6.J) {
            return;
        }
        fragment6.I = true;
    }

    Fragment.i r() {
        Bundle bundleQ;
        if (this.f1671c.f1425a <= -1 || (bundleQ = q()) == null) {
            return null;
        }
        return new Fragment.i(bundleQ);
    }

    u s() {
        u uVar = new u(this.f1671c);
        Fragment fragment = this.f1671c;
        if (fragment.f1425a <= -1 || uVar.m != null) {
            uVar.m = fragment.f1426b;
        } else {
            Bundle bundleQ = q();
            uVar.m = bundleQ;
            if (this.f1671c.i != null) {
                if (bundleQ == null) {
                    uVar.m = new Bundle();
                }
                uVar.m.putString("android:target_state", this.f1671c.i);
                int i = this.f1671c.j;
                if (i != 0) {
                    uVar.m.putInt("android:target_req_state", i);
                }
            }
        }
        return uVar;
    }

    void t() {
        if (this.f1671c.H == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f1671c.H.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f1671c.f1427c = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f1671c.f0.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f1671c.f1428d = bundle;
    }

    void u(int i) {
        this.e = i;
    }

    v(n nVar, w wVar, ClassLoader classLoader, k kVar, u uVar) {
        this.f1669a = nVar;
        this.f1670b = wVar;
        Fragment fragmentA = kVar.a(classLoader, uVar.f1661a);
        this.f1671c = fragmentA;
        Bundle bundle = uVar.j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentA.T8(uVar.j);
        fragmentA.f1429f = uVar.f1662b;
        fragmentA.n = uVar.f1663c;
        fragmentA.p = true;
        fragmentA.w = uVar.f1664d;
        fragmentA.x = uVar.e;
        fragmentA.f1438y = uVar.f1665f;
        fragmentA.B = uVar.f1666g;
        fragmentA.m = uVar.f1667h;
        fragmentA.A = uVar.i;
        fragmentA.f1439z = uVar.k;
        fragmentA.d0 = androidx.lifecycle.d.b.values()[uVar.f1668l];
        Bundle bundle2 = uVar.m;
        if (bundle2 != null) {
            fragmentA.f1426b = bundle2;
        } else {
            fragmentA.f1426b = new Bundle();
        }
        if (o.F0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    v(n nVar, w wVar, Fragment fragment, u uVar) {
        this.f1669a = nVar;
        this.f1670b = wVar;
        this.f1671c = fragment;
        fragment.f1427c = null;
        fragment.f1428d = null;
        fragment.f1436r = 0;
        fragment.f1435o = false;
        fragment.f1433l = false;
        Fragment fragment2 = fragment.f1431h;
        fragment.i = fragment2 != null ? fragment2.f1429f : null;
        fragment.f1431h = null;
        Bundle bundle = uVar.m;
        if (bundle != null) {
            fragment.f1426b = bundle;
        } else {
            fragment.f1426b = new Bundle();
        }
    }
}
