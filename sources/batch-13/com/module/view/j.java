package com.module.view;

import com.open.leanback.widget.HorizontalGridView;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class j extends l implements ee.l<Integer, t> {
    final /* synthetic */ VodSelectionView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(VodSelectionView vodSelectionView) {
        super(1);
        this.e = vodSelectionView;
    }

    public final void b(int i) {
        HorizontalGridView horizontalGridView = this.e.c;
        if (horizontalGridView == null) {
            return;
        }
        horizontalGridView.setSelectedPosition(i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Number) obj).intValue());
        return t.a;
    }
}
