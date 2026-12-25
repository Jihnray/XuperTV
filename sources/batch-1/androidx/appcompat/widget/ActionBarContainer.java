package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f680d;
    Drawable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f683h;
    boolean i;
    private int j;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    public View getTabContainer() {
        return this.f678b;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f677a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iA;
        int i3;
        if (this.f679c == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f679c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view = this.f678b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f679c)) {
            iA = !b(this.f680d) ? a(this.f680d) : 0;
        } else {
            iA = a(this.f679c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f678b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.e);
        }
        this.e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f679c;
            if (view != null) {
                this.e.setBounds(view.getLeft(), this.f679c.getTop(), this.f679c.getRight(), this.f679c.getBottom());
            }
        }
        boolean z2 = true;
        if (!this.f683h ? this.e != null || this.f681f != null : this.f682g != null) {
            z2 = false;
        }
        setWillNotDraw(z2);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f682g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f682g);
        }
        this.f682g = drawable;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f683h && (drawable2 = this.f682g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f683h ? !(this.e != null || this.f681f != null) : this.f682g == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f681f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f681f);
        }
        this.f681f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.i && (drawable2 = this.f681f) != null) {
                drawable2.setBounds(this.f678b.getLeft(), this.f678b.getTop(), this.f678b.getRight(), this.f678b.getBottom());
            }
        }
        boolean z2 = true;
        if (!this.f683h ? this.e != null || this.f681f != null : this.f682g != null) {
            z2 = false;
        }
        setWillNotDraw(z2);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(j2 j2Var) {
        View view = this.f678b;
        if (view != null) {
            removeView(view);
        }
        this.f678b = j2Var;
        if (j2Var != null) {
            addView(j2Var);
            ViewGroup.LayoutParams layoutParams = j2Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            j2Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z2) {
        this.f677a = z2;
        setDescendantFocusability(z2 ? 393216 : 262144);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.e && !this.f683h) || (drawable == this.f681f && this.i) || ((drawable == this.f682g && this.f683h) || super.verifyDrawable(drawable));
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        androidx.core.view.q0.a0(this, new c(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f388a);
        this.e = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_background);
        this.f681f = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundStacked);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_height, -1);
        boolean z2 = true;
        if (getId() == R$id.split_action_bar) {
            this.f683h = true;
            this.f682g = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f683h ? this.e != null || this.f681f != null : this.f682g != null) {
            z2 = false;
        }
        setWillNotDraw(z2);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.e;
        if (drawable != null && drawable.isStateful()) {
            this.e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f681f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f681f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f682g;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f682g.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f681f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f682g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f679c = findViewById(R$id.action_bar);
        this.f680d = findViewById(R$id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        boolean z3;
        Drawable drawable;
        super.onLayout(z2, i, i2, i3, i4);
        View view = this.f678b;
        boolean z5 = true;
        boolean z6 = false;
        if (view != null && view.getVisibility() != 8) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i5 = layoutParams.bottomMargin;
            view.layout(i, measuredHeight2 - i5, i3, measuredHeight - i5);
        }
        if (this.f683h) {
            Drawable drawable2 = this.f682g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z5 = false;
            }
        } else {
            if (this.e != null) {
                if (this.f679c.getVisibility() == 0) {
                    this.e.setBounds(this.f679c.getLeft(), this.f679c.getTop(), this.f679c.getRight(), this.f679c.getBottom());
                } else {
                    View view2 = this.f680d;
                    if (view2 != null && view2.getVisibility() == 0) {
                        this.e.setBounds(this.f680d.getLeft(), this.f680d.getTop(), this.f680d.getRight(), this.f680d.getBottom());
                    } else {
                        this.e.setBounds(0, 0, 0, 0);
                    }
                }
                z6 = true;
            }
            this.i = z3;
            if (z3 && (drawable = this.f681f) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            } else {
                z5 = z6;
            }
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z2;
        super.setVisibility(i);
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f681f;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f682g;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }
}
