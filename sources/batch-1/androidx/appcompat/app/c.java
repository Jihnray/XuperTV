package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.y2;
import androidx.core.app.m1;
import androidx.lifecycle.x;
import androidx.lifecycle.y;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c extends androidx.fragment.app.e implements d, m1.a {
    private e q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Resources f458r;

    class a implements androidx.savedstate.a.c {
        a() {
        }

        @Override // androidx.savedstate.a.c
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            c.this.n4().u(bundle);
            return bundle;
        }
    }

    class b implements c.b {
        b() {
        }

        @Override // c.b
        public void a(Context context) {
            e eVarN4 = c.this.n4();
            eVarN4.n();
            eVarN4.q(c.this.G3().b("androidx:appcompat"));
        }
    }

    @Override // androidx.appcompat.app.d
    public void J0(g.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public g.b Y1(g.b.a aVar) {
        return null;
    }

    @Override // androidx.appcompat.app.d
    public void Z1(g.b bVar) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        W3();
        n4().A(i);
    }

    protected void u4(int i) {
    }

    public void v4(m1 m1Var) {
    }

    @Deprecated
    public void z4() {
    }

    private boolean D4(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f458r == null && y2.b()) {
            this.f458r = new y2(this, super.getResources());
        }
        Resources resources = this.f458r;
        return resources == null ? super.getResources() : resources;
    }

    public e n4() {
        if (this.q == null) {
            this.q = e.g(this, this);
        }
        return this.q;
    }

    public c() {
        p4();
    }

    private void W3() {
        x.a(getWindow().getDecorView(), this);
        y.a(getWindow().getDecorView(), this);
        i0.d.a(getWindow().getDecorView(), this);
    }

    private void p4() {
        G3().g("androidx:appcompat", new a());
        S3(new b());
    }

    public boolean B4() {
        Intent intentR1 = R1();
        if (intentR1 != null) {
            if (F4(intentR1)) {
                m1 m1VarI = m1.i(this);
                q4(m1VarI);
                v4(m1VarI);
                m1VarI.k();
                try {
                    androidx.core.app.c.l(this);
                    return true;
                } catch (IllegalStateException unused) {
                    finish();
                    return true;
                }
            }
            E4(intentR1);
            return true;
        }
        return false;
    }

    public void E4(Intent intent) {
        androidx.core.app.k.e(this, intent);
    }

    public boolean F4(Intent intent) {
        return androidx.core.app.k.f(this, intent);
    }

    @Override // androidx.core.app.m1.a
    public Intent R1() {
        return androidx.core.app.k.a(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        W3();
        n4().d(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(n4().f(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        androidx.appcompat.app.a aVarO4 = o4();
        if (getWindow().hasFeature(0)) {
            if (aVarO4 == null || !aVarO4.g()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.j, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        androidx.appcompat.app.a aVarO4 = o4();
        if (keyCode == 82 && aVarO4 != null && aVarO4.p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) n4().i(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return n4().l();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        n4().o();
    }

    @Override // androidx.fragment.app.e
    public void l4() {
        n4().o();
    }

    public androidx.appcompat.app.a o4() {
        return n4().m();
    }

    @Override // androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f458r != null) {
            this.f458r.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
        n4().p(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        z4();
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        n4().r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (D4(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.e, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        androidx.appcompat.app.a aVarO4 = o4();
        if (menuItem.getItemId() == 16908332 && aVarO4 != null && (aVarO4.j() & 4) != 0) {
            return B4();
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // androidx.fragment.app.e, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        n4().s(bundle);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        n4().t();
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onStart() {
        super.onStart();
        n4().v();
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onStop() {
        super.onStop();
        n4().w();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        n4().E(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        androidx.appcompat.app.a aVarO4 = o4();
        if (getWindow().hasFeature(0)) {
            if (aVarO4 == null || !aVarO4.q()) {
                super.openOptionsMenu();
            }
        }
    }

    public void q4(m1 m1Var) {
        m1Var.f(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        W3();
        n4().B(view);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        n4().D(i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        W3();
        n4().C(view, layoutParams);
    }
}
