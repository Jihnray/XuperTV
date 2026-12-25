package com.open.leanback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.open.leanback.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a extends RecyclerView {
    final GridLayoutManager a;
    private boolean b;
    private boolean c;
    private RecyclerView.m d;
    private g e;
    private c f;
    RecyclerView.x g;
    private h h;
    private f i;
    private d j;
    private int k;
    int l;

    /* JADX INFO: renamed from: com.open.leanback.widget.a$a, reason: collision with other inner class name */
    class C0005a implements RecyclerView.x {
        C0005a() {
        }

        public void a(RecyclerView.f0 f0Var) {
            a.this.a.u0(f0Var);
            RecyclerView.x xVar = a.this.g;
            if (xVar != null) {
                xVar.a(f0Var);
            }
        }
    }

    class b extends RecyclerView.u {
        b() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i != 0) {
                if ((i == 1 || i == 2) && a.this.i != null) {
                    a.this.i.c();
                    return;
                }
                return;
            }
            if (a.this.i != null) {
                a.this.i.a();
            }
            if (a.this.j == null || a.this.getLastVisiblePosition() < a.this.getAdapter().getItemCount() - a.this.k) {
                return;
            }
            a.this.j.onLoadMore();
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (a.this.i != null) {
                a.this.i.b();
            }
        }
    }

    public interface c {
        boolean a(KeyEvent keyEvent);
    }

    public interface d {
        void onLoadMore();
    }

    public interface e {
    }

    public static abstract class f {
        public abstract void a();

        public abstract void b();

        public abstract void c();
    }

    public interface g {
        boolean a(MotionEvent motionEvent);
    }

    public interface h {
        boolean a(KeyEvent keyEvent);
    }

    public void setOnMotionInterceptListener(e eVar) {
    }

    public void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Z);
        this.a.P0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.lbBaseGridView_focusOutFront, false), typedArrayObtainStyledAttributes.getBoolean(R.styleable.lbBaseGridView_focusOutEnd, false));
        this.a.Q0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.lbBaseGridView_focusOutSideStart, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.lbBaseGridView_focusOutSideEnd, true));
        this.a.o1(bd.b.g(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.lbBaseGridView_android_verticalSpacing, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.lbBaseGridView_verticalMargin, 0))));
        this.a.W0(bd.b.j(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.lbBaseGridView_android_horizontalSpacing, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.lbBaseGridView_horizontalMargin, 0))));
        int i = R.styleable.lbBaseGridView_android_gravity;
        if (typedArrayObtainStyledAttributes.hasValue(i)) {
            setGravity(typedArrayObtainStyledAttributes.getInt(i, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        c cVar = this.f;
        if ((cVar != null && cVar.a(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        h hVar = this.h;
        return hVar != null && hVar.a(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        g gVar = this.e;
        if (gVar == null || !gVar.a(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return this.a.r(this, i, i2);
    }

    public int getExtraLayoutSpace() {
        return this.a.u();
    }

    public int getFocusScrollStrategy() {
        return this.a.w();
    }

    @Deprecated
    public int getHorizontalMargin() {
        return this.a.x();
    }

    public int getHorizontalSpacing() {
        return this.a.x();
    }

    public int getInitialPrefetchItemCount() {
        return this.l;
    }

    public int getItemAlignmentOffset() {
        return this.a.y();
    }

    public float getItemAlignmentOffsetPercent() {
        return this.a.z();
    }

    public int getItemAlignmentViewId() {
        return this.a.A();
    }

    public h getOnUnhandledKeyListener() {
        return this.h;
    }

    public final int getSaveChildrenLimitNumber() {
        return this.a.P.c();
    }

    public final int getSaveChildrenPolicy() {
        return this.a.P.d();
    }

    public int getSelectedPosition() {
        return this.a.K();
    }

    public int getSelectedSubPosition() {
        return this.a.O();
    }

    @Deprecated
    public int getVerticalMargin() {
        return this.a.Q();
    }

    public int getVerticalSpacing() {
        return this.a.Q();
    }

    public int getWindowAlignment() {
        return this.a.Z();
    }

    public int getWindowAlignmentOffset() {
        return this.a.a0();
    }

    public float getWindowAlignmentOffsetPercent() {
        return this.a.b0();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        return this.a.c0(this, i, rect);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        this.a.w0(i);
    }

    public void scrollToPosition(int i) {
        if (this.a.m0()) {
            this.a.n1(i, 0, 0);
        } else {
            super.scrollToPosition(i);
        }
    }

    public void setAnimateChildLayout(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (z) {
                super.setItemAnimator(this.d);
            } else {
                this.d = getItemAnimator();
                super.setItemAnimator(null);
            }
        }
    }

    public void setChildrenVisibility(int i) {
        this.a.N0(i);
    }

    public void setExtraLayoutSpace(int i) {
        this.a.O0(i);
    }

    public void setFocusScrollStrategy(int i) {
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalArgumentException("Invalid scrollStrategy");
        }
        this.a.R0(i);
        requestLayout();
    }

    public final void setFocusSearchDisabled(boolean z) {
        setDescendantFocusability(z ? 393216 : 262144);
        this.a.S0(z);
    }

    public void setGravity(int i) {
        this.a.V0(i);
        requestLayout();
    }

    public void setHasOverlappingRendering(boolean z) {
        this.c = z;
    }

    public void setHorizontalSpacing(int i) {
        this.a.W0(i);
        requestLayout();
    }

    public void setInitialPrefetchItemCount(int i) {
        this.l = i;
    }

    public void setItemAlignmentOffset(int i) {
        this.a.X0(i);
        requestLayout();
    }

    public void setItemAlignmentOffsetPercent(float f2) {
        this.a.Y0(f2);
        requestLayout();
    }

    public void setItemAlignmentOffsetWithPadding(boolean z) {
        this.a.Z0(z);
        requestLayout();
    }

    public void setItemAlignmentViewId(int i) {
        this.a.a1(i);
    }

    public void setItemSpacing(int i) {
        this.a.b1(i);
        requestLayout();
    }

    public void setLayoutEnabled(boolean z) {
        this.a.c1(z);
    }

    public void setLoadMoreItemOffset(int i) {
        this.k = i;
    }

    public void setOnChildLaidOutListener(com.open.leanback.widget.h hVar) {
        this.a.e1(hVar);
    }

    public void setOnChildSelectedListener(i iVar) {
        this.a.f1(iVar);
    }

    public void setOnChildViewHolderSelectedListener(j jVar) {
        this.a.g1(jVar);
    }

    public void setOnKeyInterceptListener(c cVar) {
        this.f = cVar;
    }

    public void setOnLoadMoreListener(d dVar) {
        this.j = dVar;
    }

    public void setOnScrollChangeListener(f fVar) {
        this.i = fVar;
    }

    public void setOnTouchInterceptListener(g gVar) {
        this.e = gVar;
    }

    public void setOnUnhandledKeyListener(h hVar) {
        this.h = hVar;
    }

    public void setPruneChild(boolean z) {
        this.a.h1(z);
    }

    public void setRecyclerListener(RecyclerView.x xVar) {
        this.g = xVar;
    }

    public final void setSaveChildrenLimitNumber(int i) {
        this.a.P.m(i);
    }

    public final void setSaveChildrenPolicy(int i) {
        this.a.P.n(i);
    }

    public void setScrollEnabled(boolean z) {
        this.a.j1(z);
    }

    public void setSelectedPosition(int i) {
        this.a.k1(i, 0);
    }

    public void setSelectedPositionSmooth(int i) {
        this.a.m1(i);
        if (this.j == null || i + (this.a.G * 2) < getAdapter().getItemCount() - this.k) {
            return;
        }
        this.j.onLoadMore();
    }

    public void setVerticalSpacing(int i) {
        this.a.o1(i);
        requestLayout();
    }

    public void setWindowAlignment(int i) {
        this.a.p1(i);
        requestLayout();
    }

    public void setWindowAlignmentOffset(int i) {
        this.a.q1(i);
        requestLayout();
    }

    public void setWindowAlignmentOffsetPercent(float f2) {
        this.a.r1(f2);
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverHighEdge(boolean z) {
        this.a.K.a().u(z);
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverLowEdge(boolean z) {
        this.a.K.a().v(z);
        requestLayout();
    }

    public void smoothScrollToPosition(int i) {
        if (this.a.m0()) {
            this.a.n1(i, 0, 0);
        } else {
            super.smoothScrollToPosition(i);
        }
    }

    a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = true;
        this.c = false;
        this.k = 1;
        this.l = 4;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this);
        this.a = gridLayoutManager;
        setLayoutManager(gridLayoutManager);
        setPreserveFocusAfterLayout(false);
        setDescendantFocusability(262144);
        setHasFixedSize(true);
        setChildrenDrawingOrderEnabled(true);
        setWillNotDraw(true);
        setOverScrollMode(2);
        ((androidx.recyclerview.widget.m) getItemAnimator()).U(false);
        super.setRecyclerListener(new C0005a());
        addOnScrollListener(new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected boolean dispatchGenericFocusedEvent(MotionEvent motionEvent) {
        return super.dispatchGenericFocusedEvent(motionEvent);
    }

    final boolean e() {
        return isChildrenDrawingOrderEnabled();
    }

    @Override // android.view.View
    public View focusSearch(int i) {
        if (isFocused()) {
            GridLayoutManager gridLayoutManager = this.a;
            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(gridLayoutManager.K());
            if (viewFindViewByPosition != null) {
                return focusSearch(viewFindViewByPosition, i);
            }
        }
        return super.focusSearch(i);
    }

    public int getLastVisiblePosition() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getChildLayoutPosition(getChildAt(childCount - 1));
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.a.v0(z, i, rect);
    }

    public void setFocusDrawingOrderEnabled(boolean z) {
        super.setChildrenDrawingOrderEnabled(z);
    }

    @Deprecated
    public void setHorizontalMargin(int i) {
        setHorizontalSpacing(i);
    }

    @Deprecated
    public void setItemMargin(int i) {
        setItemSpacing(i);
    }

    @Deprecated
    public void setVerticalMargin(int i) {
        setVerticalSpacing(i);
    }
}
