package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends ComponentActivity implements androidx.core.app.c.InterfaceC0016c, androidx.core.app.c.d {
    public static final /* synthetic */ int p = 0;
    boolean m;
    boolean n;
    final j k = j.b(new c());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final androidx.lifecycle.j f1514l = new androidx.lifecycle.j(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f1515o = true;

    class a implements androidx.savedstate.a.c {
        a() {
        }

        @Override // androidx.savedstate.a.c
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            e.this.c4();
            e.this.f1514l.h(androidx.lifecycle.d.a.ON_STOP);
            Parcelable parcelableX = e.this.k.x();
            if (parcelableX != null) {
                bundle.putParcelable("android:support:fragments", parcelableX);
            }
            return bundle;
        }
    }

    class b implements c.b {
        b() {
        }

        @Override // c.b
        public void a(Context context) {
            e.this.k.a(null);
            Bundle bundleB = e.this.G3().b("android:support:fragments");
            if (bundleB != null) {
                e.this.k.w(bundleB.getParcelable("android:support:fragments"));
            }
        }
    }

    class c extends l<e> implements androidx.lifecycle.w, androidx.activity.c, androidx.activity.result.e, s {
        public c() {
            super(e.this);
        }

        @Override // androidx.activity.result.e
        public androidx.activity.result.d F1() {
            return e.this.F1();
        }

        @Override // androidx.fragment.app.s
        public void a(o oVar, Fragment fragment) {
            e.this.f4(fragment);
        }

        @Override // androidx.fragment.app.l, androidx.fragment.app.g
        public View c(int i) {
            return e.this.findViewById(i);
        }

        @Override // androidx.lifecycle.w
        public androidx.lifecycle.v c3() {
            return e.this.c3();
        }

        @Override // androidx.fragment.app.l, androidx.fragment.app.g
        public boolean d() {
            Window window = e.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.l
        public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            e.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.l
        public LayoutInflater j() {
            return e.this.getLayoutInflater().cloneInContext(e.this);
        }

        @Override // androidx.fragment.app.l
        public boolean l(Fragment fragment) {
            return !e.this.isFinishing();
        }

        @Override // androidx.fragment.app.l
        public boolean m(String str) {
            return androidx.core.app.c.o(e.this, str);
        }

        @Override // androidx.fragment.app.l
        public void o() {
            e.this.l4();
        }

        @Override // androidx.fragment.app.l
        /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
        public e i() {
            return e.this;
        }

        @Override // androidx.lifecycle.i
        public androidx.lifecycle.d q0() {
            return e.this.f1514l;
        }

        @Override // androidx.activity.c
        public OnBackPressedDispatcher z0() {
            return e.this.z0();
        }
    }

    @Deprecated
    public void f4(Fragment fragment) {
    }

    @Override // androidx.core.app.c.d
    @Deprecated
    public final void i0(int i) {
    }

    @Deprecated
    protected boolean j4(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewZ3 = Z3(view, str, context, attributeSet);
        return viewZ3 == null ? super.onCreateView(view, str, context, attributeSet) : viewZ3;
    }

    final View Z3(View view, String str, Context context, AttributeSet attributeSet) {
        return this.k.v(view, str, context, attributeSet);
    }

    public o a4() {
        return this.k.t();
    }

    protected void k4() {
        this.f1514l.h(androidx.lifecycle.d.a.ON_RESUME);
        this.k.p();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        this.k.u();
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.k.u();
        super.onConfigurationChanged(configuration);
        this.k.d(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return i == 0 ? super.onCreatePanelMenu(i, menu) | this.k.g(menu, getMenuInflater()) : super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z2) {
        this.k.j(z2);
    }

    @Override // android.app.Activity
    protected void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.k.u();
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.k.l(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2) {
        this.k.n(z2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? j4(view, menu) | this.k.o(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.k.u();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.k.u();
        super.onResume();
        this.n = true;
        this.k.s();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.k.u();
        super.onStart();
        this.f1515o = false;
        if (!this.m) {
            this.m = true;
            this.k.c();
        }
        this.k.s();
        this.f1514l.h(androidx.lifecycle.d.a.ON_START);
        this.k.q();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.k.u();
    }

    public e() {
        b4();
    }

    private void b4() {
        G3().g("android:support:fragments", new a());
        S3(new b());
    }

    private static boolean d4(o oVar, androidx.lifecycle.d.b bVar) {
        boolean zD4 = false;
        for (Fragment fragment : oVar.s0()) {
            if (fragment != null) {
                if (fragment.P6() != null) {
                    zD4 |= d4(fragment.F6(), bVar);
                }
                g0 g0Var = fragment.f0;
                if (g0Var != null && g0Var.q0().b().e(androidx.lifecycle.d.b.d)) {
                    fragment.f0.f(bVar);
                    zD4 = true;
                }
                if (fragment.e0.b().e(androidx.lifecycle.d.b.d)) {
                    fragment.e0.n(bVar);
                    zD4 = true;
                }
            }
        }
        return zD4;
    }

    void c4() {
        while (d4(a4(), androidx.lifecycle.d.b.c)) {
        }
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.m);
        printWriter.print(" mResumed=");
        printWriter.print(this.n);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1515o);
        if (getApplication() != null) {
            androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.k.t().W(str, fileDescriptor, printWriter, strArr);
    }

    @Deprecated
    public void l4() {
        invalidateOptionsMenu();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.j, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1514l.h(androidx.lifecycle.d.a.ON_CREATE);
        this.k.f();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewZ3 = Z3(null, str, context, attributeSet);
        return viewZ3 == null ? super.onCreateView(str, context, attributeSet) : viewZ3;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.k.h();
        this.f1514l.h(androidx.lifecycle.d.a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.k.i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            if (i != 6) {
                return false;
            }
            return this.k.e(menuItem);
        }
        return this.k.k(menuItem);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.n = false;
        this.k.m();
        this.f1514l.h(androidx.lifecycle.d.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        k4();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f1515o = true;
        c4();
        this.k.r();
        this.f1514l.h(androidx.lifecycle.d.a.ON_STOP);
    }
}
