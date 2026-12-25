package com.widget.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;
import com.widget.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SmoothHorizontalScrollView extends HorizontalScrollView {
    final String TAG;
    private int mFadingEdge;

    public SmoothHorizontalScrollView(Context context) {
        this(context, null, 0);
    }

    public SmoothHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setFadingEdge(int i) {
        this.mFadingEdge = i;
    }

    public SmoothHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "SmoothHorizontalScrollView";
    }

    @Override // android.widget.HorizontalScrollView
    protected int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        int i;
        int i2;
        if (getChildCount() == 0) {
            return 0;
        }
        int width = getWidth();
        int scrollX = getScrollX();
        int i3 = scrollX + width;
        int dimensionPixelSize = this.mFadingEdge;
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.fading_edge);
        }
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
            return Math.min(i2 + 0, getChildAt(0).getRight() - i3);
        }
        if (rect.left >= scrollX || i4 >= i3) {
            return 0;
        }
        if (rect.width() > width) {
            i = 0 - (i3 - rect.right);
        } else {
            i = 0 - (scrollX - rect.left);
        }
        return Math.max(i, -getScrollX());
    }
}
