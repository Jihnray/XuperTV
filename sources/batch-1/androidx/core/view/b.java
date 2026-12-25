package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f1238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0020b f1239c;

    public interface a {
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0020b {
        void onActionProviderVisibilityChanged(boolean z2);
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public boolean e() {
        return false;
    }

    public void f(SubMenu subMenu) {
    }

    public boolean g() {
        return false;
    }

    public void h() {
        this.f1239c = null;
        this.f1238b = null;
    }

    public void i(a aVar) {
        this.f1238b = aVar;
    }

    public void j(InterfaceC0020b interfaceC0020b) {
        if (this.f1239c != null && interfaceC0020b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f1239c = interfaceC0020b;
    }

    public b(Context context) {
        this.f1237a = context;
    }

    public View d(MenuItem menuItem) {
        return c();
    }
}
