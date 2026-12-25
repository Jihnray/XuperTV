package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.R$id;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class o {
    private static boolean O = false;
    static boolean P = true;
    private androidx.activity.result.c<androidx.activity.result.f> A;
    private androidx.activity.result.c<String[]> B;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private ArrayList<androidx.fragment.app.a> I;
    private ArrayList<Boolean> J;
    private ArrayList<Fragment> K;
    private ArrayList<q> L;
    private r M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1611b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f1613d;
    private ArrayList<Fragment> e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f1615g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<n> f1617l;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.fragment.app.l<?> f1619r;
    private androidx.fragment.app.g s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Fragment f1620t;
    Fragment u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private androidx.activity.result.c<Intent> f1622z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<InterfaceC0026o> f1610a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f1612c = new w();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.fragment.app.m f1614f = new androidx.fragment.app.m(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.activity.b f1616h = new c(false);
    private final AtomicInteger i = new AtomicInteger();
    private final Map<String, Bundle> j = Collections.synchronizedMap(new HashMap());
    private final Map<String, Object> k = Collections.synchronizedMap(new HashMap());
    private Map<Fragment, HashSet<t.b>> m = Collections.synchronizedMap(new HashMap());
    private final y.g n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.fragment.app.n f1618o = new androidx.fragment.app.n(this);
    private final CopyOnWriteArrayList<s> p = new CopyOnWriteArrayList<>();
    int q = -1;
    private androidx.fragment.app.k v = null;
    private androidx.fragment.app.k w = new e();
    private j0 x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private j0 f1621y = new f();
    ArrayDeque<m> C = new ArrayDeque<>();
    private Runnable N = new g();

    class a implements androidx.activity.result.b<androidx.activity.result.a> {
        a() {
        }

        @Override // androidx.activity.result.b
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(androidx.activity.result.a aVar) {
            m mVarPollFirst = o.this.C.pollFirst();
            if (mVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = mVarPollFirst.f1637a;
            int i = mVarPollFirst.f1638b;
            Fragment fragmentI = o.this.f1612c.i(str);
            if (fragmentI != null) {
                fragmentI.E7(i, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    class b implements androidx.activity.result.b<Map<String, Boolean>> {
        b() {
        }

        @Override // androidx.activity.result.b
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(Map<String, Boolean> map) {
            int i;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((Boolean) arrayList.get(i2)).booleanValue()) {
                    i = 0;
                } else {
                    i = -1;
                }
                iArr[i2] = i;
            }
            m mVarPollFirst = o.this.C.pollFirst();
            if (mVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = mVarPollFirst.f1637a;
            int i3 = mVarPollFirst.f1638b;
            Fragment fragmentI = o.this.f1612c.i(str);
            if (fragmentI == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                return;
            }
            fragmentI.d8(i3, strArr, iArr);
        }
    }

    class c extends androidx.activity.b {
        c(boolean z2) {
            super(z2);
        }

        @Override // androidx.activity.b
        public void b() {
            o.this.B0();
        }
    }

    class d implements y.g {
        d() {
        }

        @Override // androidx.fragment.app.y.g
        public void b(Fragment fragment, t.b bVar) {
            o.this.f(fragment, bVar);
        }

        @Override // androidx.fragment.app.y.g
        public void a(Fragment fragment, t.b bVar) {
            if (!bVar.b()) {
                o.this.c1(fragment, bVar);
            }
        }
    }

    class e extends androidx.fragment.app.k {
        e() {
        }

        @Override // androidx.fragment.app.k
        public Fragment a(ClassLoader classLoader, String str) {
            return o.this.t0().b(o.this.t0().f(), str, null);
        }
    }

    class f implements j0 {
        f() {
        }

        @Override // androidx.fragment.app.j0
        public i0 a(ViewGroup viewGroup) {
            return new androidx.fragment.app.c(viewGroup);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.a0(true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f1632c;

        h(ViewGroup viewGroup, View view, Fragment fragment) {
            this.f1630a = viewGroup;
            this.f1631b = view;
            this.f1632c = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1630a.endViewTransition(this.f1631b);
            animator.removeListener(this);
            Fragment fragment = this.f1632c;
            View view = fragment.H;
            if (view == null || !fragment.f1439z) {
                return;
            }
            view.setVisibility(8);
        }
    }

    class i implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f1634a;

        i(Fragment fragment) {
            this.f1634a = fragment;
        }

        @Override // androidx.fragment.app.s
        public void a(o oVar, Fragment fragment) {
            this.f1634a.H7(fragment);
        }
    }

    class j implements androidx.activity.result.b<androidx.activity.result.a> {
        j() {
        }

        @Override // androidx.activity.result.b
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(androidx.activity.result.a aVar) {
            m mVarPollFirst = o.this.C.pollFirst();
            if (mVarPollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = mVarPollFirst.f1637a;
            int i = mVarPollFirst.f1638b;
            Fragment fragmentI = o.this.f1612c.i(str);
            if (fragmentI != null) {
                fragmentI.E7(i, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    static class k extends d.a<androidx.activity.result.f, androidx.activity.result.a> {
        @Override // d.a
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public Intent a(Context context, androidx.activity.result.f fVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = fVar.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    fVar = new androidx.activity.result.f.b(fVar.d()).b(null).c(fVar.c(), fVar.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", fVar);
            if (o.F0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // d.a
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public androidx.activity.result.a c(int i, Intent intent) {
            return new androidx.activity.result.a(i, intent);
        }

        k() {
        }
    }

    public static abstract class l {
        @Deprecated
        public void onFragmentActivityCreated(o oVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(o oVar, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(o oVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentDestroyed(o oVar, Fragment fragment) {
        }

        public void onFragmentDetached(o oVar, Fragment fragment) {
        }

        public void onFragmentPaused(o oVar, Fragment fragment) {
        }

        public void onFragmentPreAttached(o oVar, Fragment fragment, Context context) {
        }

        public void onFragmentPreCreated(o oVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentResumed(o oVar, Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(o oVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentStarted(o oVar, Fragment fragment) {
        }

        public void onFragmentStopped(o oVar, Fragment fragment) {
        }

        public void onFragmentViewCreated(o oVar, Fragment fragment, View view, Bundle bundle) {
        }

        public void onFragmentViewDestroyed(o oVar, Fragment fragment) {
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    static class m implements Parcelable {
        public static final Parcelable.Creator<m> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f1637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1638b;

        class a implements Parcelable.Creator<m> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public m createFromParcel(Parcel parcel) {
                return new m(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public m[] newArray(int i) {
                return new m[i];
            }
        }

        m(String str, int i) {
            this.f1637a = str;
            this.f1638b = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f1637a);
            parcel.writeInt(this.f1638b);
        }

        m(Parcel parcel) {
            this.f1637a = parcel.readString();
            this.f1638b = parcel.readInt();
        }
    }

    public interface n {
        void a();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$o, reason: collision with other inner class name */
    interface InterfaceC0026o {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    private class p implements InterfaceC0026o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f1639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f1641c;

        p(String str, int i, int i2) {
            this.f1639a = str;
            this.f1640b = i;
            this.f1641c = i2;
        }

        @Override // androidx.fragment.app.o.InterfaceC0026o
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = o.this.u;
            if (fragment == null || this.f1640b >= 0 || this.f1639a != null || !fragment.F6().W0()) {
                return o.this.Y0(arrayList, arrayList2, this.f1639a, this.f1640b, this.f1641c);
            }
            return false;
        }
    }

    static class q implements Fragment.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f1643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final androidx.fragment.app.a f1644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1645c;

        @Override // androidx.fragment.app.Fragment.h
        public void a() {
            this.f1645c++;
        }

        @Override // androidx.fragment.app.Fragment.h
        public void b() {
            int i = this.f1645c - 1;
            this.f1645c = i;
            if (i != 0) {
                return;
            }
            this.f1644b.f1461t.l1();
        }

        void c() {
            androidx.fragment.app.a aVar = this.f1644b;
            aVar.f1461t.t(aVar, this.f1643a, false, false);
        }

        void d() {
            boolean z2 = this.f1645c > 0;
            for (Fragment fragment : this.f1644b.f1461t.s0()) {
                fragment.Z8(null);
                if (z2 && fragment.w7()) {
                    fragment.i9();
                }
            }
            androidx.fragment.app.a aVar = this.f1644b;
            aVar.f1461t.t(aVar, this.f1643a, !z2, true);
        }

        public boolean e() {
            return this.f1645c == 0;
        }

        q(androidx.fragment.app.a aVar, boolean z2) {
            this.f1643a = z2;
            this.f1644b = aVar;
        }
    }

    private void S(int i2) {
        try {
            this.f1611b = true;
            this.f1612c.d(i2);
            P0(i2, false);
            if (P) {
                Iterator<i0> it = r().iterator();
                while (it.hasNext()) {
                    it.next().j();
                }
            }
            this.f1611b = false;
            a0(true);
        } catch (Throwable th) {
            this.f1611b = false;
            throw th;
        }
    }

    private boolean X0(String str, int i2, int i3) {
        a0(false);
        Z(true);
        Fragment fragment = this.u;
        if (fragment != null && i2 < 0 && str == null && fragment.F6().W0()) {
            return true;
        }
        boolean zY0 = Y0(this.I, this.J, str, i2, i3);
        if (zY0) {
            this.f1611b = true;
            try {
                e1(this.I, this.J);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        u1();
        V();
        this.f1612c.b();
        return zY0;
    }

    static int i1(int i2) {
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 != 4099) {
            return i2 != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    private void q() {
        this.f1611b = false;
        this.J.clear();
        this.I.clear();
    }

    void B0() {
        a0(true);
        if (this.f1616h.c()) {
            W0();
        } else {
            this.f1615g.c();
        }
    }

    void C() {
        this.E = false;
        this.F = false;
        this.M.n(false);
        S(1);
    }

    void C0(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.f1439z) {
            return;
        }
        fragment.f1439z = true;
        fragment.W = true ^ fragment.W;
        p1(fragment);
    }

    void E() {
        this.G = true;
        a0(true);
        X();
        S(-1);
        this.f1619r = null;
        this.s = null;
        this.f1620t = null;
        if (this.f1615g != null) {
            this.f1616h.d();
            this.f1615g = null;
        }
        androidx.activity.result.c<Intent> cVar = this.f1622z;
        if (cVar != null) {
            cVar.c();
            this.A.c();
            this.B.c();
        }
    }

    void F() {
        S(1);
    }

    boolean I0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        o oVar = fragment.s;
        return fragment.equals(oVar.x0()) && I0(oVar.f1620t);
    }

    void M() {
        S(5);
    }

    void Q() {
        this.E = false;
        this.F = false;
        this.M.n(false);
        S(7);
    }

    void R() {
        this.E = false;
        this.F = false;
        this.M.n(false);
        S(5);
    }

    void T() {
        this.F = true;
        this.M.n(true);
        S(4);
    }

    void U() {
        S(2);
    }

    public boolean W0() {
        return X0(null, -1, 0);
    }

    void d1(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f1436r);
        }
        boolean z2 = !fragment.u7();
        if (!fragment.A || z2) {
            this.f1612c.s(fragment);
            if (G0(fragment)) {
                this.D = true;
            }
            fragment.m = true;
            p1(fragment);
        }
    }

    v g(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        v vVarV = v(fragment);
        fragment.s = this;
        this.f1612c.p(vVarV);
        if (!fragment.A) {
            this.f1612c.a(fragment);
            fragment.m = false;
            if (fragment.H == null) {
                fragment.W = false;
            }
            if (G0(fragment)) {
                this.D = true;
            }
        }
        return vVarV;
    }

    void l(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.A) {
            fragment.A = false;
            if (fragment.f1433l) {
                return;
            }
            this.f1612c.a(fragment);
            if (F0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (G0(fragment)) {
                this.D = true;
            }
        }
    }

    void q1(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.f1439z) {
            fragment.f1439z = false;
            fragment.W = !fragment.W;
        }
    }

    void x(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.A) {
            return;
        }
        fragment.A = true;
        if (fragment.f1433l) {
            if (F0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f1612c.s(fragment);
            if (G0(fragment)) {
                this.D = true;
            }
            p1(fragment);
        }
    }

    void y() {
        this.E = false;
        this.F = false;
        this.M.n(false);
        S(4);
    }

    void z() {
        this.E = false;
        this.F = false;
        this.M.n(false);
        S(0);
    }

    static boolean F0(int i2) {
        return O || Log.isLoggable("FragmentManager", i2);
    }

    private boolean G0(Fragment fragment) {
        return (fragment.D && fragment.E) || fragment.u.o();
    }

    private void L(Fragment fragment) {
        if (fragment == null || !fragment.equals(f0(fragment.f1429f))) {
            return;
        }
        fragment.C8();
    }

    private void V() {
        if (this.H) {
            this.H = false;
            r1();
        }
    }

    private void X() {
        if (P) {
            Iterator<i0> it = r().iterator();
            while (it.hasNext()) {
                it.next().j();
            }
        } else {
            if (this.m.isEmpty()) {
                return;
            }
            for (Fragment fragment : this.m.keySet()) {
                n(fragment);
                Q0(fragment);
            }
        }
    }

    private void Z(boolean z2) {
        if (this.f1611b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1619r == null) {
            if (!this.G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1619r.g().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2) {
            p();
        }
        if (this.I == null) {
            this.I = new ArrayList<>();
            this.J = new ArrayList<>();
        }
        this.f1611b = true;
        try {
            e0(null, null);
        } finally {
            this.f1611b = false;
        }
    }

    private int Z0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3, l.b<Fragment> bVar) {
        int i4 = i3;
        for (int i5 = i3 - 1; i5 >= i2; i5--) {
            androidx.fragment.app.a aVar = arrayList.get(i5);
            boolean zBooleanValue = arrayList2.get(i5).booleanValue();
            if (aVar.G() && !aVar.E(arrayList, i5 + 1, i3)) {
                if (this.L == null) {
                    this.L = new ArrayList<>();
                }
                q qVar = new q(aVar, zBooleanValue);
                this.L.add(qVar);
                aVar.I(qVar);
                if (zBooleanValue) {
                    aVar.z();
                } else {
                    aVar.A(false);
                }
                i4--;
                if (i5 != i4) {
                    arrayList.remove(i5);
                    arrayList.add(i4, aVar);
                }
                d(bVar);
            }
        }
        return i4;
    }

    private static void c0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        while (i2 < i3) {
            androidx.fragment.app.a aVar = arrayList.get(i2);
            if (arrayList2.get(i2).booleanValue()) {
                aVar.v(-1);
                aVar.A(i2 == i3 + (-1));
            } else {
                aVar.v(1);
                aVar.z();
            }
            i2++;
        }
    }

    private void d(l.b<Fragment> bVar) {
        int i2 = this.q;
        if (i2 < 1) {
            return;
        }
        int iMin = Math.min(i2, 5);
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment.f1425a < iMin) {
                R0(fragment, iMin);
                if (fragment.H != null && !fragment.f1439z && fragment.V) {
                    bVar.add(fragment);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    private void d0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ?? r1;
        int i4;
        int i5;
        int iZ0;
        boolean z2;
        boolean z3 = arrayList.get(i2).f1688r;
        ArrayList<Fragment> arrayList3 = this.K;
        if (arrayList3 == null) {
            this.K = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.K.addAll(this.f1612c.n());
        Fragment fragmentX0 = x0();
        boolean z5 = false;
        for (int i6 = i2; i6 < i3; i6++) {
            androidx.fragment.app.a aVar = arrayList.get(i6);
            fragmentX0 = !arrayList2.get(i6).booleanValue() ? aVar.B(this.K, fragmentX0) : aVar.J(this.K, fragmentX0);
            z5 = z5 || aVar.i;
        }
        this.K.clear();
        if (z3 || this.q < 1) {
            r1 = 1;
        } else if (P) {
            for (int i7 = i2; i7 < i3; i7++) {
                Iterator<x.a> it = arrayList.get(i7).f1681c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f1690b;
                    if (fragment != null && fragment.s != null) {
                        this.f1612c.p(v(fragment));
                    }
                }
            }
            r1 = 1;
        } else {
            r1 = 1;
            y.B(this.f1619r.f(), this.s, arrayList, arrayList2, i2, i3, false, this.n);
        }
        c0(arrayList, arrayList2, i2, i3);
        if (P) {
            boolean zBooleanValue = arrayList2.get(i3 - 1).booleanValue();
            for (int i8 = i2; i8 < i3; i8++) {
                androidx.fragment.app.a aVar2 = arrayList.get(i8);
                if (zBooleanValue) {
                    for (int size = aVar2.f1681c.size() - r1; size >= 0; size--) {
                        Fragment fragment2 = aVar2.f1681c.get(size).f1690b;
                        if (fragment2 != null) {
                            v(fragment2).m();
                        }
                    }
                } else {
                    Iterator<x.a> it2 = aVar2.f1681c.iterator();
                    while (it2.hasNext()) {
                        Fragment fragment3 = it2.next().f1690b;
                        if (fragment3 != null) {
                            v(fragment3).m();
                        }
                    }
                }
            }
            P0(this.q, r1);
            for (i0 i0Var : s(arrayList, i2, i3)) {
                i0Var.r(zBooleanValue);
                i0Var.p();
                i0Var.g();
            }
            i4 = i3;
            arrayList2 = arrayList2;
        } else {
            if (z3) {
                l.b bVar = new l.b();
                d(bVar);
                i5 = 1;
                i4 = i3;
                iZ0 = Z0(arrayList, arrayList2, i2, i3, bVar);
                N0(bVar);
            } else {
                i4 = i3;
                i5 = 1;
                iZ0 = i4;
            }
            if (iZ0 == i2 || !z3) {
                arrayList2 = arrayList2;
                i4 = i4;
            } else {
                if (this.q >= i5) {
                    z2 = true;
                    y.B(this.f1619r.f(), this.s, arrayList, arrayList2, i2, iZ0, true, this.n);
                } else {
                    z2 = true;
                }
                P0(this.q, z2);
            }
        }
        for (int i9 = i2; i9 < i4; i9++) {
            androidx.fragment.app.a aVar3 = arrayList.get(i9);
            if (arrayList2.get(i9).booleanValue() && aVar3.v >= 0) {
                aVar3.v = -1;
            }
            aVar3.H();
        }
        if (z5) {
            g1();
        }
    }

    private void e0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<q> arrayList3 = this.L;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            q qVar = this.L.get(i2);
            if (arrayList != null && !qVar.f1643a && (iIndexOf2 = arrayList.indexOf(qVar.f1644b)) != -1 && arrayList2 != null && arrayList2.get(iIndexOf2).booleanValue()) {
                this.L.remove(i2);
                i2--;
                size--;
                qVar.c();
            } else if (qVar.e() || (arrayList != null && qVar.f1644b.E(arrayList, 0, arrayList.size()))) {
                this.L.remove(i2);
                i2--;
                size--;
                if (arrayList == null || qVar.f1643a || (iIndexOf = arrayList.indexOf(qVar.f1644b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                    qVar.d();
                } else {
                    qVar.c();
                }
            }
            i2++;
        }
    }

    private void g1() {
        if (this.f1617l != null) {
            for (int i2 = 0; i2 < this.f1617l.size(); i2++) {
                this.f1617l.get(i2).a();
            }
        }
    }

    private void j0() {
        if (P) {
            Iterator<i0> it = r().iterator();
            while (it.hasNext()) {
                it.next().k();
            }
        } else if (this.L != null) {
            while (!this.L.isEmpty()) {
                this.L.remove(0).d();
            }
        }
    }

    private boolean k0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f1610a) {
            if (this.f1610a.isEmpty()) {
                return false;
            }
            int size = this.f1610a.size();
            boolean zA = false;
            for (int i2 = 0; i2 < size; i2++) {
                zA |= this.f1610a.get(i2).a(arrayList, arrayList2);
            }
            this.f1610a.clear();
            this.f1619r.g().removeCallbacks(this.N);
            return zA;
        }
    }

    private r m0(Fragment fragment) {
        return this.M.h(fragment);
    }

    private void n(Fragment fragment) {
        HashSet<t.b> hashSet = this.m.get(fragment);
        if (hashSet != null) {
            Iterator<t.b> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            w(fragment);
            this.m.remove(fragment);
        }
    }

    private ViewGroup p0(Fragment fragment) {
        ViewGroup viewGroup = fragment.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.x > 0 && this.s.d()) {
            View viewC = this.s.c(fragment.x);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    private Set<i0> r() {
        HashSet hashSet = new HashSet();
        Iterator<v> it = this.f1612c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().k().G;
            if (viewGroup != null) {
                hashSet.add(i0.o(viewGroup, y0()));
            }
        }
        return hashSet;
    }

    private void r1() {
        Iterator<v> it = this.f1612c.k().iterator();
        while (it.hasNext()) {
            U0(it.next());
        }
    }

    private Set<i0> s(ArrayList<androidx.fragment.app.a> arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            Iterator<x.a> it = arrayList.get(i2).f1681c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f1690b;
                if (fragment != null && (viewGroup = fragment.G) != null) {
                    hashSet.add(i0.n(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    private void u(Fragment fragment) {
        Animator animator;
        if (fragment.H != null) {
            androidx.fragment.app.f.d dVarC = androidx.fragment.app.f.c(this.f1619r.f(), fragment, !fragment.f1439z, fragment.V6());
            if (dVarC == null || (animator = dVarC.f1545b) == null) {
                if (dVarC != null) {
                    fragment.H.startAnimation(dVarC.f1544a);
                    dVarC.f1544a.start();
                }
                fragment.H.setVisibility((!fragment.f1439z || fragment.t7()) ? 0 : 8);
                if (fragment.t7()) {
                    fragment.V8(false);
                }
            } else {
                animator.setTarget(fragment.H);
                if (!fragment.f1439z) {
                    fragment.H.setVisibility(0);
                } else if (fragment.t7()) {
                    fragment.V8(false);
                } else {
                    ViewGroup viewGroup = fragment.G;
                    View view = fragment.H;
                    viewGroup.startViewTransition(view);
                    dVarC.f1545b.addListener(new h(viewGroup, view, fragment));
                }
                dVarC.f1545b.start();
            }
        }
        D0(fragment);
        fragment.W = false;
        fragment.T7(fragment.f1439z);
    }

    private void u1() {
        synchronized (this.f1610a) {
            if (this.f1610a.isEmpty()) {
                this.f1616h.f(l0() > 0 && I0(this.f1620t));
            } else {
                this.f1616h.f(true);
            }
        }
    }

    static Fragment z0(View view) {
        Object tag = view.getTag(R$id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    void A(Configuration configuration) {
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null) {
                fragment.m8(configuration);
            }
        }
    }

    androidx.lifecycle.v A0(Fragment fragment) {
        return this.M.k(fragment);
    }

    boolean B(MenuItem menuItem) {
        if (this.q < 1) {
            return false;
        }
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null && fragment.n8(menuItem)) {
                return true;
            }
        }
        return false;
    }

    boolean D(Menu menu, MenuInflater menuInflater) {
        if (this.q < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z2 = false;
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null && H0(fragment) && fragment.p8(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z2 = true;
            }
        }
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                Fragment fragment2 = this.e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.P7();
                }
            }
        }
        this.e = arrayList;
        return z2;
    }

    void D0(Fragment fragment) {
        if (fragment.f1433l && G0(fragment)) {
            this.D = true;
        }
    }

    public boolean E0() {
        return this.G;
    }

    void G() {
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null) {
                fragment.v8();
            }
        }
    }

    void H(boolean z2) {
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null) {
                fragment.w8(z2);
            }
        }
    }

    boolean H0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.v7();
    }

    void I(Fragment fragment) {
        Iterator<s> it = this.p.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    boolean J(MenuItem menuItem) {
        if (this.q < 1) {
            return false;
        }
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null && fragment.x8(menuItem)) {
                return true;
            }
        }
        return false;
    }

    boolean J0(int i2) {
        return this.q >= i2;
    }

    void K(Menu menu) {
        if (this.q < 1) {
            return;
        }
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null) {
                fragment.y8(menu);
            }
        }
    }

    public boolean K0() {
        return this.E || this.F;
    }

    void L0(Fragment fragment, String[] strArr, int i2) {
        if (this.B == null) {
            this.f1619r.k(fragment, strArr, i2);
            return;
        }
        this.C.addLast(new m(fragment.f1429f, i2));
        this.B.a(strArr);
    }

    void M0(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (this.f1622z == null) {
            this.f1619r.n(fragment, intent, i2, bundle);
            return;
        }
        this.C.addLast(new m(fragment.f1429f, i2));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f1622z.a(intent);
    }

    void N(boolean z2) {
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null) {
                fragment.A8(z2);
            }
        }
    }

    boolean O(Menu menu) {
        boolean z2 = false;
        if (this.q < 1) {
            return false;
        }
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null && H0(fragment) && fragment.B8(menu)) {
                z2 = true;
            }
        }
        return z2;
    }

    void O0(Fragment fragment) {
        if (!this.f1612c.c(fragment.f1429f)) {
            if (F0(3)) {
                Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.q + "since it is not added to " + this);
                return;
            }
            return;
        }
        Q0(fragment);
        View view = fragment.H;
        if (view != null && fragment.V && fragment.G != null) {
            float f2 = fragment.X;
            if (f2 > 0.0f) {
                view.setAlpha(f2);
            }
            fragment.X = 0.0f;
            fragment.V = false;
            androidx.fragment.app.f.d dVarC = androidx.fragment.app.f.c(this.f1619r.f(), fragment, true, fragment.V6());
            if (dVarC != null) {
                Animation animation = dVarC.f1544a;
                if (animation != null) {
                    fragment.H.startAnimation(animation);
                } else {
                    dVarC.f1545b.setTarget(fragment.H);
                    dVarC.f1545b.start();
                }
            }
        }
        if (fragment.W) {
            u(fragment);
        }
    }

    void P0(int i2, boolean z2) {
        androidx.fragment.app.l<?> lVar;
        if (this.f1619r == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i2 != this.q) {
            this.q = i2;
            if (P) {
                this.f1612c.r();
            } else {
                Iterator<Fragment> it = this.f1612c.n().iterator();
                while (it.hasNext()) {
                    O0(it.next());
                }
                for (v vVar : this.f1612c.k()) {
                    Fragment fragmentK = vVar.k();
                    if (!fragmentK.V) {
                        O0(fragmentK);
                    }
                    if (fragmentK.m && !fragmentK.u7()) {
                        this.f1612c.q(vVar);
                    }
                }
            }
            r1();
            if (this.D && (lVar = this.f1619r) != null && this.q == 7) {
                lVar.o();
                this.D = false;
            }
        }
    }

    void Q0(Fragment fragment) {
        R0(fragment, this.q);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0166 */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 */
    /* JADX WARN: Code duplicated, block: B:33:0x0069 */
    /* JADX WARN: Code duplicated, block: B:35:0x006e */
    /* JADX WARN: Code duplicated, block: B:37:0x0073 */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 */
    /* JADX WARN: Code duplicated, block: B:98:0x0163 */
    void R0(Fragment fragment, int i2) {
        ViewGroup viewGroup;
        v vVarM = this.f1612c.m(fragment.f1429f);
        int i3 = 1;
        if (vVarM == null) {
            vVarM = new v(this.f1618o, this.f1612c, fragment);
            vVarM.u(1);
        }
        if (fragment.n && fragment.f1435o && fragment.f1425a == 2) {
            i2 = Math.max(i2, 2);
        }
        int iMin = Math.min(i2, vVarM.d());
        int i4 = fragment.f1425a;
        if (i4 <= iMin) {
            if (i4 < iMin && !this.m.isEmpty()) {
                n(fragment);
            }
            int i5 = fragment.f1425a;
            if (i5 != -1) {
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                }
                            }
                            if (iMin > 5) {
                                vVarM.p();
                            }
                        }
                        if (iMin > 4) {
                            vVarM.v();
                        }
                        if (iMin > 5) {
                            vVarM.p();
                        }
                    }
                    if (iMin > 2) {
                        vVarM.a();
                    }
                    if (iMin > 4) {
                        vVarM.v();
                    }
                    if (iMin > 5) {
                        vVarM.p();
                    }
                }
                if (iMin > -1) {
                    vVarM.j();
                }
                if (iMin > 1) {
                    vVarM.f();
                }
                if (iMin > 2) {
                    vVarM.a();
                }
                if (iMin > 4) {
                    vVarM.v();
                }
                if (iMin > 5) {
                    vVarM.p();
                }
            } else if (iMin > -1) {
                vVarM.c();
            }
            if (iMin > 0) {
                vVarM.e();
            }
            if (iMin > -1) {
                vVarM.j();
            }
            if (iMin > 1) {
                vVarM.f();
            }
            if (iMin > 2) {
                vVarM.a();
            }
            if (iMin > 4) {
                vVarM.v();
            }
            if (iMin > 5) {
                vVarM.p();
            }
        } else if (i4 > iMin) {
            if (i4 == 0) {
                i3 = iMin;
                if (i3 < 0) {
                    vVarM.i();
                }
                iMin = i3;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 4) {
                            if (i4 != 5) {
                                if (i4 == 7) {
                                    if (iMin < 7) {
                                        vVarM.n();
                                    }
                                }
                            }
                            if (iMin < 5) {
                                vVarM.w();
                            }
                        }
                        if (iMin < 4) {
                            if (F0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.H != null && this.f1619r.l(fragment) && fragment.f1427c == null) {
                                vVarM.t();
                            }
                        }
                    }
                    if (iMin < 2) {
                        View view = fragment.H;
                        if (view != null && (viewGroup = fragment.G) != null) {
                            viewGroup.endViewTransition(view);
                            fragment.H.clearAnimation();
                            if (!fragment.y7()) {
                                androidx.fragment.app.f.d dVarC = (this.q <= -1 || this.G || fragment.H.getVisibility() != 0 || fragment.X < 0.0f) ? null : androidx.fragment.app.f.c(this.f1619r.f(), fragment, false, fragment.V6());
                                fragment.X = 0.0f;
                                ViewGroup viewGroup2 = fragment.G;
                                View view2 = fragment.H;
                                if (dVarC != null) {
                                    androidx.fragment.app.f.a(fragment, dVarC, this.n);
                                }
                                viewGroup2.removeView(view2);
                                if (F0(2)) {
                                    Log.v("FragmentManager", "Removing view " + view2 + " for fragment " + fragment + " from container " + viewGroup2);
                                }
                                if (viewGroup2 != fragment.G) {
                                    return;
                                }
                            }
                        }
                        if (this.m.get(fragment) == null) {
                            vVarM.h();
                        }
                    }
                }
                if (iMin >= 1) {
                    i3 = iMin;
                } else if (this.m.get(fragment) == null) {
                    vVarM.g();
                    i3 = iMin;
                }
                if (i3 < 0) {
                    vVarM.i();
                }
                iMin = i3;
            }
        }
        if (fragment.f1425a != iMin) {
            if (F0(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + iMin + " found " + fragment.f1425a);
            }
            fragment.f1425a = iMin;
        }
    }

    void S0() {
        if (this.f1619r == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.M.n(false);
        for (Fragment fragment : this.f1612c.n()) {
            if (fragment != null) {
                fragment.C7();
            }
        }
    }

    void T0(androidx.fragment.app.i iVar) {
        View view;
        for (v vVar : this.f1612c.k()) {
            Fragment fragmentK = vVar.k();
            if (fragmentK.x == iVar.getId() && (view = fragmentK.H) != null && view.getParent() == null) {
                fragmentK.G = iVar;
                vVar.b();
            }
        }
    }

    public void V0(int i2, int i3) {
        if (i2 >= 0) {
            Y(new p(null, i2, i3), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    public void W(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f1612c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment = this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f1613d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                androidx.fragment.app.a aVar = this.f1613d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.x(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.f1610a) {
            int size3 = this.f1610a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size3; i4++) {
                    InterfaceC0026o interfaceC0026o = this.f1610a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(interfaceC0026o);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1619r);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.s);
        if (this.f1620t != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1620t);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.q);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    void Y(InterfaceC0026o interfaceC0026o, boolean z2) {
        if (!z2) {
            if (this.f1619r == null) {
                if (!this.G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            p();
        }
        synchronized (this.f1610a) {
            if (this.f1619r == null) {
                if (!z2) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f1610a.add(interfaceC0026o);
                l1();
            }
        }
    }

    boolean Y0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        int i4;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1613d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i2 < 0 && (i3 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1613d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i2 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f1613d.get(size2);
                    if ((str != null && str.equals(aVar.C())) || (i2 >= 0 && i2 == aVar.v)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i3 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f1613d.get(size2);
                        if (str == null || !str.equals(aVar2.C())) {
                            if (i2 < 0 || i2 != aVar2.v) {
                                break;
                            }
                        }
                    }
                }
                i4 = size2;
            } else {
                i4 = -1;
            }
            if (i4 == this.f1613d.size() - 1) {
                return false;
            }
            for (int size3 = this.f1613d.size() - 1; size3 > i4; size3--) {
                arrayList.add(this.f1613d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public void a1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.s != this) {
            s1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.f1429f);
    }

    void b0(InterfaceC0026o interfaceC0026o, boolean z2) {
        if (z2 && (this.f1619r == null || this.G)) {
            return;
        }
        Z(z2);
        if (interfaceC0026o.a(this.I, this.J)) {
            this.f1611b = true;
            try {
                e1(this.I, this.J);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        u1();
        V();
        this.f1612c.b();
    }

    public void b1(l lVar, boolean z2) {
        this.f1618o.o(lVar, z2);
    }

    void c1(Fragment fragment, t.b bVar) {
        HashSet<t.b> hashSet = this.m.get(fragment);
        if (hashSet != null && hashSet.remove(bVar) && hashSet.isEmpty()) {
            this.m.remove(fragment);
            if (fragment.f1425a < 5) {
                w(fragment);
                Q0(fragment);
            }
        }
    }

    void e(androidx.fragment.app.a aVar) {
        if (this.f1613d == null) {
            this.f1613d = new ArrayList<>();
        }
        this.f1613d.add(aVar);
    }

    void f(Fragment fragment, t.b bVar) {
        if (this.m.get(fragment) == null) {
            this.m.put(fragment, new HashSet<>());
        }
        this.m.get(fragment).add(bVar);
    }

    Fragment f0(String str) {
        return this.f1612c.f(str);
    }

    void f1(Fragment fragment) {
        this.M.m(fragment);
    }

    public Fragment g0(int i2) {
        return this.f1612c.g(i2);
    }

    public void h(s sVar) {
        this.p.add(sVar);
    }

    public Fragment h0(String str) {
        return this.f1612c.h(str);
    }

    void h1(Parcelable parcelable) {
        v vVar;
        if (parcelable == null) {
            return;
        }
        androidx.fragment.app.q qVar = (androidx.fragment.app.q) parcelable;
        if (qVar.f1646a == null) {
            return;
        }
        this.f1612c.t();
        for (u uVar : qVar.f1646a) {
            if (uVar != null) {
                Fragment fragmentG = this.M.g(uVar.f1662b);
                if (fragmentG != null) {
                    if (F0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentG);
                    }
                    vVar = new v(this.f1618o, this.f1612c, fragmentG, uVar);
                } else {
                    vVar = new v(this.f1618o, this.f1612c, this.f1619r.f().getClassLoader(), q0(), uVar);
                }
                Fragment fragmentK = vVar.k();
                fragmentK.s = this;
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.f1429f + "): " + fragmentK);
                }
                vVar.o(this.f1619r.f().getClassLoader());
                this.f1612c.p(vVar);
                vVar.u(this.q);
            }
        }
        for (Fragment fragment : this.M.j()) {
            if (!this.f1612c.c(fragment.f1429f)) {
                if (F0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + qVar.f1646a);
                }
                this.M.m(fragment);
                fragment.s = this;
                v vVar2 = new v(this.f1618o, this.f1612c, fragment);
                vVar2.u(1);
                vVar2.m();
                fragment.m = true;
                vVar2.m();
            }
        }
        this.f1612c.u(qVar.f1647b);
        if (qVar.f1648c != null) {
            this.f1613d = new ArrayList<>(qVar.f1648c.length);
            int i2 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = qVar.f1648c;
                if (i2 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarA = bVarArr[i2].a(this);
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i2 + " (index " + aVarA.v + "): " + aVarA);
                    PrintWriter printWriter = new PrintWriter(new h0("FragmentManager"));
                    aVarA.y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1613d.add(aVarA);
                i2++;
            }
        } else {
            this.f1613d = null;
        }
        this.i.set(qVar.f1649d);
        String str = qVar.e;
        if (str != null) {
            Fragment fragmentF0 = f0(str);
            this.u = fragmentF0;
            L(fragmentF0);
        }
        ArrayList<String> arrayList = qVar.f1650f;
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Bundle bundle = qVar.f1651g.get(i3);
                bundle.setClassLoader(this.f1619r.f().getClassLoader());
                this.j.put(arrayList.get(i3), bundle);
            }
        }
        this.C = new ArrayDeque<>(qVar.f1652h);
    }

    void i(Fragment fragment) {
        this.M.e(fragment);
    }

    Fragment i0(String str) {
        return this.f1612c.i(str);
    }

    int j() {
        return this.i.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    void k(androidx.fragment.app.l<?> lVar, androidx.fragment.app.g gVar, Fragment fragment) {
        String str;
        if (this.f1619r != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1619r = lVar;
        this.s = gVar;
        this.f1620t = fragment;
        if (fragment != null) {
            h(new i(fragment));
        } else if (lVar instanceof s) {
            h((s) lVar);
        }
        if (this.f1620t != null) {
            u1();
        }
        if (lVar instanceof androidx.activity.c) {
            androidx.activity.c cVar = (androidx.activity.c) lVar;
            OnBackPressedDispatcher onBackPressedDispatcherZ0 = cVar.z0();
            this.f1615g = onBackPressedDispatcherZ0;
            androidx.lifecycle.i iVar = cVar;
            if (fragment != null) {
                iVar = fragment;
            }
            onBackPressedDispatcherZ0.a(iVar, this.f1616h);
        }
        if (fragment != null) {
            this.M = fragment.s.m0(fragment);
        } else if (lVar instanceof androidx.lifecycle.w) {
            this.M = r.i(((androidx.lifecycle.w) lVar).c3());
        } else {
            this.M = new r(false);
        }
        this.M.n(K0());
        this.f1612c.x(this.M);
        Object obj = this.f1619r;
        if (obj instanceof androidx.activity.result.e) {
            androidx.activity.result.d dVarF1 = ((androidx.activity.result.e) obj).F1();
            if (fragment != null) {
                str = fragment.f1429f + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f1622z = dVarF1.i(str2 + "StartActivityForResult", new d.c(), new j());
            this.A = dVarF1.i(str2 + "StartIntentSenderForResult", new k(), new a());
            this.B = dVarF1.i(str2 + "RequestPermissions", new d.b(), new b());
        }
    }

    public Fragment.i k1(Fragment fragment) {
        v vVarM = this.f1612c.m(fragment.f1429f);
        if (vVarM == null || !vVarM.k().equals(fragment)) {
            s1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return vVarM.r();
    }

    public int l0() {
        ArrayList<androidx.fragment.app.a> arrayList = this.f1613d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    void l1() {
        synchronized (this.f1610a) {
            ArrayList<q> arrayList = this.L;
            boolean z2 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z3 = this.f1610a.size() == 1;
            if (z2 || z3) {
                this.f1619r.g().removeCallbacks(this.N);
                this.f1619r.g().post(this.N);
                u1();
            }
        }
    }

    public x m() {
        return new androidx.fragment.app.a(this);
    }

    androidx.fragment.app.g n0() {
        return this.s;
    }

    void n1(Fragment fragment, androidx.lifecycle.d.b bVar) {
        if (fragment.equals(f0(fragment.f1429f)) && (fragment.f1437t == null || fragment.s == this)) {
            fragment.d0 = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    boolean o() {
        boolean zG0 = false;
        for (Fragment fragment : this.f1612c.l()) {
            if (fragment != null) {
                zG0 = G0(fragment);
            }
            if (zG0) {
                return true;
            }
        }
        return false;
    }

    void o1(Fragment fragment) {
        if (fragment == null || (fragment.equals(f0(fragment.f1429f)) && (fragment.f1437t == null || fragment.s == this))) {
            Fragment fragment2 = this.u;
            this.u = fragment;
            L(fragment2);
            L(this.u);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public androidx.fragment.app.k q0() {
        androidx.fragment.app.k kVar = this.v;
        if (kVar != null) {
            return kVar;
        }
        Fragment fragment = this.f1620t;
        return fragment != null ? fragment.s.q0() : this.w;
    }

    w r0() {
        return this.f1612c;
    }

    public List<Fragment> s0() {
        return this.f1612c.n();
    }

    void t(androidx.fragment.app.a aVar, boolean z2, boolean z3, boolean z5) {
        if (z2) {
            aVar.A(z5);
        } else {
            aVar.z();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z2));
        if (z3 && this.q >= 1) {
            y.B(this.f1619r.f(), this.s, arrayList, arrayList2, 0, 1, true, this.n);
        }
        if (z5) {
            P0(this.q, true);
        }
        for (Fragment fragment : this.f1612c.l()) {
            if (fragment != null && fragment.H != null && fragment.V && aVar.D(fragment.x)) {
                float f2 = fragment.X;
                if (f2 > 0.0f) {
                    fragment.H.setAlpha(f2);
                }
                if (z5) {
                    fragment.X = 0.0f;
                } else {
                    fragment.X = -1.0f;
                    fragment.V = false;
                }
            }
        }
    }

    androidx.fragment.app.l<?> t0() {
        return this.f1619r;
    }

    public void t1(l lVar) {
        this.f1618o.p(lVar);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f1620t;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1620t)));
            sb.append("}");
        } else {
            androidx.fragment.app.l<?> lVar = this.f1619r;
            if (lVar != null) {
                sb.append(lVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f1619r)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    LayoutInflater.Factory2 u0() {
        return this.f1614f;
    }

    v v(Fragment fragment) {
        v vVarM = this.f1612c.m(fragment.f1429f);
        if (vVarM != null) {
            return vVarM;
        }
        v vVar = new v(this.f1618o, this.f1612c, fragment);
        vVar.o(this.f1619r.f().getClassLoader());
        vVar.u(this.q);
        return vVar;
    }

    androidx.fragment.app.n v0() {
        return this.f1618o;
    }

    Fragment w0() {
        return this.f1620t;
    }

    public Fragment x0() {
        return this.u;
    }

    j0 y0() {
        j0 j0Var = this.x;
        if (j0Var != null) {
            return j0Var;
        }
        Fragment fragment = this.f1620t;
        return fragment != null ? fragment.s.y0() : this.f1621y;
    }

    private void N0(l.b<Fragment> bVar) {
        int size = bVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = (Fragment) bVar.o(i2);
            if (!fragment.f1433l) {
                View viewM8 = fragment.M8();
                fragment.X = viewM8.getAlpha();
                viewM8.setAlpha(0.0f);
            }
        }
    }

    private void e1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == arrayList2.size()) {
            e0(arrayList, arrayList2);
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                if (!arrayList.get(i2).f1688r) {
                    if (i3 != i2) {
                        d0(arrayList, arrayList2, i3, i2);
                    }
                    i3 = i2 + 1;
                    if (arrayList2.get(i2).booleanValue()) {
                        while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).f1688r) {
                            i3++;
                        }
                    }
                    d0(arrayList, arrayList2, i2, i3);
                    i2 = i3 - 1;
                }
                i2++;
            }
            if (i3 != size) {
                d0(arrayList, arrayList2, i3, size);
                return;
            }
            return;
        }
        throw new IllegalStateException("Internal error with the back stack records");
    }

    private void p() {
        if (!K0()) {
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void p1(Fragment fragment) {
        ViewGroup viewGroupP0 = p0(fragment);
        if (viewGroupP0 != null && fragment.H6() + fragment.K6() + fragment.W6() + fragment.X6() > 0) {
            int i2 = R$id.visible_removing_fragment_view_tag;
            if (viewGroupP0.getTag(i2) == null) {
                viewGroupP0.setTag(i2, fragment);
            }
            ((Fragment) viewGroupP0.getTag(i2)).a9(fragment.V6());
        }
    }

    private void s1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new h0("FragmentManager"));
        androidx.fragment.app.l<?> lVar = this.f1619r;
        if (lVar != null) {
            try {
                lVar.h("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            W("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    private void w(Fragment fragment) {
        fragment.s8();
        this.f1618o.n(fragment, false);
        fragment.G = null;
        fragment.H = null;
        fragment.f0 = null;
        fragment.g0.i(null);
        fragment.f1435o = false;
    }

    void P() {
        u1();
        L(this.u);
    }

    void U0(v vVar) {
        Fragment fragmentK = vVar.k();
        if (fragmentK.I) {
            if (this.f1611b) {
                this.H = true;
                return;
            }
            fragmentK.I = false;
            if (P) {
                vVar.m();
            } else {
                Q0(fragmentK);
            }
        }
    }

    boolean a0(boolean z2) {
        Z(z2);
        boolean z3 = false;
        while (k0(this.I, this.J)) {
            z3 = true;
            this.f1611b = true;
            try {
                e1(this.I, this.J);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        u1();
        V();
        this.f1612c.b();
        return z3;
    }

    Parcelable j1() {
        int size;
        j0();
        X();
        a0(true);
        this.E = true;
        this.M.n(true);
        ArrayList<u> arrayListV = this.f1612c.v();
        androidx.fragment.app.b[] bVarArr = null;
        if (arrayListV.isEmpty()) {
            if (F0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> arrayListW = this.f1612c.w();
        ArrayList<androidx.fragment.app.a> arrayList = this.f1613d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (int i2 = 0; i2 < size; i2++) {
                bVarArr[i2] = new androidx.fragment.app.b(this.f1613d.get(i2));
                if (F0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f1613d.get(i2));
                }
            }
        }
        androidx.fragment.app.q qVar = new androidx.fragment.app.q();
        qVar.f1646a = arrayListV;
        qVar.f1647b = arrayListW;
        qVar.f1648c = bVarArr;
        qVar.f1649d = this.i.get();
        Fragment fragment = this.u;
        if (fragment != null) {
            qVar.e = fragment.f1429f;
        }
        qVar.f1650f.addAll(this.j.keySet());
        qVar.f1651g.addAll(this.j.values());
        qVar.f1652h = new ArrayList<>(this.C);
        return qVar;
    }

    void m1(Fragment fragment, boolean z2) {
        ViewGroup viewGroupP0 = p0(fragment);
        if (viewGroupP0 != null && (viewGroupP0 instanceof androidx.fragment.app.i)) {
            ((androidx.fragment.app.i) viewGroupP0).setDrawDisappearingViewsLast(!z2);
        }
    }

    public Fragment o0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentF0 = f0(string);
        if (fragmentF0 == null) {
            s1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentF0;
    }
}
