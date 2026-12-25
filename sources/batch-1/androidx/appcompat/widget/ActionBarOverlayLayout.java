package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements l1, androidx.core.view.h0, androidx.core.view.f0, androidx.core.view.g0 {
    static final int[] F = {R$attr.actionBarSize, R.attr.windowContentOverlay};
    ViewPropertyAnimator A;
    final AnimatorListenerAdapter B;
    private final Runnable C;
    private final Runnable D;
    private final androidx.core.view.i0 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarContainer f693d;
    private m1 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f696h;
    private boolean i;
    private boolean j;
    boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f697l;
    private int m;
    private final Rect n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f698o;
    private final Rect p;
    private final Rect q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f699r;
    private final Rect s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f700t;
    private androidx.core.view.o1 u;
    private androidx.core.view.o1 v;
    private androidx.core.view.o1 w;
    private androidx.core.view.o1 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f701y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private OverScroller f702z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.k = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f693d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f693d.animate().translationY(-ActionBarOverlayLayout.this.f693d.getHeight()).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z2);

        void d();

        void e();

        void f(int i);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i, int i2) {
            super(i, i2);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.h0
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.h0
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setIcon(int i) {
        z();
        this.e.setIcon(i);
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    private boolean B(float f2) {
        this.f702z.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f702z.getFinalY() > this.f693d.getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m1 t(View view) {
        if (view instanceof m1) {
            return (m1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        z();
        boolean zQ = q(this.f693d, rect, true, true, false, true);
        this.q.set(rect);
        z2.a(this, this.q, this.n);
        if (!this.f699r.equals(this.q)) {
            this.f699r.set(this.q);
            zQ = true;
        }
        if (!this.f698o.equals(this.n)) {
            this.f698o.set(this.n);
            zQ = true;
        }
        if (zQ) {
            requestLayout();
        }
        return true;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f693d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.E.a();
    }

    @Override // androidx.core.view.f0
    public void k(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.view.f0
    public boolean l(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // androidx.core.view.f0
    public void m(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // androidx.core.view.f0
    public void n(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.f0
    public void o(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.h0
    public boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (!this.j || !z2) {
            return false;
        }
        if (B(f3)) {
            p();
        } else {
            A();
        }
        this.k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.h0
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f697l + i2;
        this.f697l = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.h0
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.E.b(view, view2, i);
        this.f697l = getActionBarHideOffset();
        u();
        d dVar = this.f701y;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.h0
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f693d.getVisibility() != 0) {
            return false;
        }
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.h0
    public void onStopNestedScroll(View view) {
        if (this.j && !this.k) {
            if (this.f697l <= this.f693d.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.f701y;
        if (dVar != null) {
            dVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f701y = dVar;
        if (getWindowToken() != null) {
            this.f701y.f(this.f691b);
            int i = this.m;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                androidx.core.view.q0.W(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.i = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.j) {
            this.j = z2;
            if (z2) {
                return;
            }
            u();
            setActionBarHideOffset(0);
        }
    }

    public void setOverlayMode(boolean z2) {
        this.f696h = z2;
        this.f695g = z2 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    void u() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f696h;
    }

    void z() {
        if (this.f692c == null) {
            this.f692c = (ContentFrameLayout) findViewById(R$id.action_bar_activity_content);
            this.f693d = (ActionBarContainer) findViewById(R$id.action_bar_container);
            this.e = t(findViewById(R$id.action_bar));
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f691b = 0;
        this.n = new Rect();
        this.f698o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        this.f699r = new Rect();
        this.s = new Rect();
        this.f700t = new Rect();
        androidx.core.view.o1 o1Var = androidx.core.view.o1.f1271b;
        this.u = o1Var;
        this.v = o1Var;
        this.w = o1Var;
        this.x = o1Var;
        this.B = new a();
        this.C = new b();
        this.D = new c();
        v(context);
        this.E = new androidx.core.view.i0(this);
    }

    private void A() {
        u();
        this.C.run();
    }

    private void p() {
        u();
        this.D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    private boolean q(View view, Rect rect, boolean z2, boolean z3, boolean z5, boolean z6) {
        boolean z7;
        e eVar = (e) view.getLayoutParams();
        if (z2) {
            int i = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i2 = rect.left;
            if (i != i2) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i2;
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            z7 = false;
        }
        if (z3) {
            int i3 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i4 = rect.top;
            if (i3 != i4) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i4;
                z7 = true;
            }
        }
        if (z6) {
            int i5 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i6 = rect.right;
            if (i5 != i6) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i6;
                z7 = true;
            }
        }
        if (z5) {
            int i7 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i8;
                return true;
            }
        }
        return z7;
    }

    private void v(Context context) {
        boolean z2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(F);
        boolean z3 = false;
        this.f690a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f694f = drawable;
        if (drawable == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        setWillNotDraw(z2);
        typedArrayObtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z3 = true;
        }
        this.f695g = z3;
        this.f702z = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.D, 600L);
    }

    private void y() {
        u();
        postDelayed(this.C, 600L);
    }

    @Override // androidx.appcompat.widget.l1
    public void a(Menu menu, androidx.appcompat.view.menu.j.a aVar) {
        z();
        this.e.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.l1
    public boolean b() {
        z();
        return this.e.b();
    }

    @Override // androidx.appcompat.widget.l1
    public void c() {
        z();
        this.e.c();
    }

    @Override // androidx.appcompat.widget.l1
    public boolean d() {
        z();
        return this.e.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int bottom;
        super.draw(canvas);
        if (this.f694f != null && !this.f695g) {
            if (this.f693d.getVisibility() == 0) {
                bottom = (int) (this.f693d.getBottom() + this.f693d.getTranslationY() + 0.5f);
            } else {
                bottom = 0;
            }
            this.f694f.setBounds(0, bottom, getWidth(), this.f694f.getIntrinsicHeight() + bottom);
            this.f694f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.l1
    public boolean e() {
        z();
        return this.e.e();
    }

    @Override // androidx.appcompat.widget.l1
    public boolean f() {
        z();
        return this.e.f();
    }

    @Override // androidx.appcompat.widget.l1
    public boolean g() {
        z();
        return this.e.g();
    }

    public CharSequence getTitle() {
        z();
        return this.e.getTitle();
    }

    @Override // androidx.appcompat.widget.l1
    public void h(int i) {
        z();
        if (i != 2) {
            if (i != 5) {
                if (i == 109) {
                    setOverlayMode(true);
                    return;
                }
                return;
            }
            this.e.t();
            return;
        }
        this.e.s();
    }

    @Override // androidx.appcompat.widget.l1
    public void i() {
        z();
        this.e.h();
    }

    @Override // androidx.core.view.g0
    public void j(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        k(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        androidx.core.view.o1 o1VarV = androidx.core.view.o1.v(windowInsets, this);
        boolean zQ = q(this.f693d, new Rect(o1VarV.i(), o1VarV.k(), o1VarV.j(), o1VarV.h()), true, true, false, true);
        androidx.core.view.q0.e(this, o1VarV, this.n);
        Rect rect = this.n;
        androidx.core.view.o1 o1VarL = o1VarV.l(rect.left, rect.top, rect.right, rect.bottom);
        this.u = o1VarL;
        boolean z2 = true;
        if (!this.v.equals(o1VarL)) {
            this.v = this.u;
            zQ = true;
        }
        if (!this.f698o.equals(this.n)) {
            this.f698o.set(this.n);
        } else {
            z2 = zQ;
        }
        if (z2) {
            requestLayout();
        }
        return o1VarV.a().c().b().t();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        androidx.core.view.q0.W(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        boolean z2;
        int measuredHeight;
        z();
        measureChildWithMargins(this.f693d, i, 0, i2, 0);
        e eVar = (e) this.f693d.getLayoutParams();
        int iMax = Math.max(0, this.f693d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f693d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f693d.getMeasuredState());
        if ((androidx.core.view.q0.E(this) & 256) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            measuredHeight = this.f690a;
            if (this.i && this.f693d.getTabContainer() != null) {
                measuredHeight += this.f690a;
            }
        } else {
            measuredHeight = this.f693d.getVisibility() != 8 ? this.f693d.getMeasuredHeight() : 0;
        }
        this.p.set(this.n);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            this.w = this.u;
        } else {
            this.s.set(this.q);
        }
        if (!this.f696h && !z2) {
            Rect rect = this.p;
            rect.top += measuredHeight;
            rect.bottom += 0;
            if (i3 >= 21) {
                this.w = this.w.l(0, measuredHeight, 0, 0);
            }
        } else if (i3 >= 21) {
            this.w = new androidx.core.view.o1.b(this.w).c(p.g.b(this.w.i(), this.w.k() + measuredHeight, this.w.j(), this.w.h() + 0)).a();
        } else {
            Rect rect2 = this.s;
            rect2.top += measuredHeight;
            rect2.bottom += 0;
        }
        q(this.f692c, this.p, true, true, true, true);
        if (i3 >= 21 && !this.x.equals(this.w)) {
            androidx.core.view.o1 o1Var = this.w;
            this.x = o1Var;
            androidx.core.view.q0.f(this.f692c, o1Var);
        } else if (i3 < 21 && !this.f700t.equals(this.s)) {
            this.f700t.set(this.s);
            this.f692c.a(this.s);
        }
        measureChildWithMargins(this.f692c, i, 0, i2, 0);
        e eVar2 = (e) this.f692c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f692c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f692c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f692c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        boolean z2;
        super.onWindowSystemUiVisibilityChanged(i);
        z();
        int i2 = this.m ^ i;
        this.m = i;
        boolean z3 = false;
        if ((i & 4) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 256) != 0) {
            z3 = true;
        }
        d dVar = this.f701y;
        if (dVar != null) {
            dVar.c(!z3);
            if (!z2 && z3) {
                this.f701y.d();
            } else {
                this.f701y.a();
            }
        }
        if ((i2 & 256) != 0 && this.f701y != null) {
            androidx.core.view.q0.W(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f691b = i;
        d dVar = this.f701y;
        if (dVar != null) {
            dVar.f(i);
        }
    }

    public void setActionBarHideOffset(int i) {
        u();
        this.f693d.setTranslationY(-Math.max(0, Math.min(i, this.f693d.getHeight())));
    }

    public void setIcon(Drawable drawable) {
        z();
        this.e.setIcon(drawable);
    }

    public void setLogo(int i) {
        z();
        this.e.l(i);
    }

    @Override // androidx.appcompat.widget.l1
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.l1
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.e.setWindowTitle(charSequence);
    }
}
