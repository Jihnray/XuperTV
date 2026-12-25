package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodPlayerWindow;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$c extends l implements ee.l<String, t> {
    final /* synthetic */ VodDetailsActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$c(VodDetailsActivity vodDetailsActivity) {
        super(1);
        this.e = vodDetailsActivity;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return t.a;
    }

    public final void invoke(String str) {
        if (this.e.isFinishing()) {
            return;
        }
        VodPlayerWindow vodPlayerWindow = (VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow);
        VodDetailsActivity vodDetailsActivity = this.e;
        String str2 = vodDetailsActivity.G;
        int i = vodDetailsActivity.I;
        String str3 = vodDetailsActivity.H;
        String str4 = vodDetailsActivity.J;
        int iH6 = VodDetailsActivity.h6(vodDetailsActivity);
        VodDetailsActivity vodDetailsActivity2 = this.e;
        boolean z = vodDetailsActivity2.L;
        boolean z2 = vodDetailsActivity2.V;
        String str5 = vodDetailsActivity2.W;
        String str6 = vodDetailsActivity2.X;
        if (str6 == null) {
            str6 = "";
        }
        vodPlayerWindow.g(str2, i, str3, str4, iH6, z, z2, str5, str6, vodDetailsActivity2.n0, VodDetailsActivity.m6(vodDetailsActivity2), VodDetailsActivity.l6(this.e));
    }
}
