package g;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends b implements androidx.appcompat.view.menu.e.a {
    private Context c;
    private ActionBarContextView d;
    private b.a e;
    private WeakReference<View> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f60g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f61h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f62i;

    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.e.a(this, menuItem);
    }

    public void c() {
        if (this.f60g) {
            return;
        }
        this.f60g = true;
        this.d.sendAccessibilityEvent(32);
        this.e.b(this);
    }

    public View d() {
        WeakReference<View> weakReference = this.f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Menu e() {
        return this.f62i;
    }

    public MenuInflater f() {
        return new g(this.d.getContext());
    }

    public CharSequence g() {
        return this.d.getSubtitle();
    }

    public CharSequence i() {
        return this.d.getTitle();
    }

    public void k() {
        this.e.c(this, this.f62i);
    }

    public boolean l() {
        return this.d.j();
    }

    public void m(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference<>(view) : null;
    }

    public void n(int i8) {
        o(this.c.getString(i8));
    }

    public void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    public void q(int i8) {
        r(this.c.getString(i8));
    }

    public void r(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = aVar;
        androidx.appcompat.view.menu.e eVarS = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).S(1);
        this.f62i = eVarS;
        eVarS.R(this);
        this.f61h = z;
    }

    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.d.l();
    }

    public void s(boolean z) {
        super.s(z);
        this.d.setTitleOptional(z);
    }
}
