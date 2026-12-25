package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.l1;
import androidx.lifecycle.LiveData;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.i, androidx.lifecycle.w, i0.c {
    static final Object m0 = new Object();
    public static final /* synthetic */ int n0 = 0;
    boolean A;
    boolean B;
    boolean C;
    boolean D;
    private boolean F;
    ViewGroup G;
    View H;
    boolean I;
    e K;
    boolean V;
    boolean W;
    float X;
    LayoutInflater Y;
    boolean Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Bundle f1426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SparseArray<Parcelable> f1427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Bundle f1428d;
    Boolean e;
    androidx.lifecycle.j e0;
    g0 f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bundle f1430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Fragment f1431h;
    androidx.lifecycle.u.a h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    i0.b f1432i0;
    int j;
    private int j0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f1433l;
    boolean m;
    boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f1435o;
    boolean p;
    boolean q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f1436r;
    o s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    l<?> f1437t;
    Fragment v;
    int w;
    int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    String f1438y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f1439z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1425a = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f1429f = UUID.randomUUID().toString();
    String i = null;
    private Boolean k = null;
    o u = new p();
    boolean E = true;
    boolean J = true;
    Runnable L = new a();
    androidx.lifecycle.d.b d0 = androidx.lifecycle.d.b.e;
    androidx.lifecycle.n<androidx.lifecycle.i> g0 = new androidx.lifecycle.n<>();
    private final AtomicInteger k0 = new AtomicInteger();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final ArrayList<g> f1434l0 = new ArrayList<>();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.i9();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.u6(false);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i0 f1443a;

        c(i0 i0Var) {
            this.f1443a = i0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1443a.g();
        }
    }

    class d extends androidx.fragment.app.g {
        d() {
        }

        @Override // androidx.fragment.app.g
        public View c(int i) {
            View view = Fragment.this.H;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.g
        public boolean d() {
            return Fragment.this.H != null;
        }
    }

    private static abstract class g {
        private g() {
        }

        abstract void a();
    }

    interface h {
        void a();

        void b();
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class i implements Parcelable {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f1457a;

        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
            public i[] newArray(int i) {
                return new i[i];
            }
        }

        i(Bundle bundle) {
            this.f1457a = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f1457a);
        }

        i(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f1457a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    private void O8() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.H != null) {
            P8(this.f1426b);
        }
        this.f1426b = null;
    }

    @Deprecated
    public void D7(Bundle bundle) {
        this.F = true;
    }

    @Deprecated
    public void E7(int i2, int i3, Intent intent) {
        if (o.F0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i2 + " resultCode: " + i3 + " data: " + intent);
        }
    }

    @Deprecated
    public void F7(Activity activity) {
        this.F = true;
    }

    public void G7(Context context) {
        this.F = true;
        l<?> lVar = this.f1437t;
        Activity activityE = lVar == null ? null : lVar.e();
        if (activityE != null) {
            this.F = false;
            F7(activityE);
        }
    }

    @Deprecated
    public void H7(Fragment fragment) {
    }

    public boolean I7(MenuItem menuItem) {
        return false;
    }

    public void J7(Bundle bundle) {
        this.F = true;
        N8(bundle);
        if (this.u.J0(1)) {
            return;
        }
        this.u.C();
    }

    public Animation K7(int i2, boolean z2, int i3) {
        return null;
    }

    public Animator L7(int i2, boolean z2, int i3) {
        return null;
    }

    public void M7(Menu menu, MenuInflater menuInflater) {
    }

    public void O7() {
        this.F = true;
    }

    public void P7() {
    }

    public void Q7() {
        this.F = true;
    }

    public void R7() {
        this.F = true;
    }

    public void T7(boolean z2) {
    }

    @Deprecated
    public void U7(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.F = true;
    }

    public void V7(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.F = true;
        l<?> lVar = this.f1437t;
        Activity activityE = lVar == null ? null : lVar.e();
        if (activityE != null) {
            this.F = false;
            U7(activityE, attributeSet, bundle);
        }
    }

    public void W7(boolean z2) {
    }

    public boolean X7(MenuItem menuItem) {
        return false;
    }

    public void Y7(Menu menu) {
    }

    public void Z7() {
        this.F = true;
    }

    public void a8(boolean z2) {
    }

    public void b8(Menu menu) {
    }

    public void c8(boolean z2) {
    }

    @Deprecated
    public void d8(int i2, String[] strArr, int[] iArr) {
    }

    public void e8() {
        this.F = true;
    }

    public void f8(Bundle bundle) {
    }

    public void g8() {
        this.F = true;
    }

    public void h8() {
        this.F = true;
    }

    public void i8(View view, Bundle bundle) {
    }

    public void j8(Bundle bundle) {
        this.F = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.F = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.F = true;
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        h9(intent, i2, null);
    }

    void t8() {
        this.f1425a = -1;
        this.F = false;
        R7();
        this.Y = null;
        if (this.F) {
            if (this.u.E0()) {
                return;
            }
            this.u.E();
            this.u = new p();
            return;
        }
        throw new k0("Fragment " + this + " did not call through to super.onDetach()");
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f1446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Animator f1447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1449d;
        int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1450f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f1451g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1452h;
        ArrayList<String> i;
        ArrayList<String> j;
        Object k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f1453l;
        Object m;
        Object n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f1454o;
        Object p;
        Boolean q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Boolean f1455r;
        float s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        View f1456t;
        boolean u;
        h v;
        boolean w;

        e() {
            Object obj = Fragment.m0;
            this.f1453l = obj;
            this.m = null;
            this.n = obj;
            this.f1454o = null;
            this.p = obj;
            this.s = 1.0f;
            this.f1456t = null;
        }
    }

    public static class f extends RuntimeException {
        public f(String str, Exception exc) {
            super(str, exc);
        }
    }

    private int R6() {
        androidx.lifecycle.d.b bVar = this.d0;
        return (bVar == androidx.lifecycle.d.b.b || this.v == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.v.R6());
    }

    private void n7() {
        this.e0 = new androidx.lifecycle.j(this);
        this.f1432i0 = i0.b.a(this);
        this.h0 = null;
    }

    @Deprecated
    public static Fragment p7(Context context, String str, Bundle bundle) {
        try {
            Fragment fragmentNewInstance = k.d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
                fragmentNewInstance.T8(bundle);
            }
            return fragmentNewInstance;
        } catch (IllegalAccessException e2) {
            throw new f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        } catch (NoSuchMethodException e4) {
            throw new f("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e4);
        } catch (InvocationTargetException e5) {
            throw new f("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e5);
        }
    }

    private e x6() {
        if (this.K == null) {
            this.K = new e();
        }
        return this.K;
    }

    public boolean A6() {
        Boolean bool;
        e eVar = this.K;
        if (eVar == null || (bool = eVar.f1455r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final boolean A7() {
        o oVar = this.s;
        if (oVar == null) {
            return false;
        }
        return oVar.K0();
    }

    public boolean B6() {
        Boolean bool;
        e eVar = this.K;
        if (eVar == null || (bool = eVar.q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    boolean B8(Menu menu) {
        boolean z2 = false;
        if (this.f1439z) {
            return false;
        }
        if (this.D && this.E) {
            b8(menu);
            z2 = true;
        }
        return z2 | this.u.O(menu);
    }

    View C6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        return eVar.f1446a;
    }

    void C7() {
        this.u.S0();
    }

    void C8() {
        boolean zI0 = this.s.I0(this);
        Boolean bool = this.k;
        if (bool == null || bool.booleanValue() != zI0) {
            this.k = Boolean.valueOf(zI0);
            c8(zI0);
            this.u.P();
        }
    }

    Animator D6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        return eVar.f1447b;
    }

    void D8() {
        this.u.S0();
        this.u.a0(true);
        this.f1425a = 7;
        this.F = false;
        e8();
        if (!this.F) {
            throw new k0("Fragment " + this + " did not call through to super.onResume()");
        }
        androidx.lifecycle.j jVar = this.e0;
        androidx.lifecycle.d.a aVar = androidx.lifecycle.d.a.ON_RESUME;
        jVar.h(aVar);
        if (this.H != null) {
            this.f0.a(aVar);
        }
        this.u.Q();
    }

    public final Bundle E6() {
        return this.f1430g;
    }

    public final o F6() {
        if (this.f1437t != null) {
            return this.u;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    void F8() {
        this.u.S0();
        this.u.a0(true);
        this.f1425a = 5;
        this.F = false;
        g8();
        if (!this.F) {
            throw new k0("Fragment " + this + " did not call through to super.onStart()");
        }
        androidx.lifecycle.j jVar = this.e0;
        androidx.lifecycle.d.a aVar = androidx.lifecycle.d.a.ON_START;
        jVar.h(aVar);
        if (this.H != null) {
            this.f0.a(aVar);
        }
        this.u.R();
    }

    @Override // i0.c
    public final androidx.savedstate.a G3() {
        return this.f1432i0.b();
    }

    public Context G6() {
        l<?> lVar = this.f1437t;
        if (lVar == null) {
            return null;
        }
        return lVar.f();
    }

    void G8() {
        this.u.T();
        if (this.H != null) {
            this.f0.a(androidx.lifecycle.d.a.ON_STOP);
        }
        this.e0.h(androidx.lifecycle.d.a.ON_STOP);
        this.f1425a = 4;
        this.F = false;
        h8();
        if (this.F) {
            return;
        }
        throw new k0("Fragment " + this + " did not call through to super.onStop()");
    }

    int H6() {
        e eVar = this.K;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1449d;
    }

    void H8() {
        i8(this.H, this.f1426b);
        this.u.U();
    }

    public Object I6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        return eVar.k;
    }

    @Deprecated
    public final void I8(String[] strArr, int i2) {
        if (this.f1437t != null) {
            U6().L0(this, strArr, i2);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    l1 J6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        eVar.getClass();
        return null;
    }

    int K6() {
        e eVar = this.K;
        if (eVar == null) {
            return 0;
        }
        return eVar.e;
    }

    public Object L6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        return eVar.m;
    }

    l1 M6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        eVar.getClass();
        return null;
    }

    View N6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        return eVar.f1456t;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = this.j0;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    void N8(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.u.h1(parcelable);
        this.u.C();
    }

    @Deprecated
    public final o O6() {
        return this.s;
    }

    public final Object P6() {
        l<?> lVar = this.f1437t;
        if (lVar == null) {
            return null;
        }
        return lVar.i();
    }

    final void P8(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f1427c;
        if (sparseArray != null) {
            this.H.restoreHierarchyState(sparseArray);
            this.f1427c = null;
        }
        if (this.H != null) {
            this.f0.d(this.f1428d);
            this.f1428d = null;
        }
        this.F = false;
        j8(bundle);
        if (this.F) {
            if (this.H != null) {
                this.f0.a(androidx.lifecycle.d.a.ON_CREATE);
            }
        } else {
            throw new k0("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    @Deprecated
    public LayoutInflater Q6(Bundle bundle) {
        l<?> lVar = this.f1437t;
        if (lVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterJ = lVar.j();
        androidx.core.view.t.b(layoutInflaterJ, this.u.u0());
        return layoutInflaterJ;
    }

    void R8(int i2, int i3, int i4, int i5) {
        if (this.K == null && i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return;
        }
        x6().f1449d = i2;
        x6().e = i3;
        x6().f1450f = i4;
        x6().f1451g = i5;
    }

    int S6() {
        e eVar = this.K;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1452h;
    }

    public final Fragment T6() {
        return this.v;
    }

    public void T8(Bundle bundle) {
        if (this.s != null && A7()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f1430g = bundle;
    }

    public final o U6() {
        o oVar = this.s;
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    boolean V6() {
        e eVar = this.K;
        if (eVar == null) {
            return false;
        }
        return eVar.f1448c;
    }

    int W6() {
        e eVar = this.K;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1450f;
    }

    public void W8(i iVar) {
        Bundle bundle;
        if (this.s != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (iVar == null || (bundle = iVar.f1457a) == null) {
            bundle = null;
        }
        this.f1426b = bundle;
    }

    int X6() {
        e eVar = this.K;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1451g;
    }

    public void X8(boolean z2) {
        if (this.E != z2) {
            this.E = z2;
            if (this.D && q7() && !s7()) {
                this.f1437t.o();
            }
        }
    }

    float Y6() {
        e eVar = this.K;
        if (eVar == null) {
            return 1.0f;
        }
        return eVar.s;
    }

    void Y8(int i2) {
        if (this.K == null && i2 == 0) {
            return;
        }
        x6();
        this.K.f1452h = i2;
    }

    public Object Z6() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.n;
        return obj == m0 ? L6() : obj;
    }

    void a9(boolean z2) {
        if (this.K == null) {
            return;
        }
        x6().f1448c = z2;
    }

    public Object b7() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.f1453l;
        return obj == m0 ? I6() : obj;
    }

    @Override // androidx.lifecycle.w
    public androidx.lifecycle.v c3() {
        if (this.s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (R6() != androidx.lifecycle.d.b.b.ordinal()) {
            return this.s.A0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public Object c7() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        return eVar.f1454o;
    }

    @Deprecated
    public void c9(boolean z2) {
        this.B = z2;
        o oVar = this.s;
        if (oVar == null) {
            this.C = true;
        } else if (z2) {
            oVar.i(this);
        } else {
            oVar.f1(this);
        }
    }

    public Object d7() {
        e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.p;
        return obj == m0 ? c7() : obj;
    }

    ArrayList<String> e7() {
        ArrayList<String> arrayList;
        e eVar = this.K;
        return (eVar == null || (arrayList = eVar.i) == null) ? new ArrayList<>() : arrayList;
    }

    @Deprecated
    public void e9(boolean z2) {
        if (!this.J && z2 && this.f1425a < 5 && this.s != null && q7() && this.Z) {
            o oVar = this.s;
            oVar.U0(oVar.v(this));
        }
        this.J = z2;
        this.I = this.f1425a < 5 && !z2;
        if (this.f1426b != null) {
            this.e = Boolean.valueOf(z2);
        }
    }

    ArrayList<String> f7() {
        ArrayList<String> arrayList;
        e eVar = this.K;
        return (eVar == null || (arrayList = eVar.j) == null) ? new ArrayList<>() : arrayList;
    }

    public boolean f9(String str) {
        l<?> lVar = this.f1437t;
        if (lVar != null) {
            return lVar.m(str);
        }
        return false;
    }

    public void g9(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        l<?> lVar = this.f1437t;
        if (lVar != null) {
            lVar.n(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public void h9(@SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (this.f1437t != null) {
            U6().M0(this, intent, i2, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final String i7() {
        return this.f1438y;
    }

    public void i9() {
        if (this.K == null || !x6().u) {
            return;
        }
        if (this.f1437t == null) {
            x6().u = false;
        } else if (Looper.myLooper() != this.f1437t.g().getLooper()) {
            this.f1437t.g().postAtFrontOfQueue(new b());
        } else {
            u6(true);
        }
    }

    @Deprecated
    public final Fragment j7() {
        String str;
        Fragment fragment = this.f1431h;
        if (fragment != null) {
            return fragment;
        }
        o oVar = this.s;
        if (oVar == null || (str = this.i) == null) {
            return null;
        }
        return oVar.f0(str);
    }

    @Deprecated
    public boolean k7() {
        return this.J;
    }

    void k8(Bundle bundle) {
        this.u.S0();
        this.f1425a = 3;
        this.F = false;
        D7(bundle);
        if (this.F) {
            O8();
            this.u.y();
        } else {
            throw new k0("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public View l7() {
        return this.H;
    }

    void l8() {
        Iterator<g> it = this.f1434l0.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f1434l0.clear();
        this.u.k(this.f1437t, v6(), this);
        this.f1425a = 0;
        this.F = false;
        G7(this.f1437t.f());
        if (this.F) {
            this.s.I(this);
            this.u.z();
        } else {
            throw new k0("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public LiveData<androidx.lifecycle.i> m7() {
        return this.g0;
    }

    boolean n8(MenuItem menuItem) {
        if (this.f1439z) {
            return false;
        }
        if (I7(menuItem)) {
            return true;
        }
        return this.u.B(menuItem);
    }

    void o8(Bundle bundle) {
        this.u.S0();
        this.f1425a = 1;
        this.F = false;
        this.e0.a(new androidx.lifecycle.g() { // from class: androidx.fragment.app.Fragment.5
            @Override // androidx.lifecycle.g
            public void onStateChanged(androidx.lifecycle.i iVar, androidx.lifecycle.d.a aVar) {
                View view;
                if (aVar != androidx.lifecycle.d.a.ON_STOP || (view = Fragment.this.H) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        this.f1432i0.d(bundle);
        J7(bundle);
        this.Z = true;
        if (this.F) {
            this.e0.h(androidx.lifecycle.d.a.ON_CREATE);
            return;
        }
        throw new k0("Fragment " + this + " did not call through to super.onCreate()");
    }

    boolean p8(Menu menu, MenuInflater menuInflater) {
        boolean z2 = false;
        if (this.f1439z) {
            return false;
        }
        if (this.D && this.E) {
            M7(menu, menuInflater);
            z2 = true;
        }
        return z2 | this.u.D(menu, menuInflater);
    }

    @Override // androidx.lifecycle.i
    public androidx.lifecycle.d q0() {
        return this.e0;
    }

    public final boolean q7() {
        return this.f1437t != null && this.f1433l;
    }

    void q8(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.u.S0();
        this.q = true;
        this.f0 = new g0(this, c3());
        View viewN7 = N7(layoutInflater, viewGroup, bundle);
        this.H = viewN7;
        if (viewN7 == null) {
            if (this.f0.c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f0 = null;
        } else {
            this.f0.b();
            androidx.lifecycle.x.a(this.H, this.f0);
            androidx.lifecycle.y.a(this.H, this.f0);
            i0.d.a(this.H, this.f0);
            this.g0.i(this.f0);
        }
    }

    public final boolean r7() {
        return this.A;
    }

    void r8() {
        this.u.E();
        this.e0.h(androidx.lifecycle.d.a.ON_DESTROY);
        this.f1425a = 0;
        this.F = false;
        this.Z = false;
        O7();
        if (this.F) {
            return;
        }
        throw new k0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public final boolean s7() {
        return this.f1439z;
    }

    void s8() {
        this.u.F();
        if (this.H != null && this.f0.q0().b().e(androidx.lifecycle.d.b.c)) {
            this.f0.a(androidx.lifecycle.d.a.ON_DESTROY);
        }
        this.f1425a = 1;
        this.F = false;
        Q7();
        if (this.F) {
            androidx.loader.app.a.b(this).c();
            this.q = false;
        } else {
            throw new k0("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    boolean t7() {
        e eVar = this.K;
        if (eVar == null) {
            return false;
        }
        return eVar.w;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f1429f);
        if (this.w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.w));
        }
        if (this.f1438y != null) {
            sb.append(" tag=");
            sb.append(this.f1438y);
        }
        sb.append(")");
        return sb.toString();
    }

    void u6(boolean z2) {
        ViewGroup viewGroup;
        o oVar;
        e eVar = this.K;
        h hVar = null;
        if (eVar != null) {
            eVar.u = false;
            h hVar2 = eVar.v;
            eVar.v = null;
            hVar = hVar2;
        }
        if (hVar != null) {
            hVar.b();
            return;
        }
        if (!o.P || this.H == null || (viewGroup = this.G) == null || (oVar = this.s) == null) {
            return;
        }
        i0 i0VarN = i0.n(viewGroup, oVar);
        i0VarN.p();
        if (z2) {
            this.f1437t.g().post(new c(i0VarN));
        } else {
            i0VarN.g();
        }
    }

    final boolean u7() {
        return this.f1436r > 0;
    }

    androidx.fragment.app.g v6() {
        return new d();
    }

    public final boolean v7() {
        o oVar;
        return this.E && ((oVar = this.s) == null || oVar.H0(this.v));
    }

    boolean w7() {
        e eVar = this.K;
        if (eVar == null) {
            return false;
        }
        return eVar.u;
    }

    public final boolean x7() {
        return this.m;
    }

    boolean x8(MenuItem menuItem) {
        if (this.f1439z) {
            return false;
        }
        if (this.D && this.E && X7(menuItem)) {
            return true;
        }
        return this.u.J(menuItem);
    }

    Fragment y6(String str) {
        return str.equals(this.f1429f) ? this : this.u.i0(str);
    }

    void y8(Menu menu) {
        if (this.f1439z) {
            return;
        }
        if (this.D && this.E) {
            Y7(menu);
        }
        this.u.K(menu);
    }

    public final androidx.fragment.app.e z6() {
        l<?> lVar = this.f1437t;
        if (lVar == null) {
            return null;
        }
        return (androidx.fragment.app.e) lVar.e();
    }

    public final boolean z7() {
        return this.f1425a >= 7;
    }

    void z8() {
        this.u.M();
        if (this.H != null) {
            this.f0.a(androidx.lifecycle.d.a.ON_PAUSE);
        }
        this.e0.h(androidx.lifecycle.d.a.ON_PAUSE);
        this.f1425a = 6;
        this.F = false;
        Z7();
        if (this.F) {
            return;
        }
        throw new k0("Fragment " + this + " did not call through to super.onPause()");
    }

    public Fragment() {
        n7();
    }

    void A8(boolean z2) {
        a8(z2);
        this.u.N(z2);
    }

    public final boolean B7() {
        View view;
        if (q7() && !s7() && (view = this.H) != null && view.getWindowToken() != null && this.H.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    void E8(Bundle bundle) {
        f8(bundle);
        this.f1432i0.e(bundle);
        Parcelable parcelableJ1 = this.u.j1();
        if (parcelableJ1 != null) {
            bundle.putParcelable("android:support:fragments", parcelableJ1);
        }
    }

    public final androidx.fragment.app.e J8() {
        androidx.fragment.app.e eVarZ6 = z6();
        if (eVarZ6 != null) {
            return eVarZ6;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context K8() {
        Context contextG6 = G6();
        if (contextG6 != null) {
            return contextG6;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Deprecated
    public final o L8() {
        return U6();
    }

    public final View M8() {
        View viewL7 = l7();
        if (viewL7 != null) {
            return viewL7;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    void Q8(View view) {
        x6().f1446a = view;
    }

    public LayoutInflater S7(Bundle bundle) {
        return Q6(bundle);
    }

    void S8(Animator animator) {
        x6().f1447b = animator;
    }

    void U8(View view) {
        x6().f1456t = view;
    }

    void V8(boolean z2) {
        x6().w = z2;
    }

    void Z8(h hVar) {
        x6();
        e eVar = this.K;
        h hVar2 = eVar.v;
        if (hVar == hVar2) {
            return;
        }
        if (hVar != null && hVar2 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (eVar.u) {
            eVar.v = hVar;
        }
        if (hVar != null) {
            hVar.a();
        }
    }

    public final Resources a7() {
        return K8().getResources();
    }

    void b9(float f2) {
        x6().s = f2;
    }

    void d9(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        x6();
        e eVar = this.K;
        eVar.i = arrayList;
        eVar.j = arrayList2;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final String g7(int i2) {
        return a7().getString(i2);
    }

    public final String h7(int i2, Object... objArr) {
        return a7().getString(i2, objArr);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    void m8(Configuration configuration) {
        onConfigurationChanged(configuration);
        this.u.A(configuration);
    }

    void o7() {
        n7();
        this.f1429f = UUID.randomUUID().toString();
        this.f1433l = false;
        this.m = false;
        this.n = false;
        this.f1435o = false;
        this.p = false;
        this.f1436r = 0;
        this.s = null;
        this.u = new p();
        this.f1437t = null;
        this.w = 0;
        this.x = 0;
        this.f1438y = null;
        this.f1439z = false;
        this.A = false;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        J8().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    LayoutInflater u8(Bundle bundle) {
        LayoutInflater layoutInflaterS7 = S7(bundle);
        this.Y = layoutInflaterS7;
        return layoutInflaterS7;
    }

    void v8() {
        onLowMemory();
        this.u.G();
    }

    public void w6(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.w));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.x));
        printWriter.print(" mTag=");
        printWriter.println(this.f1438y);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f1425a);
        printWriter.print(" mWho=");
        printWriter.print(this.f1429f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f1436r);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f1433l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.n);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f1435o);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f1439z);
        printWriter.print(" mDetached=");
        printWriter.print(this.A);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.E);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.D);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.B);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.J);
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.s);
        }
        if (this.f1437t != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f1437t);
        }
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.v);
        }
        if (this.f1430g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f1430g);
        }
        if (this.f1426b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f1426b);
        }
        if (this.f1427c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f1427c);
        }
        if (this.f1428d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f1428d);
        }
        Fragment fragmentJ7 = j7();
        if (fragmentJ7 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentJ7);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(V6());
        if (H6() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(H6());
        }
        if (K6() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(K6());
        }
        if (W6() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(W6());
        }
        if (X6() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(X6());
        }
        if (this.G != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.G);
        }
        if (this.H != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.H);
        }
        if (C6() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(C6());
        }
        if (G6() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.u + ":");
        this.u.W(str + "  ", fileDescriptor, printWriter, strArr);
    }

    void w8(boolean z2) {
        W7(z2);
        this.u.H(z2);
    }

    final boolean y7() {
        Fragment fragmentT6 = T6();
        if (fragmentT6 != null && (fragmentT6.x7() || fragmentT6.y7())) {
            return true;
        }
        return false;
    }
}
