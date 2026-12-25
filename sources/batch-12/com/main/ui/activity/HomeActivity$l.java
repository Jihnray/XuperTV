package com.main.ui.activity;

import c9.y;
import com.main.R$id;
import com.open.leanback.widget.VerticalGridView;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$l extends l implements ee.a<t> {
    final /* synthetic */ HomeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$l(HomeActivity homeActivity) {
        super(0);
        this.e = homeActivity;
    }

    public final void b() {
        y yVarT6 = HomeActivity.t6(this.e);
        if (yVarT6 != null) {
            yVarT6.n(false);
        }
        HomeActivity.h6(this.e, false);
        HomeActivity homeActivity = this.e;
        int i = R$id.mGridTab;
        ((VerticalGridView) homeActivity.g6(i)).requestFocus();
        ((VerticalGridView) this.e.g6(i)).setSelectedPositionSmooth(HomeActivity.q6(this.e));
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
