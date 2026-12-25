package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class t1 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f974d;
    private int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f977h;
    private int[] i;
    private int[] j;
    private Drawable k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f978l;
    private int m;
    private int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f979o;

    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i, int i2) {
            super(i, i2);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public t1(Context context) {
        this(context, null);
    }

    private void y(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    int n(View view, int i) {
        return 0;
    }

    int o(View view) {
        return 0;
    }

    int p(View view) {
        return 0;
    }

    protected boolean r(int i) {
        if (i == 0) {
            return (this.n & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.n & 4) != 0;
        }
        if ((this.n & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    public void setWeightSum(float f2) {
        this.f976g = Math.max(0.0f, f2);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    int w(int i) {
        return 0;
    }

    public t1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void g(Canvas canvas, int i) {
        this.k.setBounds(getPaddingLeft() + this.f979o, i, (getWidth() - getPaddingRight()) - this.f979o, this.m + i);
        this.k.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f972b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f972b;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f972b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f973c;
        if (this.f974d == 1 && (i = this.e & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f975f) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f975f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f972b;
    }

    public Drawable getDividerDrawable() {
        return this.k;
    }

    public int getDividerPadding() {
        return this.f979o;
    }

    public int getDividerWidth() {
        return this.f978l;
    }

    public int getGravity() {
        return this.e;
    }

    public int getOrientation() {
        return this.f974d;
    }

    public int getShowDividers() {
        return this.n;
    }

    public float getWeightSum() {
        return this.f976g;
    }

    void h(Canvas canvas, int i) {
        this.k.setBounds(i, getPaddingTop() + this.f979o, this.f978l + i, (getHeight() - getPaddingBottom()) - this.f979o);
        this.k.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public a generateDefaultLayoutParams() {
        int i = this.f974d;
        if (i == 0) {
            return new a(-2, -2);
        }
        if (i == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.k == null) {
            return;
        }
        if (this.f974d == 1) {
            f(canvas);
        } else {
            e(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        if (this.f974d == 1) {
            t(i, i2, i3, i4);
        } else {
            s(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f974d == 1) {
            x(i, i2);
        } else {
            v(i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7 */
    void s(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int baseline;
        int i8;
        int i9;
        int measuredHeight;
        boolean zB = z2.b(this);
        int paddingTop = getPaddingTop();
        int i10 = i4 - i2;
        int paddingBottom = i10 - getPaddingBottom();
        int paddingBottom2 = (i10 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i11 = this.e;
        int i12 = i11 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        boolean z2 = this.f971a;
        int[] iArr = this.i;
        int[] iArr2 = this.j;
        int iA = androidx.core.view.r.a(8388615 & i11, androidx.core.view.q0.v(this));
        if (iA != 1) {
            paddingLeft = iA != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.f975f;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.f975f) / 2);
        }
        if (zB) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int iN = 0;
        while (iN < virtualChildCount) {
            int i13 = i5 + (i6 * iN);
            View viewQ = q(i13);
            if (viewQ == null) {
                paddingLeft += w(i13);
            } else {
                if (viewQ.getVisibility() != 8) {
                    int measuredWidth = viewQ.getMeasuredWidth();
                    int measuredHeight2 = viewQ.getMeasuredHeight();
                    a aVar = (a) viewQ.getLayoutParams();
                    int i14 = iN;
                    if (z2) {
                        i7 = virtualChildCount;
                        baseline = ((LinearLayout.LayoutParams) aVar).height != -1 ? viewQ.getBaseline() : -1;
                        i8 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i8 < 0) {
                            i8 = i12;
                        }
                        i9 = i8 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                        if (i9 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) aVar).topMargin) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        } else if (i9 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) aVar).topMargin + paddingTop;
                            if (baseline != -1) {
                                measuredHeight += iArr[1] - baseline;
                            }
                        } else if (i9 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (viewQ.getMeasuredHeight() - baseline);
                            }
                        }
                        if (r(i13)) {
                            paddingLeft += this.f978l;
                        }
                        int i15 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        y(viewQ, i15 + o(viewQ), measuredHeight, measuredWidth, measuredHeight2);
                        int iP = i15 + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + p(viewQ);
                        iN = i14 + n(viewQ, i13);
                        paddingLeft = iP;
                    } else {
                        i7 = virtualChildCount;
                    }
                    i8 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i8 < 0) {
                        i8 = i12;
                    }
                    i9 = i8 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    if (i9 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) aVar).topMargin) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    } else if (i9 != 48) {
                        measuredHeight = ((LinearLayout.LayoutParams) aVar).topMargin + paddingTop;
                        if (baseline != -1) {
                            measuredHeight += iArr[1] - baseline;
                        }
                    } else if (i9 != 80) {
                        measuredHeight = paddingTop;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (viewQ.getMeasuredHeight() - baseline);
                        }
                    }
                    if (r(i13)) {
                        paddingLeft += this.f978l;
                    }
                    int i16 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                    y(viewQ, i16 + o(viewQ), measuredHeight, measuredWidth, measuredHeight2);
                    int iP2 = i16 + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + p(viewQ);
                    iN = i14 + n(viewQ, i13);
                    paddingLeft = iP2;
                }
                iN++;
                virtualChildCount = i7;
                i12 = i12;
                paddingTop = paddingTop;
            }
            i7 = virtualChildCount;
            iN++;
            virtualChildCount = i7;
            i12 = i12;
            paddingTop = paddingTop;
        }
    }

    public void setBaselineAligned(boolean z2) {
        this.f971a = z2;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f972b = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.k) {
            return;
        }
        this.k = drawable;
        if (drawable != null) {
            this.f978l = drawable.getIntrinsicWidth();
            this.m = drawable.getIntrinsicHeight();
        } else {
            this.f978l = 0;
            this.m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.f979o = i;
    }

    public void setGravity(int i) {
        if (this.e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i |= 48;
            }
            this.e = i;
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z2) {
        this.f977h = z2;
    }

    public void setOrientation(int i) {
        if (this.f974d != i) {
            this.f974d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.n) {
            requestLayout();
        }
        this.n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i3 = this.e;
        if ((i3 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) != i2) {
            this.e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f */
    void t(int i, int i2, int i3, int i4) {
        int paddingTop;
        int i5;
        int i6;
        int i7;
        int paddingLeft = getPaddingLeft();
        int i8 = i3 - i;
        int paddingRight = i8 - getPaddingRight();
        int paddingRight2 = (i8 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i9 = this.e;
        int i10 = i9 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i11 = i9 & 8388615;
        if (i10 != 16) {
            paddingTop = i10 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f975f;
        } else {
            paddingTop = getPaddingTop() + (((i4 - i2) - this.f975f) / 2);
        }
        int iN = 0;
        while (iN < virtualChildCount) {
            View viewQ = q(iN);
            if (viewQ == null) {
                paddingTop += w(iN);
            } else if (viewQ.getVisibility() != 8) {
                int measuredWidth = viewQ.getMeasuredWidth();
                int measuredHeight = viewQ.getMeasuredHeight();
                a aVar = (a) viewQ.getLayoutParams();
                int i12 = ((LinearLayout.LayoutParams) aVar).gravity;
                if (i12 < 0) {
                    i12 = i11;
                }
                int iA = androidx.core.view.r.a(i12, androidx.core.view.q0.v(this)) & 7;
                if (iA != 1) {
                    if (iA != 5) {
                        i7 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                    } else {
                        i5 = paddingRight - measuredWidth;
                        i6 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    int i13 = i7;
                    if (r(iN)) {
                        paddingTop += this.m;
                    }
                    int i14 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    y(viewQ, i13, i14 + o(viewQ), measuredWidth, measuredHeight);
                    int iP = i14 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + p(viewQ);
                    iN += n(viewQ, iN);
                    paddingTop = iP;
                } else {
                    i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                    i6 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                }
                i7 = i5 - i6;
                int i15 = i7;
                if (r(iN)) {
                    paddingTop += this.m;
                }
                int i16 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                y(viewQ, i15, i16 + o(viewQ), measuredWidth, measuredHeight);
                int iP2 = i16 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + p(viewQ);
                iN += n(viewQ, iN);
                paddingTop = iP2;
            }
            iN++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x044c */
    /* JADX WARN: Code duplicated, block: B:60:0x0173 */
    /* JADX WARN: Code duplicated, block: B:67:0x0195 */
    /* JADX WARN: Code duplicated, block: B:74:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:79:0x01cc */
    /* JADX WARN: Code duplicated, block: B:81:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:84:0x01d9 */
    void v(int i, int i2) {
        int[] iArr;
        int i3;
        int iMax;
        int iMax2;
        int i4;
        int i5;
        int baseline;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        boolean z3;
        View view;
        int i10;
        boolean z5;
        int i11;
        int measuredHeight;
        int iN;
        int baseline2;
        int i12;
        this.f975f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.i == null || this.j == null) {
            this.i = new int[4];
            this.j = new int[4];
        }
        int[] iArr2 = this.i;
        int[] iArr3 = this.j;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z6 = this.f971a;
        boolean z7 = this.f977h;
        int i13 = 1073741824;
        boolean z8 = mode == 1073741824;
        float f2 = 0.0f;
        int iN2 = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        int iMax6 = 0;
        boolean z9 = false;
        int iCombineMeasuredStates = 0;
        boolean z10 = true;
        boolean z11 = false;
        while (true) {
            iArr = iArr3;
            if (iN2 >= virtualChildCount) {
                break;
            }
            View viewQ = q(iN2);
            if (viewQ == null) {
                this.f975f += w(iN2);
            } else {
                if (viewQ.getVisibility() == 8) {
                    iN2 += n(viewQ, iN2);
                } else {
                    if (r(iN2)) {
                        this.f975f += this.f978l;
                    }
                    a aVar = (a) viewQ.getLayoutParams();
                    float f3 = ((LinearLayout.LayoutParams) aVar).weight;
                    float f4 = f2 + f3;
                    if (mode == i13 && ((LinearLayout.LayoutParams) aVar).width == 0 && f3 > 0.0f) {
                        if (z8) {
                            this.f975f += ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                        } else {
                            int i14 = this.f975f;
                            this.f975f = Math.max(i14, ((LinearLayout.LayoutParams) aVar).leftMargin + i14 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                        }
                        if (z6) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewQ.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            i9 = iN2;
                            z2 = z7;
                            z3 = z6;
                            view = viewQ;
                        } else {
                            i9 = iN2;
                            z2 = z7;
                            z3 = z6;
                            view = viewQ;
                            i10 = 1073741824;
                            z9 = true;
                        }
                        if (mode2 == i10 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                            z5 = true;
                            z11 = true;
                        } else {
                            z5 = false;
                        }
                        i11 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i11;
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        if (z3 && (baseline2 = view.getBaseline()) != -1) {
                            i12 = ((LinearLayout.LayoutParams) aVar).gravity;
                            if (i12 < 0) {
                                i12 = this.e;
                            }
                            int i15 = (((i12 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & (-2)) >> 1;
                            iArr2[i15] = Math.max(iArr2[i15], baseline2);
                            iArr[i15] = Math.max(iArr[i15], measuredHeight - baseline2);
                        }
                        iMax4 = Math.max(iMax4, measuredHeight);
                        if (z10 || ((LinearLayout.LayoutParams) aVar).height != -1) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                            if (!z5) {
                                i11 = measuredHeight;
                            }
                            iMax6 = Math.max(iMax6, i11);
                        } else {
                            int i16 = iMax6;
                            if (!z5) {
                                i11 = measuredHeight;
                            }
                            iMax5 = Math.max(iMax5, i11);
                            iMax6 = i16;
                        }
                        int i17 = i9;
                        iN = n(view, i17) + i17;
                        f2 = f4;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar).width != 0 || f3 <= 0.0f) {
                            i8 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar).width = -2;
                            i8 = 0;
                        }
                        i9 = iN2;
                        int i18 = i8;
                        z2 = z7;
                        z3 = z6;
                        u(viewQ, i9, i, f4 == 0.0f ? this.f975f : 0, i2, 0);
                        if (i18 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar).width = i18;
                        }
                        int measuredWidth = viewQ.getMeasuredWidth();
                        if (z8) {
                            view = viewQ;
                            this.f975f += ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + p(view);
                        } else {
                            view = viewQ;
                            int i19 = this.f975f;
                            this.f975f = Math.max(i19, i19 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + p(view));
                        }
                        if (z2) {
                            iMax3 = Math.max(measuredWidth, iMax3);
                        }
                    }
                    i10 = 1073741824;
                    if (mode2 == i10) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    i11 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i11;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z3) {
                        i12 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i12 < 0) {
                            i12 = this.e;
                        }
                        int i110 = (((i12 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & (-2)) >> 1;
                        iArr2[i110] = Math.max(iArr2[i110], baseline2);
                        iArr[i110] = Math.max(iArr[i110], measuredHeight - baseline2);
                    }
                    iMax4 = Math.max(iMax4, measuredHeight);
                    if (z10) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                        if (!z5) {
                            i11 = measuredHeight;
                        }
                        iMax6 = Math.max(iMax6, i11);
                    } else {
                        int i111 = iMax6;
                        if (!z5) {
                            i11 = measuredHeight;
                        }
                        iMax5 = Math.max(iMax5, i11);
                        iMax6 = i111;
                    }
                    int i112 = i9;
                    iN = n(view, i112) + i112;
                    f2 = f4;
                }
                iN2 = iN + 1;
                iArr3 = iArr;
                z7 = z2;
                z6 = z3;
                i13 = 1073741824;
            }
            iN = iN2;
            z2 = z7;
            z3 = z6;
            iN2 = iN + 1;
            iArr3 = iArr;
            z7 = z2;
            z6 = z3;
            i13 = 1073741824;
        }
        boolean z12 = z7;
        boolean z13 = z6;
        int i20 = iMax4;
        int i21 = iMax5;
        int i22 = iMax6;
        if (this.f975f > 0 && r(virtualChildCount)) {
            this.f975f += this.f978l;
        }
        int i23 = iArr2[1];
        int iMax7 = (i23 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? i20 : Math.max(i20, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i23, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z12 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.f975f = 0;
            int iN3 = 0;
            while (iN3 < virtualChildCount) {
                View viewQ2 = q(iN3);
                if (viewQ2 == null) {
                    this.f975f += w(iN3);
                } else if (viewQ2.getVisibility() == 8) {
                    iN3 += n(viewQ2, iN3);
                } else {
                    a aVar2 = (a) viewQ2.getLayoutParams();
                    if (z8) {
                        this.f975f += ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax3 + ((LinearLayout.LayoutParams) aVar2).rightMargin + p(viewQ2);
                    } else {
                        int i24 = this.f975f;
                        this.f975f = Math.max(i24, i24 + iMax3 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + p(viewQ2));
                    }
                    iN3++;
                    iMax7 = iMax7;
                }
                iN3++;
                iMax7 = iMax7;
            }
        }
        int i25 = iMax7;
        int paddingLeft = this.f975f + getPaddingLeft() + getPaddingRight();
        this.f975f = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i26 = (16777215 & iResolveSizeAndState) - this.f975f;
        if (z9 || (i26 != 0 && f2 > 0.0f)) {
            float f5 = this.f976g;
            if (f5 > 0.0f) {
                f2 = f5;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.f975f = 0;
            int i27 = i21;
            int iCombineMeasuredStates2 = iCombineMeasuredStates;
            int iMax8 = -1;
            int i28 = 0;
            while (i28 < virtualChildCount) {
                View viewQ3 = q(i28);
                if (viewQ3 == null || viewQ3.getVisibility() == 8) {
                    i4 = i26;
                    virtualChildCount = virtualChildCount;
                } else {
                    a aVar3 = (a) viewQ3.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f6 > 0.0f) {
                        int i29 = (int) ((i26 * f6) / f2);
                        float f7 = f2 - f6;
                        int i30 = i26 - i29;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i7 = 1073741824;
                            if (mode == 1073741824) {
                                if (i29 <= 0) {
                                    i29 = 0;
                                }
                                viewQ3.measure(View.MeasureSpec.makeMeasureSpec(i29, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewQ3.getMeasuredState() & (-16777216));
                            f2 = f7;
                            i4 = i30;
                        } else {
                            i7 = 1073741824;
                        }
                        int measuredWidth2 = viewQ3.getMeasuredWidth() + i29;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewQ3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i7), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewQ3.getMeasuredState() & (-16777216));
                        f2 = f7;
                        i4 = i30;
                    } else {
                        i4 = i26;
                    }
                    if (z8) {
                        this.f975f += viewQ3.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + p(viewQ3);
                    } else {
                        int i31 = this.f975f;
                        this.f975f = Math.max(i31, viewQ3.getMeasuredWidth() + i31 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + p(viewQ3));
                    }
                    boolean z14 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1;
                    int i32 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = viewQ3.getMeasuredHeight() + i32;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z14) {
                        i32 = measuredHeight2;
                    }
                    int iMax9 = Math.max(i27, i32);
                    if (z10) {
                        i5 = -1;
                        boolean z15 = ((LinearLayout.LayoutParams) aVar3).height == -1;
                        if (z13 && (baseline = viewQ3.getBaseline()) != i5) {
                            i6 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i6 < 0) {
                                i6 = this.e;
                            }
                            int i33 = (((i6 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & (-2)) >> 1;
                            iArr2[i33] = Math.max(iArr2[i33], baseline);
                            iArr[i33] = Math.max(iArr[i33], measuredHeight2 - baseline);
                        }
                        z10 = z15;
                        i27 = iMax9;
                        f2 = f2;
                    } else {
                        i5 = -1;
                    }
                    if (z13) {
                        i6 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i6 < 0) {
                            i6 = this.e;
                        }
                        int i34 = (((i6 & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & (-2)) >> 1;
                        iArr2[i34] = Math.max(iArr2[i34], baseline);
                        iArr[i34] = Math.max(iArr[i34], measuredHeight2 - baseline);
                    }
                    z10 = z15;
                    i27 = iMax9;
                    f2 = f2;
                }
                i28++;
                i26 = i4;
                virtualChildCount = virtualChildCount;
            }
            i3 = virtualChildCount;
            this.f975f += getPaddingLeft() + getPaddingRight();
            int i35 = iArr2[1];
            iMax = (i35 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i35, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            iMax2 = i27;
            iCombineMeasuredStates = iCombineMeasuredStates2;
        } else {
            iMax2 = Math.max(i21, i22);
            if (z12 && mode != 1073741824) {
                for (int i36 = 0; i36 < virtualChildCount; i36++) {
                    View viewQ4 = q(i36);
                    if (viewQ4 != null && viewQ4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewQ4.getLayoutParams())).weight > 0.0f) {
                        viewQ4.measure(View.MeasureSpec.makeMeasureSpec(iMax3, 1073741824), View.MeasureSpec.makeMeasureSpec(viewQ4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i3 = virtualChildCount;
            iMax = i25;
        }
        if (z10 || mode2 == 1073741824) {
            iMax2 = iMax;
        }
        setMeasuredDimension(iResolveSizeAndState | (iCombineMeasuredStates & (-16777216)), View.resolveSizeAndState(Math.max(iMax2 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates << 16));
        if (z11) {
            i(i3, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0324 */
    /* JADX WARN: Code duplicated, block: B:156:0x0331 */
    void x(int i, int i2) {
        int i3;
        int iCombineMeasuredStates;
        int iMax;
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        View view;
        int iMax2;
        boolean z5;
        int iMax3;
        this.f975f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i16 = this.f972b;
        boolean z6 = this.f977h;
        float f2 = 0.0f;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int iMax4 = 0;
        int i20 = 0;
        int iN = 0;
        boolean z7 = false;
        boolean z8 = true;
        boolean z9 = false;
        while (true) {
            int i21 = 8;
            int i22 = iMax4;
            if (iN >= virtualChildCount) {
                int i23 = i17;
                int i24 = i19;
                int i25 = i20;
                int i26 = virtualChildCount;
                int i27 = mode2;
                int iMax5 = i18;
                if (this.f975f > 0) {
                    i3 = i26;
                    if (r(i3)) {
                        this.f975f += this.m;
                    }
                } else {
                    i3 = i26;
                }
                if (z6 && (i27 == Integer.MIN_VALUE || i27 == 0)) {
                    this.f975f = 0;
                    int iN2 = 0;
                    while (iN2 < i3) {
                        View viewQ = q(iN2);
                        if (viewQ == null) {
                            this.f975f += w(iN2);
                        } else if (viewQ.getVisibility() == i21) {
                            iN2 += n(viewQ, iN2);
                        } else {
                            a aVar = (a) viewQ.getLayoutParams();
                            int i28 = this.f975f;
                            this.f975f = Math.max(i28, i28 + i24 + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + p(viewQ));
                        }
                        iN2++;
                        i21 = 8;
                    }
                }
                int paddingTop = this.f975f + getPaddingTop() + getPaddingBottom();
                this.f975f = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i29 = (16777215 & iResolveSizeAndState) - this.f975f;
                if (z7 || (i29 != 0 && f2 > 0.0f)) {
                    float f3 = this.f976g;
                    if (f3 > 0.0f) {
                        f2 = f3;
                    }
                    this.f975f = 0;
                    int i30 = i29;
                    int i31 = i25;
                    iCombineMeasuredStates = i23;
                    int i32 = 0;
                    while (i32 < i3) {
                        View viewQ2 = q(i32);
                        if (viewQ2.getVisibility() == 8) {
                            i4 = i30;
                        } else {
                            a aVar2 = (a) viewQ2.getLayoutParams();
                            float f4 = ((LinearLayout.LayoutParams) aVar2).weight;
                            if (f4 > 0.0f) {
                                int i33 = (int) ((i30 * f4) / f2);
                                float f5 = f2 - f4;
                                i4 = i30 - i33;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin, ((LinearLayout.LayoutParams) aVar2).width);
                                if (((LinearLayout.LayoutParams) aVar2).height == 0) {
                                    i7 = 1073741824;
                                    if (i27 == 1073741824) {
                                        if (i33 <= 0) {
                                            i33 = 0;
                                        }
                                        viewQ2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i33, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewQ2.getMeasuredState() & (-256));
                                    f2 = f5;
                                } else {
                                    i7 = 1073741824;
                                }
                                int measuredHeight = viewQ2.getMeasuredHeight() + i33;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewQ2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i7));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewQ2.getMeasuredState() & (-256));
                                f2 = f5;
                            } else {
                                i4 = i30;
                            }
                            int i34 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                            int measuredWidth = viewQ2.getMeasuredWidth() + i34;
                            iMax5 = Math.max(iMax5, measuredWidth);
                            float f6 = f2;
                            if (mode != 1073741824) {
                                i5 = iCombineMeasuredStates;
                                i6 = -1;
                                z2 = ((LinearLayout.LayoutParams) aVar2).width == -1;
                                if (!z2) {
                                    i34 = measuredWidth;
                                }
                                int iMax6 = Math.max(i31, i34);
                                if (z8 || ((LinearLayout.LayoutParams) aVar2).width != i6) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                int i35 = this.f975f;
                                this.f975f = Math.max(i35, viewQ2.getMeasuredHeight() + i35 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + p(viewQ2));
                                z8 = z3;
                                iCombineMeasuredStates = i5;
                                i31 = iMax6;
                                f2 = f6;
                            } else {
                                i5 = iCombineMeasuredStates;
                                i6 = -1;
                            }
                            if (!z2) {
                                i34 = measuredWidth;
                            }
                            int iMax7 = Math.max(i31, i34);
                            if (z8) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            int i36 = this.f975f;
                            this.f975f = Math.max(i36, viewQ2.getMeasuredHeight() + i36 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + p(viewQ2));
                            z8 = z3;
                            iCombineMeasuredStates = i5;
                            i31 = iMax7;
                            f2 = f6;
                        }
                        i32++;
                        i30 = i4;
                    }
                    this.f975f += getPaddingTop() + getPaddingBottom();
                    iMax = i31;
                } else {
                    iMax = Math.max(i25, i22);
                    if (z6 && i27 != 1073741824) {
                        for (int i37 = 0; i37 < i3; i37++) {
                            View viewQ3 = q(i37);
                            if (viewQ3 != null && viewQ3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewQ3.getLayoutParams())).weight > 0.0f) {
                                viewQ3.measure(View.MeasureSpec.makeMeasureSpec(viewQ3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i24, 1073741824));
                            }
                        }
                    }
                    iCombineMeasuredStates = i23;
                }
                if (z8 || mode == 1073741824) {
                    iMax = iMax5;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z9) {
                    j(i3, i2);
                    return;
                }
                return;
            }
            View viewQ4 = q(iN);
            if (viewQ4 == null) {
                this.f975f += w(iN);
                i11 = virtualChildCount;
                i12 = mode2;
                iMax4 = i22;
            } else {
                int i38 = i17;
                if (viewQ4.getVisibility() == 8) {
                    iN += n(viewQ4, iN);
                    i11 = virtualChildCount;
                    iMax4 = i22;
                    i17 = i38;
                    i12 = mode2;
                } else {
                    if (r(iN)) {
                        this.f975f += this.m;
                    }
                    a aVar3 = (a) viewQ4.getLayoutParams();
                    float f7 = ((LinearLayout.LayoutParams) aVar3).weight;
                    float f8 = f2 + f7;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f7 > 0.0f) {
                        int i39 = this.f975f;
                        this.f975f = Math.max(i39, ((LinearLayout.LayoutParams) aVar3).topMargin + i39 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        iMax2 = i19;
                        view = viewQ4;
                        i14 = i20;
                        i9 = i38;
                        i10 = i18;
                        z7 = true;
                        i11 = virtualChildCount;
                        i12 = mode2;
                        i13 = i22;
                        i15 = iN;
                    } else {
                        int i40 = i18;
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f7 <= 0.0f) {
                            i8 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = -2;
                            i8 = 0;
                        }
                        i9 = i38;
                        int i41 = i8;
                        i10 = i40;
                        int i42 = i19;
                        i11 = virtualChildCount;
                        i12 = mode2;
                        i13 = i22;
                        i14 = i20;
                        i15 = iN;
                        u(viewQ4, iN, i, 0, i2, f8 == 0.0f ? this.f975f : 0);
                        if (i41 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar3).height = i41;
                        }
                        int measuredHeight2 = viewQ4.getMeasuredHeight();
                        int i43 = this.f975f;
                        view = viewQ4;
                        this.f975f = Math.max(i43, i43 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + p(view));
                        iMax2 = z6 ? Math.max(measuredHeight2, i42) : i42;
                    }
                    if (i16 >= 0 && i16 == i15 + 1) {
                        this.f973c = this.f975f;
                    }
                    if (i15 < i16 && ((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) aVar3).width != -1) {
                        z5 = false;
                    } else {
                        z5 = true;
                        z9 = true;
                    }
                    int i44 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i44;
                    int iMax8 = Math.max(i10, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i9, view.getMeasuredState());
                    z8 = z8 && ((LinearLayout.LayoutParams) aVar3).width == -1;
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (!z5) {
                            i44 = measuredWidth2;
                        }
                        iMax4 = Math.max(i13, i44);
                        iMax3 = i14;
                    } else {
                        if (!z5) {
                            i44 = measuredWidth2;
                        }
                        iMax3 = Math.max(i14, i44);
                        iMax4 = i13;
                    }
                    int iN3 = n(view, i15) + i15;
                    i19 = iMax2;
                    f2 = f8;
                    i20 = iMax3;
                    i17 = iCombineMeasuredStates2;
                    iN = iN3;
                    i18 = iMax8;
                }
            }
            iN++;
            mode2 = i12;
            virtualChildCount = i11;
        }
    }

    public t1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f971a = true;
        this.f972b = -1;
        this.f973c = 0;
        this.e = 8388659;
        int[] iArr = R$styleable.f400z;
        s2 s2VarU = s2.u(context, attributeSet, iArr, i, 0);
        androidx.core.view.q0.X(this, context, iArr, attributeSet, s2VarU.q(), i, 0);
        int iJ = s2VarU.j(R$styleable.LinearLayoutCompat_android_orientation, -1);
        if (iJ >= 0) {
            setOrientation(iJ);
        }
        int iJ2 = s2VarU.j(R$styleable.LinearLayoutCompat_android_gravity, -1);
        if (iJ2 >= 0) {
            setGravity(iJ2);
        }
        boolean zA = s2VarU.a(R$styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.f976g = s2VarU.h(R$styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f972b = s2VarU.j(R$styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f977h = s2VarU.a(R$styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(s2VarU.f(R$styleable.LinearLayoutCompat_divider));
        this.n = s2VarU.j(R$styleable.LinearLayoutCompat_showDividers, 0);
        this.f979o = s2VarU.e(R$styleable.LinearLayoutCompat_dividerPadding, 0);
        s2VarU.v();
    }

    private void i(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewQ = q(i3);
            if (viewQ.getVisibility() != 8) {
                a aVar = (a) viewQ.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i4 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = viewQ.getMeasuredWidth();
                    measureChildWithMargins(viewQ, i2, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i4;
                }
            }
        }
    }

    private void j(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewQ = q(i3);
            if (viewQ.getVisibility() != 8) {
                a aVar = (a) viewQ.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i4 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = viewQ.getMeasuredHeight();
                    measureChildWithMargins(viewQ, iMakeMeasureSpec, 0, i2, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i4;
                }
            }
        }
    }

    void e(Canvas canvas) {
        int right;
        int left;
        int i;
        int left2;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = z2.b(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View viewQ = q(i2);
            if (viewQ != null && viewQ.getVisibility() != 8 && r(i2)) {
                a aVar = (a) viewQ.getLayoutParams();
                if (zB) {
                    left2 = viewQ.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin;
                } else {
                    left2 = (viewQ.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f978l;
                }
                h(canvas, left2);
            }
        }
        if (r(virtualChildCount)) {
            View viewQ2 = q(virtualChildCount - 1);
            if (viewQ2 == null) {
                if (zB) {
                    right = getPaddingLeft();
                } else {
                    left = getWidth() - getPaddingRight();
                    i = this.f978l;
                    right = left - i;
                }
            } else {
                a aVar2 = (a) viewQ2.getLayoutParams();
                if (zB) {
                    left = viewQ2.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i = this.f978l;
                    right = left - i;
                } else {
                    right = viewQ2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            }
            h(canvas, right);
        }
    }

    void f(Canvas canvas) {
        int bottom;
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View viewQ = q(i);
            if (viewQ != null && viewQ.getVisibility() != 8 && r(i)) {
                g(canvas, (viewQ.getTop() - ((LinearLayout.LayoutParams) ((a) viewQ.getLayoutParams())).topMargin) - this.m);
            }
        }
        if (r(virtualChildCount)) {
            View viewQ2 = q(virtualChildCount - 1);
            if (viewQ2 == null) {
                bottom = (getHeight() - getPaddingBottom()) - this.m;
            } else {
                bottom = viewQ2.getBottom() + ((LinearLayout.LayoutParams) ((a) viewQ2.getLayoutParams())).bottomMargin;
            }
            g(canvas, bottom);
        }
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    View q(int i) {
        return getChildAt(i);
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.e;
        if ((8388615 & i3) != i2) {
            this.e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }
}
