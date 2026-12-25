package com.widget.recyclerView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FastGridLayoutManagerTV extends GridLayoutManagerTV {
    public FastGridLayoutManagerTV(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public FastGridLayoutManagerTV(Context context, int i) {
        super(context, i);
    }

    public FastGridLayoutManagerTV(Context context, int i, int i2, boolean z) {
        super(context, i, i2, z);
    }

    private boolean hitBorder(int i, int i2) {
        int spanCount = getSpanCount();
        if (Math.abs(i2) == 1) {
            int i3 = (i % spanCount) + i2;
            if (i3 >= 0 && i3 < spanCount) {
                return false;
            }
            return true;
        }
        int i4 = i + i2;
        if (i4 >= 0 || i4 < spanCount) {
            return false;
        }
        return true;
    }

    protected int calcOffsetToNextView(int i) {
        int spanCount = getSpanCount();
        int orientation = getOrientation();
        if (orientation == 1) {
            if (i == 17) {
                return -1;
            }
            if (i != 33) {
                if (i == 66) {
                    return 1;
                }
                if (i == 130) {
                    return spanCount;
                }
                return 0;
            }
            return -spanCount;
        }
        if (orientation == 0) {
            if (i != 17) {
                if (i == 33) {
                    return -1;
                }
                if (i != 66) {
                    if (i == 130) {
                        return 1;
                    }
                    return 0;
                }
                return spanCount;
            }
            return -spanCount;
        }
        return 0;
    }

    protected int getNextViewPos(int i, int i2) {
        int iCalcOffsetToNextView = calcOffsetToNextView(i2);
        if (hitBorder(i, iCalcOffsetToNextView)) {
            return i;
        }
        return i + iCalcOffsetToNextView;
    }

    @Override // com.widget.recyclerView.GridLayoutManagerTV
    public View onFocusSearchFailed(View view, int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (super.onFocusSearchFailed(view, i, wVar, b0Var) == null) {
            return null;
        }
        return findViewByPosition(getNextViewPos(getPosition(view), i));
    }
}
