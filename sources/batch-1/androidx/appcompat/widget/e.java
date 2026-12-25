package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e extends androidx.appcompat.view.menu.a implements androidx.core.view.b.a {
    c A;
    private b B;
    final f C;
    int D;
    d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f828l;
    private boolean m;
    private boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f829o;
    private int p;
    private int q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f830r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f831t;
    private boolean u;
    private boolean v;
    private int w;
    private final SparseBooleanArray x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    C0012e f832y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    a f833z;

    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, R$attr.actionOverflowMenuStyle);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = e.this.k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) e.this).i : view2);
            }
            j(e.this.C);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            e eVar = e.this;
            eVar.f833z = null;
            eVar.D = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public h.e a() {
            a aVar = e.this.f833z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0012e f835a;

        public c(C0012e c0012e) {
            this.f835a = c0012e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) e.this).f583c != null) {
                ((androidx.appcompat.view.menu.a) e.this).f583c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) e.this).i;
            if (view != null && view.getWindowToken() != null && this.f835a.m()) {
                e.this.f832y = this.f835a;
            }
            e.this.A = null;
        }
    }

    private class d extends r implements ActionMenuView.a {

        class a extends s1 {
            final /* synthetic */ e j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, e eVar) {
                super(view);
                this.j = eVar;
            }

            @Override // androidx.appcompat.widget.s1
            public h.e b() {
                C0012e c0012e = e.this.f832y;
                if (c0012e == null) {
                    return null;
                }
                return c0012e.c();
            }

            @Override // androidx.appcompat.widget.s1
            public boolean c() {
                e.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.s1
            public boolean d() {
                e eVar = e.this;
                if (eVar.A != null) {
                    return false;
                }
                eVar.B();
                return true;
            }
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean e() {
            return false;
        }

        public d(Context context) {
            super(context, null, R$attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            v2.a(this, getContentDescription());
            setOnTouchListener(new a(this, e.this));
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            e.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                q.k.k(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.e$e, reason: collision with other inner class name */
    private class C0012e extends androidx.appcompat.view.menu.i {
        public C0012e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z2) {
            super(context, eVar, view, z2, R$attr.actionOverflowMenuStyle);
            h(8388613);
            j(e.this.C);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) e.this).f583c != null) {
                ((androidx.appcompat.view.menu.a) e.this).f583c.close();
            }
            e.this.f832y = null;
            super.e();
        }
    }

    private class f implements androidx.appcompat.view.menu.j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            androidx.appcompat.view.menu.j.a aVarM = e.this.m();
            if (aVarM != null) {
                aVarM.a(eVar, z2);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) e.this).f583c) {
                return false;
            }
            e.this.D = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            androidx.appcompat.view.menu.j.a aVarM = e.this.m();
            if (aVarM != null) {
                return aVarM.b(eVar);
            }
            return false;
        }
    }

    @Override // androidx.appcompat.view.menu.a
    public void j(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.k.a aVar) {
        aVar.c(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.i);
        if (this.B == null) {
            this.B = new b();
        }
        actionMenuItemView.setPopupCallback(this.B);
    }

    public e(Context context) {
        super(context, R$layout.abc_action_menu_layout, R$layout.abc_action_menu_item_layout);
        this.x = new SparseBooleanArray();
        this.C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof androidx.appcompat.view.menu.k.a) && ((androidx.appcompat.view.menu.k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.m) {
            return this.f828l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        c cVar = this.A;
        if (cVar != null && (obj = this.i) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.A = null;
            return true;
        }
        C0012e c0012e = this.f832y;
        if (c0012e == null) {
            return false;
        }
        c0012e.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f833z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.A != null || E();
    }

    public boolean E() {
        C0012e c0012e = this.f832y;
        return c0012e != null && c0012e.d();
    }

    public void F(Configuration configuration) {
        if (!this.s) {
            this.f830r = g.a.b(this.f582b).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f583c;
        if (eVar != null) {
            eVar.K(true);
        }
    }

    public void G(boolean z2) {
        this.v = z2;
    }

    public void H(ActionMenuView actionMenuView) {
        this.i = actionMenuView;
        actionMenuView.b(this.f583c);
    }

    public void I(Drawable drawable) {
        d dVar = this.k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.m = true;
            this.f828l = drawable;
        }
    }

    public void J(boolean z2) {
        this.n = z2;
        this.f829o = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.n || E() || (eVar = this.f583c) == null || this.i == null || this.A != null || eVar.z().isEmpty()) {
            return false;
        }
        c cVar = new c(new C0012e(this.f582b, this.f583c, this.k, true));
        this.A = cVar;
        ((View) this.i).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        ArrayList<androidx.appcompat.view.menu.g> arrayListE;
        int size;
        int i;
        int iJ;
        e eVar = this;
        androidx.appcompat.view.menu.e eVar2 = eVar.f583c;
        View view = null;
        int i2 = 0;
        if (eVar2 != null) {
            arrayListE = eVar2.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i3 = eVar.f830r;
        int i4 = eVar.q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) eVar.i;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            androidx.appcompat.view.menu.g gVar = arrayListE.get(i7);
            if (gVar.o()) {
                i5++;
            } else if (gVar.n()) {
                i6++;
            } else {
                z2 = true;
            }
            if (eVar.v && gVar.isActionViewExpanded()) {
                i3 = 0;
            }
        }
        if (eVar.n && (z2 || i6 + i5 > i3)) {
            i3--;
        }
        int i8 = i3 - i5;
        SparseBooleanArray sparseBooleanArray = eVar.x;
        sparseBooleanArray.clear();
        if (eVar.f831t) {
            int i9 = eVar.w;
            iJ = i4 / i9;
            i = i9 + ((i4 % i9) / iJ);
        } else {
            i = 0;
            iJ = 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            androidx.appcompat.view.menu.g gVar2 = arrayListE.get(i10);
            if (gVar2.o()) {
                View viewN = eVar.n(gVar2, view, viewGroup);
                if (eVar.f831t) {
                    iJ -= ActionMenuView.J(viewN, i, iJ, iMakeMeasureSpec, i2);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
            } else {
                if (gVar2.n()) {
                    int groupId2 = gVar2.getGroupId();
                    boolean z3 = sparseBooleanArray.get(groupId2);
                    boolean z5 = (i8 > 0 || z3) && i4 > 0 && (!eVar.f831t || iJ > 0);
                    boolean z6 = z5;
                    if (z5) {
                        View viewN2 = eVar.n(gVar2, null, viewGroup);
                        if (eVar.f831t) {
                            int iJ2 = ActionMenuView.J(viewN2, i, iJ, iMakeMeasureSpec, 0);
                            iJ -= iJ2;
                            if (iJ2 == 0) {
                                z6 = false;
                            }
                        } else {
                            viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        }
                        boolean z7 = z6;
                        int measuredWidth2 = viewN2.getMeasuredWidth();
                        i4 -= measuredWidth2;
                        if (i11 == 0) {
                            i11 = measuredWidth2;
                        }
                        z5 = z7 & (!eVar.f831t ? i4 + i11 <= 0 : i4 < 0);
                    }
                    if (z5 && groupId2 != 0) {
                        sparseBooleanArray.put(groupId2, true);
                    } else if (z3) {
                        sparseBooleanArray.put(groupId2, false);
                        for (int i12 = 0; i12 < i10; i12++) {
                            androidx.appcompat.view.menu.g gVar3 = arrayListE.get(i12);
                            if (gVar3.getGroupId() == groupId2) {
                                if (gVar3.l()) {
                                    i8++;
                                }
                                gVar3.u(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    gVar2.u(z5);
                } else {
                    size = size;
                    gVar2.u(false);
                }
                i10++;
                view = null;
                eVar = this;
                size = size;
                i2 = 0;
            }
            i10++;
            view = null;
            eVar = this;
            size = size;
            i2 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.i;
        androidx.appcompat.view.menu.k kVarO = super.o(viewGroup);
        if (kVar != kVarO) {
            ((ActionMenuView) kVarO).setPresenter(this);
        }
        return kVarO;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
        y();
        super.a(eVar, z2);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void b(boolean z2) {
        ArrayList<androidx.appcompat.view.menu.g> arrayListZ;
        super.b(z2);
        ((View) this.i).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f583c;
        boolean z3 = false;
        if (eVar != null) {
            ArrayList<androidx.appcompat.view.menu.g> arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i = 0; i < size; i++) {
                androidx.core.view.b bVarB = arrayListS.get(i).b();
                if (bVarB != null) {
                    bVarB.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f583c;
        if (eVar2 != null) {
            arrayListZ = eVar2.z();
        } else {
            arrayListZ = null;
        }
        if (this.n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z3 = !arrayListZ.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.k == null) {
                this.k = new d(this.f581a);
            }
            ViewGroup viewGroup = (ViewGroup) this.k.getParent();
            if (viewGroup != this.i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.i;
                actionMenuView.addView(this.k, actionMenuView.D());
            }
        } else {
            d dVar = this.k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.k);
                }
            }
        }
        ((ActionMenuView) this.i).setOverflowReserved(this.n);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void g(Context context, androidx.appcompat.view.menu.e eVar) {
        super.g(context, eVar);
        Resources resources = context.getResources();
        g.a aVarB = g.a.b(context);
        if (!this.f829o) {
            this.n = aVarB.h();
        }
        if (!this.u) {
            this.p = aVarB.c();
        }
        if (!this.s) {
            this.f830r = aVarB.d();
        }
        int measuredWidth = this.p;
        if (this.n) {
            if (this.k == null) {
                d dVar = new d(this.f581a);
                this.k = dVar;
                if (this.m) {
                    dVar.setImageDrawable(this.f828l);
                    this.f828l = null;
                    this.m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.k.getMeasuredWidth();
        } else {
            this.k = null;
        }
        this.q = measuredWidth;
        this.w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean i(androidx.appcompat.view.menu.m mVar) {
        boolean z2 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.e0() != this.f583c) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.e0();
        }
        View viewZ = z(mVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.D = mVar.getItem().getItemId();
        int size = mVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = mVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z2 = true;
                break;
            }
        }
        a aVar = new a(this.f582b, mVar, viewZ);
        this.f833z = aVar;
        aVar.g(z2);
        this.f833z.k();
        super.i(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.k) {
            return false;
        }
        return super.l(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        int i;
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        if (gVar.isActionViewExpanded()) {
            i = 8;
        } else {
            i = 0;
        }
        actionView.setVisibility(i);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
