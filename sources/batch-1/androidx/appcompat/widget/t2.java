package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$drawable;
import androidx.appcompat.R$id;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class t2 implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f983d;
    private Drawable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f986h;
    CharSequence i;
    private CharSequence j;
    private CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f987l;
    boolean m;
    private e n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f988o;
    private int p;
    private Drawable q;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.a f989a;

        a() {
            this.f989a = new h.a(t2.this.f980a.getContext(), 0, R.id.home, 0, 0, t2.this.i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t2 t2Var = t2.this;
            Window.Callback callback = t2Var.f987l;
            if (callback == null || !t2Var.m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f989a);
        }
    }

    class b extends androidx.core.view.l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f991a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f992b;

        @Override // androidx.core.view.l1, androidx.core.view.k1
        public void a(View view) {
            this.f991a = true;
        }

        b(int i) {
            this.f992b = i;
        }

        @Override // androidx.core.view.k1
        public void b(View view) {
            if (this.f991a) {
                return;
            }
            t2.this.f980a.setVisibility(this.f992b);
        }

        @Override // androidx.core.view.l1, androidx.core.view.k1
        public void c(View view) {
            t2.this.f980a.setVisibility(0);
        }
    }

    public t2(Toolbar toolbar, boolean z2) {
        this(toolbar, z2, R$string.abc_action_bar_up_description, R$drawable.abc_ic_ab_back_material);
    }

    public void D(CharSequence charSequence) {
        this.f986h = true;
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.m1
    public void c() {
        this.m = true;
    }

    @Override // androidx.appcompat.widget.m1
    public void q(boolean z2) {
    }

    @Override // androidx.appcompat.widget.m1
    public void setIcon(int i) {
        setIcon(i != 0 ? e.b.d(getContext(), i) : null);
    }

    public t2(Toolbar toolbar, boolean z2, int i, int i2) {
        Drawable drawable;
        this.f988o = 0;
        this.p = 0;
        this.f980a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.f986h = this.i != null;
        this.f985g = toolbar.getNavigationIcon();
        s2 s2VarU = s2.u(toolbar.getContext(), null, R$styleable.f388a, R$attr.actionBarStyle, 0);
        this.q = s2VarU.f(R$styleable.ActionBar_homeAsUpIndicator);
        if (z2) {
            CharSequence charSequenceO = s2VarU.o(R$styleable.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceO)) {
                D(charSequenceO);
            }
            CharSequence charSequenceO2 = s2VarU.o(R$styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceO2)) {
                C(charSequenceO2);
            }
            Drawable drawableF = s2VarU.f(R$styleable.ActionBar_logo);
            if (drawableF != null) {
                y(drawableF);
            }
            Drawable drawableF2 = s2VarU.f(R$styleable.ActionBar_icon);
            if (drawableF2 != null) {
                setIcon(drawableF2);
            }
            if (this.f985g == null && (drawable = this.q) != null) {
                B(drawable);
            }
            k(s2VarU.j(R$styleable.ActionBar_displayOptions, 0));
            int iM = s2VarU.m(R$styleable.ActionBar_customNavigationLayout, 0);
            if (iM != 0) {
                w(LayoutInflater.from(this.f980a.getContext()).inflate(iM, (ViewGroup) this.f980a, false));
                k(this.f981b | 16);
            }
            int iL = s2VarU.l(R$styleable.ActionBar_height, 0);
            if (iL > 0) {
                ViewGroup.LayoutParams layoutParams = this.f980a.getLayoutParams();
                layoutParams.height = iL;
                this.f980a.setLayoutParams(layoutParams);
            }
            int iD = s2VarU.d(R$styleable.ActionBar_contentInsetStart, -1);
            int iD2 = s2VarU.d(R$styleable.ActionBar_contentInsetEnd, -1);
            if (iD >= 0 || iD2 >= 0) {
                this.f980a.H(Math.max(iD, 0), Math.max(iD2, 0));
            }
            int iM2 = s2VarU.m(R$styleable.ActionBar_titleTextStyle, 0);
            if (iM2 != 0) {
                Toolbar toolbar2 = this.f980a;
                toolbar2.K(toolbar2.getContext(), iM2);
            }
            int iM3 = s2VarU.m(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (iM3 != 0) {
                Toolbar toolbar3 = this.f980a;
                toolbar3.J(toolbar3.getContext(), iM3);
            }
            int iM4 = s2VarU.m(R$styleable.ActionBar_popupTheme, 0);
            if (iM4 != 0) {
                this.f980a.setPopupTheme(iM4);
            }
        } else {
            this.f981b = v();
        }
        s2VarU.v();
        x(i);
        this.k = this.f980a.getNavigationContentDescription();
        this.f980a.setNavigationOnClickListener(new a());
    }

    private void E(CharSequence charSequence) {
        this.i = charSequence;
        if ((this.f981b & 8) != 0) {
            this.f980a.setTitle(charSequence);
        }
    }

    private void F() {
        if ((this.f981b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.f980a.setNavigationContentDescription(this.p);
            } else {
                this.f980a.setNavigationContentDescription(this.k);
            }
        }
    }

    private void G() {
        if ((this.f981b & 4) == 0) {
            this.f980a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f980a;
        Drawable drawable = this.f985g;
        if (drawable == null) {
            drawable = this.q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void H() {
        Drawable drawable;
        int i = this.f981b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f984f) == null) {
            drawable = this.e;
        }
        this.f980a.setLogo(drawable);
    }

    private int v() {
        if (this.f980a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.f980a.getNavigationIcon();
        return 15;
    }

    public void A(CharSequence charSequence) {
        this.k = charSequence;
        F();
    }

    public void B(Drawable drawable) {
        this.f985g = drawable;
        G();
    }

    public void C(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.f981b & 8) != 0) {
            this.f980a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.m1
    public void a(Menu menu, androidx.appcompat.view.menu.j.a aVar) {
        if (this.n == null) {
            e eVar = new e(this.f980a.getContext());
            this.n = eVar;
            eVar.p(R$id.action_menu_presenter);
        }
        this.n.f(aVar);
        this.f980a.I((androidx.appcompat.view.menu.e) menu, this.n);
    }

    @Override // androidx.appcompat.widget.m1
    public boolean b() {
        return this.f980a.A();
    }

    @Override // androidx.appcompat.widget.m1
    public void collapseActionView() {
        this.f980a.e();
    }

    @Override // androidx.appcompat.widget.m1
    public boolean d() {
        return this.f980a.d();
    }

    @Override // androidx.appcompat.widget.m1
    public boolean e() {
        return this.f980a.z();
    }

    @Override // androidx.appcompat.widget.m1
    public boolean f() {
        return this.f980a.w();
    }

    @Override // androidx.appcompat.widget.m1
    public boolean g() {
        return this.f980a.N();
    }

    @Override // androidx.appcompat.widget.m1
    public Context getContext() {
        return this.f980a.getContext();
    }

    @Override // androidx.appcompat.widget.m1
    public CharSequence getTitle() {
        return this.f980a.getTitle();
    }

    @Override // androidx.appcompat.widget.m1
    public void h() {
        this.f980a.f();
    }

    @Override // androidx.appcompat.widget.m1
    public void i(j2 j2Var) {
        View view = this.f982c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f980a;
            if (parent == toolbar) {
                toolbar.removeView(this.f982c);
            }
        }
        this.f982c = j2Var;
        if (j2Var == null || this.f988o != 2) {
            return;
        }
        this.f980a.addView(j2Var, 0);
        Toolbar.e eVar = (Toolbar.e) this.f982c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) eVar).width = -2;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        eVar.f454a = 8388691;
        j2Var.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.m1
    public boolean j() {
        return this.f980a.v();
    }

    @Override // androidx.appcompat.widget.m1
    public void k(int i) {
        View view;
        int i2 = this.f981b ^ i;
        this.f981b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    F();
                }
                G();
            }
            if ((i2 & 3) != 0) {
                H();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f980a.setTitle(this.i);
                    this.f980a.setSubtitle(this.j);
                } else {
                    this.f980a.setTitle((CharSequence) null);
                    this.f980a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f983d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f980a.addView(view);
            } else {
                this.f980a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.m1
    public void l(int i) {
        y(i != 0 ? e.b.d(getContext(), i) : null);
    }

    @Override // androidx.appcompat.widget.m1
    public int m() {
        return this.f988o;
    }

    @Override // androidx.appcompat.widget.m1
    public androidx.core.view.j1 n(int i, long j) {
        return androidx.core.view.q0.d(this.f980a).a(i == 0 ? 1.0f : 0.0f).d(j).f(new b(i));
    }

    @Override // androidx.appcompat.widget.m1
    public void o(int i) {
        this.f980a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.m1
    public ViewGroup p() {
        return this.f980a;
    }

    @Override // androidx.appcompat.widget.m1
    public int r() {
        return this.f981b;
    }

    @Override // androidx.appcompat.widget.m1
    public void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.m1
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        H();
    }

    @Override // androidx.appcompat.widget.m1
    public void setWindowCallback(Window.Callback callback) {
        this.f987l = callback;
    }

    @Override // androidx.appcompat.widget.m1
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f986h) {
            return;
        }
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.m1
    public void t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.m1
    public void u(boolean z2) {
        this.f980a.setCollapsible(z2);
    }

    public void w(View view) {
        View view2 = this.f983d;
        if (view2 != null && (this.f981b & 16) != 0) {
            this.f980a.removeView(view2);
        }
        this.f983d = view;
        if (view == null || (this.f981b & 16) == 0) {
            return;
        }
        this.f980a.addView(view);
    }

    public void x(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.f980a.getNavigationContentDescription())) {
            z(this.p);
        }
    }

    public void y(Drawable drawable) {
        this.f984f = drawable;
        H();
    }

    public void z(int i) {
        A(i == 0 ? null : getContext().getString(i));
    }
}
