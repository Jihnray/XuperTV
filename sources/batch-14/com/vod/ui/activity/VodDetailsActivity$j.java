package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodPlayerWindow;
import ee.p;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$j extends l implements p<Integer, Boolean, t> {
    final /* synthetic */ VodDetailsActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$j(VodDetailsActivity vodDetailsActivity) {
        super(2);
        this.e = vodDetailsActivity;
    }

    public final void b(int i, boolean z) {
        if (z) {
            ((VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow)).l(i);
        } else {
            ((VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow)).o();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
        return t.a;
    }
}
