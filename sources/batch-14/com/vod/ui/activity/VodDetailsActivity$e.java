package com.vod.ui.activity;

import android.view.View;
import ca.j;
import ca.s1;
import com.vod.R$id;
import com.vod.R$string;
import com.vod.view.VodPlayerWindow;
import eb.e0;
import ee.p;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m2.n;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$e extends l implements p<View, Integer, t> {
    final /* synthetic */ VodDetailsActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$e(VodDetailsActivity vodDetailsActivity) {
        super(2);
        this.e = vodDetailsActivity;
    }

    public final void b(View view, int i) {
        k.f(view, "view");
        switch (i) {
            case 1:
                if (VodDetailsActivity.e6(this.e) != null) {
                    ((VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow)).o();
                }
                break;
            case 2:
                ((VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow)).r();
                break;
            case 3:
                if (!j.a.a()) {
                    if (!n.a.c()) {
                        VodDetailsActivity.c6(this.e);
                    } else {
                        VodDetailsActivity.c6(this.e);
                    }
                    break;
                }
                break;
            case 4:
                e0 e0Var = e0.a;
                if (e0Var.Q()) {
                    VodDetailsActivity vodDetailsActivity = this.e;
                    s1.h(vodDetailsActivity, vodDetailsActivity.getString(R$string.personal_set_pwd_visitor_tips), new int[0]);
                } else if (!e0Var.K()) {
                    VodDetailsActivity.b6(this.e);
                } else {
                    VodDetailsActivity vodDetailsActivity2 = this.e;
                    s1.h(vodDetailsActivity2, vodDetailsActivity2.getString(R$string.personal_goto_personal_get_vip), new int[0]);
                }
                break;
            case 5:
                if (!j.a.a()) {
                    if (!n.a.c()) {
                        VodDetailsActivity.d6(this.e);
                    } else {
                        VodDetailsActivity.d6(this.e);
                    }
                    break;
                }
                break;
            case 6:
                ((VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow)).q();
                break;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b((View) obj, ((Number) obj2).intValue());
        return t.a;
    }
}
