package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.R$string;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g implements r.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f644d;
    private CharSequence e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f647h;
    private char j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f648l;
    e n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f649o;
    private Runnable p;
    private MenuItem.OnMenuItemClickListener q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f650r;
    private CharSequence s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f653z;
    private int i = 4096;
    private int k = 4096;
    private int m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f651t = null;
    private PorterDuff.Mode u = null;
    private boolean v = false;
    private boolean w = false;
    private boolean x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f652y = 16;
    private boolean D = false;

    class a implements androidx.core.view.b.InterfaceC0020b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0020b
        public void onActionProviderVisibilityChanged(boolean z2) {
            g gVar = g.this;
            gVar.n.J(gVar);
        }
    }

    private static void d(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        if (this.j == c2) {
            return this;
        }
        this.j = Character.toLowerCase(c2);
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.m = 0;
        this.f648l = drawable;
        this.x = true;
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        if (this.f647h == c2) {
            return this;
        }
        this.f647h = c2;
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3) {
        this.f647h = c2;
        this.j = Character.toLowerCase(c3);
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.e = charSequence;
        this.n.K(false);
        m mVar = this.f649o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.x && (this.v || this.w)) {
            drawable = q.k.p(drawable).mutate();
            if (this.v) {
                q.k.n(drawable, this.f651t);
            }
            if (this.w) {
                q.k.o(drawable, this.u);
            }
            this.x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f653z & 4) == 4;
    }

    @Override // r.b
    public r.b a(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.n.K(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    @Override // r.b
    public androidx.core.view.b b() {
        return this.B;
    }

    public void c() {
        this.n.I(this);
    }

    @Override // r.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f653z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.n.f(this);
        }
        return false;
    }

    public int f() {
        return this.f644d;
    }

    char g() {
        return this.n.G() ? this.j : this.f647h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // r.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.A = viewD;
        return viewD;
    }

    @Override // r.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // r.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f650r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f642b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f648l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.m == 0) {
            return null;
        }
        Drawable drawableD = e.b.d(this.n.u(), this.m);
        this.m = 0;
        this.f648l = drawableD;
        return e(drawableD);
    }

    @Override // r.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f651t;
    }

    @Override // r.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f646g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f641a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // r.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f647h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f643c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f649o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f645f;
        return charSequence != null ? charSequence : this.e;
    }

    @Override // r.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.s;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f649o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.b()) ? getTitle() : getTitleCondensed();
    }

    @Override // r.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f652y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f652y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f652y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        if (bVar == null || !bVar.g()) {
            return (this.f652y & 8) == 0;
        }
        return (this.f652y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f653z & 8) == 0) {
            return false;
        }
        if (this.A == null && (bVar = this.B) != null) {
            this.A = bVar.d(this);
        }
        return this.A != null;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f646g != null) {
            try {
                this.n.u().startActivity(this.f646g);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.e();
    }

    public boolean l() {
        return (this.f652y & 32) == 32;
    }

    public boolean m() {
        return (this.f652y & 4) != 0;
    }

    public boolean n() {
        return (this.f653z & 1) == 1;
    }

    public boolean o() {
        return (this.f653z & 2) == 2;
    }

    @Override // r.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public r.b setActionView(int i) {
        Context contextU = this.n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // r.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public r.b setActionView(View view) {
        int i;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i = this.f641a) > 0) {
            view.setId(i);
        }
        this.n.I(this);
        return this;
    }

    public void r(boolean z2) {
        this.D = z2;
        this.n.K(false);
    }

    void s(boolean z2) {
        int i = this.f652y;
        int i2 = (z2 ? 2 : 0) | (i & (-3));
        this.f652y = i2;
        if (i != i2) {
            this.n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z2) {
        int i = this.f652y;
        int i2 = (z2 ? 1 : 0) | (i & (-2));
        this.f652y = i2;
        if (i != i2) {
            this.n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z2) {
        if ((this.f652y & 4) != 0) {
            this.n.T(this);
        } else {
            s(z2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public r.b setContentDescription(CharSequence charSequence) {
        this.f650r = charSequence;
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f652y |= 16;
        } else {
            this.f652y &= -17;
        }
        this.n.K(false);
        return this;
    }

    @Override // r.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f651t = colorStateList;
        this.v = true;
        this.x = true;
        this.n.K(false);
        return this;
    }

    @Override // r.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.u = mode;
        this.w = true;
        this.x = true;
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f646g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.q = onMenuItemClickListener;
        return this;
    }

    @Override // r.b, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f653z = i;
        this.n.I(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f645f = charSequence;
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public r.b setTooltipText(CharSequence charSequence) {
        this.s = charSequence;
        this.n.K(false);
        return this;
    }

    public void t(boolean z2) {
        this.f652y = (z2 ? 4 : 0) | (this.f652y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z2) {
        if (z2) {
            this.f652y |= 32;
        } else {
            this.f652y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    public void x(m mVar) {
        this.f649o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z2) {
        int i = this.f652y;
        int i2 = (z2 ? 0 : 8) | (i & (-9));
        this.f652y = i2;
        return i != i2;
    }

    public boolean z() {
        return this.n.A();
    }

    g(e eVar, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.n = eVar;
        this.f641a = i2;
        this.f642b = i;
        this.f643c = i3;
        this.f644d = i4;
        this.e = charSequence;
        this.f653z = i5;
    }

    @Override // r.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionExpand(this)) {
            return false;
        }
        return this.n.k(this);
    }

    String h() {
        int i;
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(R$string.abc_prepend_shortcut_label));
        }
        if (this.n.G()) {
            i = this.k;
        } else {
            i = this.i;
        }
        d(sb, i, 65536, resources.getString(R$string.abc_menu_meta_shortcut_label));
        d(sb, i, 4096, resources.getString(R$string.abc_menu_ctrl_shortcut_label));
        d(sb, i, 2, resources.getString(R$string.abc_menu_alt_shortcut_label));
        d(sb, i, 1, resources.getString(R$string.abc_menu_shift_shortcut_label));
        d(sb, i, 4, resources.getString(R$string.abc_menu_sym_shortcut_label));
        d(sb, i, 8, resources.getString(R$string.abc_menu_function_shortcut_label));
        if (cG != '\b') {
            if (cG != '\n') {
                if (cG != ' ') {
                    sb.append(cG);
                } else {
                    sb.append(resources.getString(R$string.abc_menu_space_shortcut_label));
                }
            } else {
                sb.append(resources.getString(R$string.abc_menu_enter_shortcut_label));
            }
        } else {
            sb.append(resources.getString(R$string.abc_menu_delete_shortcut_label));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z2) {
        if (y(z2)) {
            this.n.J(this);
        }
        return this;
    }

    @Override // r.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public r.b setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // r.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i) {
        if (this.j == c2 && this.k == i) {
            return this;
        }
        this.j = Character.toLowerCase(c2);
        this.k = KeyEvent.normalizeMetaState(i);
        this.n.K(false);
        return this;
    }

    @Override // r.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i) {
        if (this.f647h == c2 && this.i == i) {
            return this;
        }
        this.f647h = c2;
        this.i = KeyEvent.normalizeMetaState(i);
        this.n.K(false);
        return this;
    }

    @Override // r.b, android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3, int i, int i2) {
        this.f647h = c2;
        this.i = KeyEvent.normalizeMetaState(i);
        this.j = Character.toLowerCase(c3);
        this.k = KeyEvent.normalizeMetaState(i2);
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f648l = null;
        this.m = i;
        this.x = true;
        this.n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.n.u().getString(i));
    }
}
