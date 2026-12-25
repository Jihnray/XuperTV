package com.vod.ui.activity;

import android.content.Intent;
import core.request.result.AssetData;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$k extends l implements ee.l<Intent, Intent> {
    final /* synthetic */ String e;
    final /* synthetic */ VodDetailsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$k(String str, VodDetailsActivity vodDetailsActivity) {
        super(1);
        this.e = str;
        this.f = vodDetailsActivity;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Intent invoke(Intent intent) {
        k.f(intent, "intent");
        intent.putExtra("extra_has_detail", false);
        intent.putExtra("cast_type", this.e);
        AssetData assetDataE6 = VodDetailsActivity.e6(this.f);
        k.c(assetDataE6);
        intent.putExtra("extra_imdb", assetDataE6.getKeyWords());
        AssetData assetDataE7 = VodDetailsActivity.e6(this.f);
        k.c(assetDataE7);
        intent.putExtra("extra_content_id", assetDataE7.getContentId());
        Intent intentPutExtra = intent.putExtra("extra_type", this.f.H);
        k.e(intentPutExtra, "intent.putExtra(ActorDet…tivity.EXTRA_TYPE, mType)");
        return intentPutExtra;
    }
}
