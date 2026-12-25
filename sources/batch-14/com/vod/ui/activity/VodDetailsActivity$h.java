package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodDetailLeftPanel;
import com.vod.view.VodPlayerWindow;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import pc.n;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$h extends l implements ee.l<String, t> {
    final /* synthetic */ VodDetailsActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$h(VodDetailsActivity vodDetailsActivity) {
        super(1);
        this.e = vodDetailsActivity;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return t.a;
    }

    public final void invoke(String str) {
        k.f(str, "it");
        VodDetailsActivity vodDetailsActivity = this.e;
        vodDetailsActivity.G = str;
        ((VodDetailLeftPanel) vodDetailsActivity.Z5(R$id.llMeun)).setContentId(str);
        VodDetailsActivity vodDetailsActivity2 = this.e;
        int i = R$id.mPlayerWindow;
        VodPlayerWindow vodPlayerWindow = (VodPlayerWindow) vodDetailsActivity2.Z5(i);
        if (vodPlayerWindow != null) {
            vodPlayerWindow.n();
        }
        VodDetailsActivity.n6(this.e);
        ((VodPlayerWindow) this.e.Z5(i)).m();
        n nVar = (n) this.e.h5();
        VodDetailsActivity vodDetailsActivity3 = this.e;
        nVar.f(vodDetailsActivity3.G, vodDetailsActivity3.H, "0");
    }
}
