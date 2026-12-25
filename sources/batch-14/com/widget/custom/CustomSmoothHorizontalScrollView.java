package com.widget.custom;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import com.widget.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class CustomSmoothHorizontalScrollView extends HorizontalScrollView {
    private final String TAG;
    private Field mLastScrollField;
    private int mScrollDuration;
    private int scrollDistance;
    private FixedSpeedOverScroller scroller;

    public CustomSmoothHorizontalScrollView(Context context) {
        this(context, null, 0);
    }

    public CustomSmoothHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void initLastScrollField() {
        try {
            Field declaredField = HorizontalScrollView.class.getDeclaredField("mLastScroll");
            this.mLastScrollField = declaredField;
            declaredField.setAccessible(true);
            this.mLastScrollField.set(this, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initScroller(Context context, int i) {
        try {
            Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            FixedSpeedOverScroller fixedSpeedOverScroller = new FixedSpeedOverScroller(context);
            this.scroller = fixedSpeedOverScroller;
            declaredField.set(this, fixedSpeedOverScroller);
            this.scroller.setScrollDuration(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Field field = this.mLastScrollField;
        if (field != null) {
            try {
                field.set(this, 0);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public int getScrollDistance() {
        return this.scrollDistance;
    }

    public int getScrollDuration() {
        return this.mScrollDuration;
    }

    public boolean isSmoothScrollX() {
        return this.scrollDistance != 0;
    }

    public void setScrollDuration(int i) {
        this.mScrollDuration = i;
        this.scroller.setScrollDuration(i);
    }

    public CustomSmoothHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "SmoothHorizontalScrollView";
        this.mScrollDuration = 400;
        setSmoothScrollingEnabled(true);
        setSoundEffectsEnabled(true);
        initScroller(context, this.mScrollDuration);
        initLastScrollField();
    }

    @Override // android.widget.HorizontalScrollView
    protected int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        int i;
        int i2;
        int iMax = 0;
        if (getChildCount() == 0) {
            return 0;
        }
        int width = getWidth();
        int scrollX = getScrollX();
        int i3 = scrollX + width;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.fading_edge);
        if (rect.left > 0) {
            scrollX += dimensionPixelSize;
        }
        if (rect.right < getChildAt(0).getWidth()) {
            i3 -= dimensionPixelSize;
        }
        int i4 = rect.right;
        if (i4 > i3 && rect.left > scrollX) {
            if (rect.width() > width) {
                i2 = rect.left - scrollX;
            } else {
                i2 = rect.right - i3;
            }
            iMax = Math.min(i2 + 0, getChildAt(0).getRight() - i3);
        } else if (rect.left < scrollX && i4 < i3) {
            if (rect.width() > width) {
                i = 0 - (i3 - rect.right);
            } else {
                i = 0 - (scrollX - rect.left);
            }
            iMax = Math.max(i, -getScrollX());
        }
        this.scrollDistance = iMax;
        return iMax;
    }
}
