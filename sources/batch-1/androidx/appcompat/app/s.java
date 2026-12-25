package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j2;
import androidx.appcompat.widget.m1;
import androidx.core.view.j1;
import androidx.core.view.k1;
import androidx.core.view.l1;
import androidx.core.view.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class s extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f538d;
    ActionBarContainer e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    m1 f539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f541h;
    j2 i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f542l;
    d m;
    g.b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    g.b.a f543o;
    private boolean p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f544r;
    boolean u;
    boolean v;
    private boolean w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    g.h f546y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f547z;
    private ArrayList<Object> j = new ArrayList<>();
    private int k = -1;
    private ArrayList<androidx.appcompat.app.a.b> q = new ArrayList<>();
    private int s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f545t = true;
    private boolean x = true;
    final k1 B = new a();
    final k1 C = new b();
    final androidx.core.view.m1 D = new c();

    class a extends l1 {
        a() {
        }

        @Override // androidx.core.view.k1
        public void b(View view) {
            View view2;
            s sVar = s.this;
            if (sVar.f545t && (view2 = sVar.f541h) != null) {
                view2.setTranslationY(0.0f);
                s.this.e.setTranslationY(0.0f);
            }
            s.this.e.setVisibility(8);
            s.this.e.setTransitioning(false);
            s sVar2 = s.this;
            sVar2.f546y = null;
            sVar2.x();
            ActionBarOverlayLayout actionBarOverlayLayout = s.this.f538d;
            if (actionBarOverlayLayout != null) {
                q0.W(actionBarOverlayLayout);
            }
        }
    }

    class b extends l1 {
        b() {
        }

        @Override // androidx.core.view.k1
        public void b(View view) {
            s sVar = s.this;
            sVar.f546y = null;
            sVar.e.requestLayout();
        }
    }

    class c implements androidx.core.view.m1 {
        c() {
        }

        @Override // androidx.core.view.m1
        public void a(View view) {
            ((View) s.this.e.getParent()).invalidate();
        }
    }

    public class d extends g.b implements androidx.appcompat.view.menu.e.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f552d;
        private g.b.a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f553f;

        public d(Context context, g.b.a aVar) {
            this.f551c = context;
            this.e = aVar;
            androidx.appcompat.view.menu.e eVarS = new androidx.appcompat.view.menu.e(context).S(1);
            this.f552d = eVarS;
            eVarS.R(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            g.b.a aVar = this.e;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.e == null) {
                return;
            }
            k();
            s.this.f540g.l();
        }

        @Override // g.b
        public void c() {
            s sVar = s.this;
            if (sVar.m != this) {
                return;
            }
            if (s.w(sVar.u, sVar.v, false)) {
                this.e.b(this);
            } else {
                s sVar2 = s.this;
                sVar2.n = this;
                sVar2.f543o = this.e;
            }
            this.e = null;
            s.this.v(false);
            s.this.f540g.g();
            s.this.f539f.p().sendAccessibilityEvent(32);
            s sVar3 = s.this;
            sVar3.f538d.setHideOnContentScrollEnabled(sVar3.A);
            s.this.m = null;
        }

        @Override // g.b
        public View d() {
            WeakReference<View> weakReference = this.f553f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // g.b
        public Menu e() {
            return this.f552d;
        }

        @Override // g.b
        public MenuInflater f() {
            return new g.g(this.f551c);
        }

        @Override // g.b
        public CharSequence g() {
            return s.this.f540g.getSubtitle();
        }

        @Override // g.b
        public CharSequence i() {
            return s.this.f540g.getTitle();
        }

        @Override // g.b
        public void k() {
            if (s.this.m != this) {
                return;
            }
            this.f552d.d0();
            try {
                this.e.c(this, this.f552d);
            } finally {
                this.f552d.c0();
            }
        }

        @Override // g.b
        public boolean l() {
            return s.this.f540g.j();
        }

        @Override // g.b
        public void m(View view) {
            s.this.f540g.setCustomView(view);
            this.f553f = new WeakReference<>(view);
        }

        @Override // g.b
        public void n(int i) {
            o(s.this.f535a.getResources().getString(i));
        }

        @Override // g.b
        public void o(CharSequence charSequence) {
            s.this.f540g.setSubtitle(charSequence);
        }

        @Override // g.b
        public void q(int i) {
            r(s.this.f535a.getResources().getString(i));
        }

        @Override // g.b
        public void r(CharSequence charSequence) {
            s.this.f540g.setTitle(charSequence);
        }

        public boolean t() {
            this.f552d.d0();
            try {
                return this.e.d(this, this.f552d);
            } finally {
                this.f552d.c0();
            }
        }

        @Override // g.b
        public void s(boolean z2) {
            super.s(z2);
            s.this.f540g.setTitleOptional(z2);
        }
    }

    public s(Activity activity, boolean z2) {
        this.f537c = activity;
        View decorView = activity.getWindow().getDecorView();
        D(decorView);
        if (z2) {
            return;
        }
        this.f541h = decorView.findViewById(R.id.content);
    }

    static boolean w(boolean z2, boolean z3, boolean z5) {
        if (z5) {
            return true;
        }
        return (z2 || z3) ? false : true;
    }

    public void E(boolean z2) {
        F(z2 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m1 A(View view) {
        if (view instanceof m1) {
            return (m1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void C() {
        if (this.w) {
            this.w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f538d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            M(false);
        }
    }

    private void D(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.f538d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f539f = A(view.findViewById(R$id.action_bar));
        this.f540g = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.e = actionBarContainer;
        m1 m1Var = this.f539f;
        if (m1Var == null || this.f540g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f535a = m1Var.getContext();
        boolean z2 = (this.f539f.r() & 4) != 0;
        if (z2) {
            this.f542l = true;
        }
        g.a aVarB = g.a.b(this.f535a);
        J(aVarB.a() || z2);
        H(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f535a.obtainStyledAttributes(null, R$styleable.f388a, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            I(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            G(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void H(boolean z2) {
        this.f544r = z2;
        if (z2) {
            this.e.setTabContainer(null);
            this.f539f.i(this.i);
        } else {
            this.f539f.i(null);
            this.e.setTabContainer(this.i);
        }
        boolean z3 = B() == 2;
        j2 j2Var = this.i;
        if (j2Var != null) {
            if (z3) {
                j2Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f538d;
                if (actionBarOverlayLayout != null) {
                    q0.W(actionBarOverlayLayout);
                }
            } else {
                j2Var.setVisibility(8);
            }
        }
        this.f539f.u(!this.f544r && z3);
        this.f538d.setHasNonEmbeddedTabs(!this.f544r && z3);
    }

    private boolean K() {
        return q0.J(this.e);
    }

    private void L() {
        if (this.w) {
            return;
        }
        this.w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f538d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        M(false);
    }

    private void M(boolean z2) {
        if (w(this.u, this.v, this.w)) {
            if (this.x) {
                return;
            }
            this.x = true;
            z(z2);
            return;
        }
        if (this.x) {
            this.x = false;
            y(z2);
        }
    }

    public int B() {
        return this.f539f.m();
    }

    public void F(int i, int i2) {
        int iR = this.f539f.r();
        if ((i2 & 4) != 0) {
            this.f542l = true;
        }
        this.f539f.k((i & i2) | ((i2 ^ (-1)) & iR));
    }

    public void G(float f2) {
        q0.d0(this.e, f2);
    }

    public void I(boolean z2) {
        if (z2 && !this.f538d.w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z2;
        this.f538d.setHideOnContentScrollEnabled(z2);
    }

    public void J(boolean z2) {
        this.f539f.q(z2);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.v) {
            this.v = false;
            M(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z2) {
        this.f545t = z2;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.v) {
            return;
        }
        this.v = true;
        M(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        g.h hVar = this.f546y;
        if (hVar != null) {
            hVar.a();
            this.f546y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f(int i) {
        this.s = i;
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        m1 m1Var = this.f539f;
        if (m1Var == null || !m1Var.j()) {
            return false;
        }
        this.f539f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z2) {
        if (z2 == this.p) {
            return;
        }
        this.p = z2;
        int size = this.q.size();
        for (int i = 0; i < size; i++) {
            this.q.get(i).a(z2);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f539f.r();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.f536b == null) {
            TypedValue typedValue = new TypedValue();
            this.f535a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f536b = new ContextThemeWrapper(this.f535a, i);
            } else {
                this.f536b = this.f535a;
            }
        }
        return this.f536b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        H(g.a.b(this.f535a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z2) {
        if (this.f542l) {
            return;
        }
        E(z2);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z2) {
        g.h hVar;
        this.f547z = z2;
        if (z2 || (hVar = this.f546y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void t(CharSequence charSequence) {
        this.f539f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public g.b u(g.b.a aVar) {
        d dVar = this.m;
        if (dVar != null) {
            dVar.c();
        }
        this.f538d.setHideOnContentScrollEnabled(false);
        this.f540g.k();
        d dVar2 = new d(this.f540g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.m = dVar2;
        dVar2.k();
        this.f540g.h(dVar2);
        v(true);
        this.f540g.sendAccessibilityEvent(32);
        return dVar2;
    }

    public void v(boolean z2) {
        j1 j1VarN;
        j1 j1VarF;
        if (z2) {
            L();
        } else {
            C();
        }
        if (!K()) {
            if (z2) {
                this.f539f.o(4);
                this.f540g.setVisibility(0);
                return;
            } else {
                this.f539f.o(0);
                this.f540g.setVisibility(8);
                return;
            }
        }
        if (z2) {
            j1VarF = this.f539f.n(4, 100L);
            j1VarN = this.f540g.f(0, 200L);
        } else {
            j1VarN = this.f539f.n(0, 200L);
            j1VarF = this.f540g.f(8, 100L);
        }
        g.h hVar = new g.h();
        hVar.d(j1VarF, j1VarN);
        hVar.h();
    }

    void x() {
        g.b.a aVar = this.f543o;
        if (aVar != null) {
            aVar.b(this.n);
            this.n = null;
            this.f543o = null;
        }
    }

    public void y(boolean z2) {
        View view;
        g.h hVar = this.f546y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.s != 0 || (!this.f547z && !z2)) {
            this.B.b(null);
            return;
        }
        this.e.setAlpha(1.0f);
        this.e.setTransitioning(true);
        g.h hVar2 = new g.h();
        float f2 = -this.e.getHeight();
        if (z2) {
            int[] iArr = {0, 0};
            this.e.getLocationInWindow(iArr);
            f2 -= iArr[1];
        }
        j1 j1VarK = q0.d(this.e).k(f2);
        j1VarK.i(this.D);
        hVar2.c(j1VarK);
        if (this.f545t && (view = this.f541h) != null) {
            hVar2.c(q0.d(view).k(f2));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f546y = hVar2;
        hVar2.h();
    }

    public void z(boolean z2) {
        View view;
        View view2;
        g.h hVar = this.f546y;
        if (hVar != null) {
            hVar.a();
        }
        this.e.setVisibility(0);
        if (this.s == 0 && (this.f547z || z2)) {
            this.e.setTranslationY(0.0f);
            float f2 = -this.e.getHeight();
            if (z2) {
                int[] iArr = {0, 0};
                this.e.getLocationInWindow(iArr);
                f2 -= iArr[1];
            }
            this.e.setTranslationY(f2);
            g.h hVar2 = new g.h();
            j1 j1VarK = q0.d(this.e).k(0.0f);
            j1VarK.i(this.D);
            hVar2.c(j1VarK);
            if (this.f545t && (view2 = this.f541h) != null) {
                view2.setTranslationY(f2);
                hVar2.c(q0.d(this.f541h).k(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f546y = hVar2;
            hVar2.h();
        } else {
            this.e.setAlpha(1.0f);
            this.e.setTranslationY(0.0f);
            if (this.f545t && (view = this.f541h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f538d;
        if (actionBarOverlayLayout != null) {
            q0.W(actionBarOverlayLayout);
        }
    }

    public s(Dialog dialog) {
        D(dialog.getWindow().getDecorView());
    }
}
