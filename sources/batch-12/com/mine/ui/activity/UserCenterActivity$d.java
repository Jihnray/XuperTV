package com.mine.ui.activity;

import com.mine.R$id;
import com.open.leanback.widget.VerticalGridView;
import ee.a;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class UserCenterActivity$d extends l implements a<t> {
    final /* synthetic */ UserCenterActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserCenterActivity$d(UserCenterActivity userCenterActivity) {
        super(0);
        this.e = userCenterActivity;
    }

    public final void b() {
        ((VerticalGridView) this.e.X5(R$id.mTabRecyclerview)).requestFocus();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
