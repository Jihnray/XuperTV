package com.widget.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SpaceItemDecoration extends RecyclerView.o {
    private final int rightSpace;
    private final int sizeLen;
    private final int topSpace;

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        k.f(rect, "outRect");
        k.f(view, "view");
        k.f(recyclerView, "parent");
        k.f(b0Var, "state");
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        if (-1 == childLayoutPosition) {
            return;
        }
        int i = childLayoutPosition + 1;
        int i2 = this.sizeLen;
        if (i > i2) {
            rect.top = this.topSpace;
        }
        if (i % i2 != 0) {
            rect.right = this.rightSpace;
        }
    }

    public SpaceItemDecoration(int i, int i2, int i3) {
        this.topSpace = i;
        this.rightSpace = i2;
        this.sizeLen = i3;
    }
}
