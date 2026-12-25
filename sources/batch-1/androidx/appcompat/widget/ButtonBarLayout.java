package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f719c;

    @Override // android.view.View
    public int getMinimumHeight() {
        return Math.max(this.f719c, super.getMinimumHeight());
    }

    public void setAllowStacking(boolean z2) {
        if (this.f717a != z2) {
            this.f717a = z2;
            if (!z2 && getOrientation() == 1) {
                setStacked(false);
            }
            requestLayout();
        }
    }

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f718b = -1;
        this.f719c = 0;
        int[] iArr = R$styleable.p;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        androidx.core.view.q0.X(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f717a = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ButtonBarLayout_allowStacking, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private int a(int i) {
        int childCount = getChildCount();
        while (i < childCount) {
            if (getChildAt(i).getVisibility() == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private boolean b() {
        if (getOrientation() == 1) {
            return true;
        }
        return false;
    }

    private void setStacked(boolean z2) {
        int i;
        int i2;
        setOrientation(z2 ? 1 : 0);
        if (z2) {
            i = 8388613;
        } else {
            i = 80;
        }
        setGravity(i);
        View viewFindViewById = findViewById(R$id.spacer);
        if (viewFindViewById != null) {
            if (z2) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            viewFindViewById.setVisibility(i2);
        }
        for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
            bringChildToFront(getChildAt(childCount));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        boolean z2;
        boolean z3;
        int size = View.MeasureSpec.getSize(i);
        int paddingBottom = 0;
        if (this.f717a) {
            if (size > this.f718b && b()) {
                setStacked(false);
            }
            this.f718b = size;
        }
        if (!b() && View.MeasureSpec.getMode(i) == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z2 = true;
        } else {
            iMakeMeasureSpec = i;
            z2 = false;
        }
        super.onMeasure(iMakeMeasureSpec, i2);
        if (this.f717a && !b()) {
            if ((getMeasuredWidthAndState() & (-16777216)) == 16777216) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                setStacked(true);
                z2 = true;
            }
        }
        if (z2) {
            super.onMeasure(i, i2);
        }
        int iA = a(0);
        if (iA >= 0) {
            View childAt = getChildAt(iA);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin + 0;
            if (b()) {
                int iA2 = a(iA + 1);
                if (iA2 >= 0) {
                    paddingTop += getChildAt(iA2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (androidx.core.view.q0.w(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
        }
    }
}
