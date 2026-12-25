package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.c2;
import androidx.core.view.q0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, View.OnKeyListener {
    private static final int v = R$layout.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f667d;
    private final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f670h;
    final c2 i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f671l;
    private View m;
    View n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private j.a f672o;
    ViewTreeObserver p;
    private boolean q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f673r;
    private int s;
    private boolean u;
    final ViewTreeObserver.OnGlobalLayoutListener j = new a();
    private final View.OnAttachStateChangeListener k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f674t = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.isShowing() || l.this.i.v()) {
                return;
            }
            View view = l.this.n;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.i.show();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.p = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.p.removeGlobalOnLayoutListener(lVar.j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(boolean z2) {
        this.f673r = false;
        d dVar = this.f667d;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void j(e eVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.q = true;
        this.f666c.close();
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.p = this.n.getViewTreeObserver();
            }
            this.p.removeGlobalOnLayoutListener(this.j);
            this.p = null;
        }
        this.n.removeOnAttachStateChangeListener(this.k);
        PopupWindow.OnDismissListener onDismissListener = this.f671l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z2) {
        if (eVar != this.f666c) {
            return;
        }
        dismiss();
        j.a aVar = this.f672o;
        if (aVar != null) {
            aVar.a(eVar, z2);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(j.a aVar) {
        this.f672o = aVar;
    }

    @Override // h.e
    public ListView h() {
        return this.i.h();
    }

    @Override // h.e
    public boolean isShowing() {
        return !this.q && this.i.isShowing();
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(View view) {
        this.m = view;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(boolean z2) {
        this.f667d.d(z2);
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(int i) {
        this.f674t = i;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i) {
        this.i.c(i);
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f671l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z2) {
        this.u = z2;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i) {
        this.i.j(i);
    }

    public l(Context context, e eVar, View view, int i, int i2, boolean z2) {
        this.f665b = context;
        this.f666c = eVar;
        this.e = z2;
        this.f667d = new d(eVar, LayoutInflater.from(context), z2, v);
        this.f669g = i;
        this.f670h = i2;
        Resources resources = context.getResources();
        this.f668f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.m = view;
        this.i = new c2(context, null, i, i2);
        eVar.c(this, context);
    }

    private boolean x() {
        View view;
        boolean z2;
        if (isShowing()) {
            return true;
        }
        if (this.q || (view = this.m) == null) {
            return false;
        }
        this.n = view;
        this.i.E(this);
        this.i.F(this);
        this.i.D(true);
        View view2 = this.n;
        if (this.p == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.p = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.j);
        }
        view2.addOnAttachStateChangeListener(this.k);
        this.i.x(view2);
        this.i.A(this.f674t);
        if (!this.f673r) {
            this.s = h.m(this.f667d, null, this.f665b, this.f668f);
            this.f673r = true;
        }
        this.i.z(this.s);
        this.i.C(2);
        this.i.B(l());
        this.i.show();
        ListView listViewH = this.i.h();
        listViewH.setOnKeyListener(this);
        if (this.u && this.f666c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f665b).inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewH, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f666c.x());
            }
            frameLayout.setEnabled(false);
            listViewH.addHeaderView(frameLayout, null, false);
        }
        this.i.n(this.f667d);
        this.i.show();
        return true;
    }

    @Override // h.e
    public void dismiss() {
        if (isShowing()) {
            this.i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f665b, mVar, this.n, this.e, this.f669g, this.f670h);
            iVar.j(this.f672o);
            iVar.g(h.v(mVar));
            iVar.i(this.f671l);
            this.f671l = null;
            this.f666c.e(false);
            int iA = this.i.a();
            int iM = this.i.m();
            if ((Gravity.getAbsoluteGravity(this.f674t, q0.v(this.m)) & 7) == 5) {
                iA += this.m.getWidth();
            }
            if (iVar.n(iA, iM)) {
                j.a aVar = this.f672o;
                if (aVar != null) {
                    aVar.b(mVar);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // h.e
    public void show() {
        if (x()) {
        } else {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }
}
