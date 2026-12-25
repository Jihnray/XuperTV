package com.widget.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.GridView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class GridViewTV extends GridView {
    public GridViewTV(Context context) {
        this(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        setChildrenDrawingOrderEnabled(true);
    }

    public GridViewTV(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (getSelectedItemPosition() != -1) {
            if (getFirstVisiblePosition() + i2 == getSelectedItemPosition()) {
                return i - 1;
            }
            if (i2 == i - 1) {
                return getSelectedItemPosition() - getFirstVisiblePosition();
            }
        }
        return i2;
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        if (hasFocus() && !super.isInTouchMode()) {
            return false;
        }
        return true;
    }

    public void setDefualtSelect(int i) {
        requestFocusFromTouch();
        setSelection(i);
    }
}
