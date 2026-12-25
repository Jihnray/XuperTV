package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R$dimen;
import androidx.core.view.q0;
import androidx.core.view.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f659d;
    private final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f662h;
    private j.a i;
    private h j;
    private PopupWindow.OnDismissListener k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f663l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z2, int i) {
        this(context, eVar, view, z2, i, 0);
    }

    protected void e() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public i(Context context, e eVar, View view, boolean z2, int i, int i2) {
        this.f661g = 8388611;
        this.f663l = new a();
        this.f656a = context;
        this.f657b = eVar;
        this.f660f = view;
        this.f658c = z2;
        this.f659d = i;
        this.e = i2;
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f656a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.f656a.getResources().getDimensionPixelSize(R$dimen.abc_cascading_menus_min_smallest_width) ? new b(this.f656a, this.f660f, this.f659d, this.e, this.f658c) : new l(this.f656a, this.f657b, this.f660f, this.f659d, this.e, this.f658c);
        bVar.j(this.f657b);
        bVar.s(this.f663l);
        bVar.n(this.f660f);
        bVar.f(this.i);
        bVar.p(this.f662h);
        bVar.q(this.f661g);
        return bVar;
    }

    public h c() {
        if (this.j == null) {
            this.j = a();
        }
        return this.j;
    }

    public boolean d() {
        h hVar = this.j;
        return hVar != null && hVar.isShowing();
    }

    public void f(View view) {
        this.f660f = view;
    }

    public void g(boolean z2) {
        this.f662h = z2;
        h hVar = this.j;
        if (hVar != null) {
            hVar.p(z2);
        }
    }

    public void h(int i) {
        this.f661g = i;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.i = aVar;
        h hVar = this.j;
        if (hVar != null) {
            hVar.f(aVar);
        }
    }

    private void l(int i, int i2, boolean z2, boolean z3) {
        h hVarC = c();
        hVarC.t(z3);
        if (z2) {
            if ((r.a(this.f661g, q0.v(this.f660f)) & 7) == 5) {
                i -= this.f660f.getWidth();
            }
            hVarC.r(i);
            hVarC.u(i2);
            int i3 = (int) ((this.f656a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            hVarC.o(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        hVarC.show();
    }

    public void b() {
        if (d()) {
            this.j.dismiss();
        }
    }

    public void k() {
        if (m()) {
        } else {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f660f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i, int i2) {
        if (d()) {
            return true;
        }
        if (this.f660f == null) {
            return false;
        }
        l(i, i2, true, true);
        return true;
    }
}
