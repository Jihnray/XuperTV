package com.widget.utils;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SimpleItemDecoration extends RecyclerView.o {
    private boolean isEndSpace;
    private boolean isHorizontal;
    private int space;

    public SimpleItemDecoration(int i, boolean z, boolean z2) {
        this.space = i;
        this.isHorizontal = z;
        this.isEndSpace = z2;
    }

    public /* synthetic */ SimpleItemDecoration(int i, boolean z, boolean z2, int i2, g gVar) {
        this(i, z, (i2 & 4) != 0 ? true : z2);
    }

    public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
        k.f(rect, "outRect");
        k.f(recyclerView, "parent");
        if (!this.isEndSpace) {
            RecyclerView.h adapter = recyclerView.getAdapter();
            if (i == (adapter != null ? adapter.getItemCount() : 0) - 1) {
                return;
            }
        }
        if (this.isHorizontal) {
            rect.right = this.space;
        } else {
            rect.bottom = this.space;
        }
    }
}
