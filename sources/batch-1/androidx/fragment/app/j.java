package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l<?> f1597a;

    public static j b(l<?> lVar) {
        return new j((l) w.g.h(lVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        l<?> lVar = this.f1597a;
        lVar.e.k(lVar, lVar, fragment);
    }

    public void c() {
        this.f1597a.e.y();
    }

    public void d(Configuration configuration) {
        this.f1597a.e.A(configuration);
    }

    public boolean e(MenuItem menuItem) {
        return this.f1597a.e.B(menuItem);
    }

    public void f() {
        this.f1597a.e.C();
    }

    public boolean g(Menu menu, MenuInflater menuInflater) {
        return this.f1597a.e.D(menu, menuInflater);
    }

    public void h() {
        this.f1597a.e.E();
    }

    public void i() {
        this.f1597a.e.G();
    }

    public void j(boolean z2) {
        this.f1597a.e.H(z2);
    }

    public boolean k(MenuItem menuItem) {
        return this.f1597a.e.J(menuItem);
    }

    public void l(Menu menu) {
        this.f1597a.e.K(menu);
    }

    public void m() {
        this.f1597a.e.M();
    }

    public void n(boolean z2) {
        this.f1597a.e.N(z2);
    }

    public boolean o(Menu menu) {
        return this.f1597a.e.O(menu);
    }

    public void p() {
        this.f1597a.e.Q();
    }

    public void q() {
        this.f1597a.e.R();
    }

    public void r() {
        this.f1597a.e.T();
    }

    public boolean s() {
        return this.f1597a.e.a0(true);
    }

    public o t() {
        return this.f1597a.e;
    }

    public void u() {
        this.f1597a.e.S0();
    }

    public View v(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f1597a.e.u0().onCreateView(view, str, context, attributeSet);
    }

    public void w(Parcelable parcelable) {
        l<?> lVar = this.f1597a;
        if (!(lVar instanceof androidx.lifecycle.w)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        lVar.e.h1(parcelable);
    }

    public Parcelable x() {
        return this.f1597a.e.j1();
    }

    private j(l<?> lVar) {
        this.f1597a = lVar;
    }
}
