package com.vod.ui.activity;

import android.view.View;
import ee.p;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$d extends l implements p<View, Integer, t> {
    final /* synthetic */ VodDetailsActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$d(VodDetailsActivity vodDetailsActivity) {
        super(2);
        this.e = vodDetailsActivity;
    }

    public final void b(View view, int i) {
        k.f(view, "view");
        if (i == 1) {
            VodDetailsActivity.t6(this.e, "cast_type_director");
        } else {
            if (i != 2) {
                return;
            }
            VodDetailsActivity.t6(this.e, "cast_type_actor");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b((View) obj, ((Number) obj2).intValue());
        return t.a;
    }
}
