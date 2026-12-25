package com.module.view;

import com.module.R;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class c extends l implements ee.a<u9.d> {
    final /* synthetic */ MFInfoBar e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(MFInfoBar mFInfoBar) {
        super(0);
        this.e = mFInfoBar;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final u9.d invoke() {
        u9.d dVar = new u9.d();
        MFInfoBar mFInfoBar = this.e;
        String string = mFInfoBar.getContext().getResources().getString(R.string.vod_menu_player_1);
        k.e(string, "context.resources.getStr…string.vod_menu_player_1)");
        String string2 = mFInfoBar.getContext().getResources().getString(R.string.vod_menu_player_2);
        k.e(string2, "context.resources.getStr…string.vod_menu_player_2)");
        dVar.b(ud.j.c(new String[]{string, string2}));
        return dVar;
    }
}
