package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodPlayerWindow;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$g extends l implements ee.a<t> {
    final /* synthetic */ VodDetailsActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$g(VodDetailsActivity vodDetailsActivity) {
        super(0);
        this.e = vodDetailsActivity;
    }

    public final void b() {
        VodPlayerWindow vodPlayerWindow = (VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow);
        if (vodPlayerWindow != null) {
            vodPlayerWindow.s();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
