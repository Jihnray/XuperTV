package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class q1 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f940d;
    private int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Field f942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f943h;
    private boolean i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.view.j1 f944l;
    private androidx.core.widget.n m;
    b n;

    private static class a extends f.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f945b;

        void c(boolean z2) {
            this.f945b = z2;
        }

        @Override // f.e, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f945b) {
                super.draw(canvas);
            }
        }

        @Override // f.e, android.graphics.drawable.Drawable
        public void setHotspot(float f2, float f3) {
            if (this.f945b) {
                super.setHotspot(f2, f3);
            }
        }

        @Override // f.e, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.f945b) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // f.e, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f945b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // f.e, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z2, boolean z3) {
            if (this.f945b) {
                return super.setVisible(z2, z3);
            }
            return false;
        }

        a(Drawable drawable) {
            super(drawable);
            this.f945b = true;
        }
    }

    private class b implements Runnable {
        b() {
        }

        public void a() {
            q1 q1Var = q1.this;
            q1Var.n = null;
            q1Var.removeCallbacks(this);
        }

        public void b() {
            q1.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            q1 q1Var = q1.this;
            q1Var.n = null;
            q1Var.drawableStateChanged();
        }
    }

    q1(Context context, boolean z2) {
        super(context, null, R$attr.dropDownListViewStyle);
        this.f937a = new Rect();
        this.f938b = 0;
        this.f939c = 0;
        this.f940d = 0;
        this.e = 0;
        this.j = z2;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f942g = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    private void a() {
        this.k = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f941f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        androidx.core.view.j1 j1Var = this.f944l;
        if (j1Var != null) {
            j1Var.b();
            this.f944l = null;
        }
    }

    private void i(View view, int i, float f2, float f3) {
        View childAt;
        this.k = true;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            drawableHotspotChanged(f2, f3);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i3 = this.f941f;
        if (i3 != -1 && (childAt = getChildAt(i3 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f941f = i;
        float left = f2 - view.getLeft();
        float top = f3 - view.getTop();
        if (i2 >= 21) {
            view.drawableHotspotChanged(left, top);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i, view, f2, f3);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.n = null;
        super.onDetachedFromWindow();
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f937a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f937a);
        selector.draw(canvas);
    }

    private void f(int i, View view) {
        Rect rect = this.f937a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f938b;
        rect.top -= this.f939c;
        rect.right += this.f940d;
        rect.bottom += this.e;
        try {
            boolean z2 = this.f942g.getBoolean(this);
            if (view.isEnabled() != z2) {
                this.f942g.set(this, Boolean.valueOf(!z2));
                if (i != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    private boolean j() {
        return this.k;
    }

    private void setSelectorEnabled(boolean z2) {
        a aVar = this.f943h;
        if (aVar != null) {
            aVar.c(z2);
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.n != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.j || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.j || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.j && this.i) || super.isInTouchMode();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.n == null) {
            b bVar = new b();
            this.n = bVar;
            bVar.b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                k();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    void setListSelectionHidden(boolean z2) {
        this.i = z2;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        a aVar = drawable != null ? new a(drawable) : null;
        this.f943h = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f938b = rect.left;
        this.f939c = rect.top;
        this.f940d = rect.right;
        this.e = rect.bottom;
    }

    private void b(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    private void g(int i, View view) {
        boolean z2;
        Drawable selector = getSelector();
        boolean z3 = true;
        if (selector != null && i != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            selector.setVisible(false, false);
        }
        f(i, view);
        if (z2) {
            Rect rect = this.f937a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            if (getVisibility() != 0) {
                z3 = false;
            }
            selector.setVisible(z3, false);
            q.k.j(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void h(int i, View view, float f2, float f3) {
        g(i, view);
        Drawable selector = getSelector();
        if (selector != null && i != -1) {
            q.k.j(selector, f2, f3);
        }
    }

    private void k() {
        Drawable selector = getSelector();
        if (selector != null && j() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public int d(int i, int i2, int i3, int i4, int i5) {
        int iMakeMeasureSpec;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < count; i8++) {
            int itemViewType = adapter.getItemViewType(i8);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(i8, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            if (i9 > 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i, iMakeMeasureSpec);
            view.forceLayout();
            if (i8 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i4) {
                if (i5 >= 0 && i8 > i5 && i7 > 0 && measuredHeight != i4) {
                    return i7;
                }
                return i4;
            }
            if (i5 >= 0 && i8 >= i5) {
                i7 = measuredHeight;
            }
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a */
    /* JADX WARN: Code duplicated, block: B:25:0x004f */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 */
    /* JADX WARN: Code duplicated, block: B:29:0x0065 */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 */
    /* JADX WARN: Code duplicated, block: B:9:0x0011 */
    public boolean e(MotionEvent motionEvent, int i) {
        boolean z2;
        boolean z3;
        androidx.core.widget.n nVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z3 = false;
                    z2 = true;
                } else {
                    z3 = false;
                    z2 = false;
                }
                if (z2 || z3) {
                    a();
                }
                if (z2) {
                    if (this.m == null) {
                        this.m = new androidx.core.widget.n(this);
                    }
                    this.m.m(true);
                    this.m.onTouch(this, motionEvent);
                } else {
                    nVar = this.m;
                    if (nVar != null) {
                        nVar.m(false);
                    }
                }
                return z2;
            }
            z2 = true;
        } else {
            z2 = false;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z3 = false;
            z2 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y2 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y2);
            if (iPointToPosition == -1) {
                z3 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                i(childAt, iPointToPosition, x, y2);
                if (actionMasked == 1) {
                    b(childAt, iPointToPosition);
                }
                z3 = false;
                z2 = true;
            }
        }
        if (z2) {
            a();
        } else {
            a();
        }
        if (z2) {
            if (this.m == null) {
                this.m = new androidx.core.widget.n(this);
            }
            this.m.m(true);
            this.m.onTouch(this, motionEvent);
        } else {
            nVar = this.m;
            if (nVar != null) {
                nVar.m(false);
            }
        }
        return z2;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f941f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.n;
        if (bVar != null) {
            bVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }
}
