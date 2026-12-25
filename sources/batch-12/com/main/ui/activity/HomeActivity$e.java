package com.main.ui.activity;

import kotlin.jvm.internal.l;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$e extends l implements ee.a<Integer> {
    final /* synthetic */ HomeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$e(HomeActivity homeActivity) {
        super(0);
        this.e = homeActivity;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Integer invoke() {
        return Integer.valueOf(AutoSizeUtils.dp2px(this.e, 236.0f));
    }
}
