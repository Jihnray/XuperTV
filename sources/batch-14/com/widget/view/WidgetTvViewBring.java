package com.widget.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class WidgetTvViewBring {
    private int position = 0;

    public WidgetTvViewBring() {
    }

    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.position;
        if (i3 != -1) {
            int i4 = i - 1;
            if (i2 == i4) {
                return i3;
            }
            if (i2 == i3) {
                return i4;
            }
        }
        return i2;
    }

    public WidgetTvViewBring(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    public void bringChildToFront(ViewGroup viewGroup, View view) {
        int iIndexOfChild = viewGroup.indexOfChild(view);
        this.position = iIndexOfChild;
        if (iIndexOfChild != -1) {
            viewGroup.postInvalidate();
        }
    }
}
