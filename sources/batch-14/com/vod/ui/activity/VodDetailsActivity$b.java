package com.vod.ui.activity;

import com.titans.entity.CdnType;
import com.vod.R$id;
import com.vod.view.VodDetailBottomScrollView;
import com.vod.view.VodPlayerWindow;
import core.request.result.ActiveResult;
import core.request.result.LoginResult;
import ea.h;
import kotlin.jvm.internal.k;
import pc.n;
import wa.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodDetailsActivity$b implements h.a {
    final /* synthetic */ VodDetailsActivity a;

    VodDetailsActivity$b(VodDetailsActivity vodDetailsActivity) {
        this.a = vodDetailsActivity;
    }

    public void a(boolean z, String str, ActiveResult activeResult, LoginResult loginResult, String str2, String str3) {
        k.f(str, "errorCode");
        k.f(str2, "uri");
        k.f(str3, "accountType");
        if (!z) {
            VodDetailsActivity vodDetailsActivity = this.a;
            if (vodDetailsActivity.g0) {
                com.module.basemvp.a.F5(vodDetailsActivity, str, false, str2, null, null, null, null, 122, null);
                return;
            }
            return;
        }
        if (b.f(this.a.G) && b.f(this.a.H)) {
            if (k.a(this.a.H, CdnType.DIGITAL_TYPE_ICDN)) {
                VodPlayerWindow vodPlayerWindow = (VodPlayerWindow) this.a.Z5(R$id.mPlayerWindow);
                k.e(vodPlayerWindow, "mPlayerWindow");
                VodDetailsActivity vodDetailsActivity2 = this.a;
                String str4 = vodDetailsActivity2.G;
                int i = vodDetailsActivity2.I;
                String str5 = vodDetailsActivity2.H;
                String str6 = vodDetailsActivity2.J;
                int playIndex = ((VodDetailBottomScrollView) vodDetailsActivity2.Z5(R$id.mScrollView)).getPlayIndex();
                VodDetailsActivity vodDetailsActivity3 = this.a;
                boolean z2 = vodDetailsActivity3.L;
                boolean z3 = vodDetailsActivity3.V;
                String str7 = vodDetailsActivity3.W;
                String str8 = vodDetailsActivity3.X;
                if (str8 == null) {
                    str8 = "";
                }
                vodPlayerWindow.g(str4, i, str5, str6, playIndex, z2, z3, str7, str8, vodDetailsActivity3.n0, (3072 & 1024) != 0 ? 0 : 0, (3072 & 2048) != 0 ? 1 : 0);
            } else {
                VodDetailsActivity.n6(this.a);
            }
            n nVar = (n) this.a.h5();
            VodDetailsActivity vodDetailsActivity4 = this.a;
            nVar.f(vodDetailsActivity4.G, vodDetailsActivity4.H, "0");
            VodDetailsActivity vodDetailsActivity5 = this.a;
            if (vodDetailsActivity5.L) {
                ((n) vodDetailsActivity5.h5()).T2(this.a.G, "10");
                return;
            }
            n nVar2 = (n) vodDetailsActivity5.h5();
            VodDetailsActivity vodDetailsActivity6 = this.a;
            nVar2.M1(vodDetailsActivity6.H, vodDetailsActivity6.G, 0, 10);
        }
    }
}
