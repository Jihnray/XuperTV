package com.module.view;

import android.widget.ImageView;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class e extends l implements ee.a<ImageView> {
    final /* synthetic */ NetConnectStatusView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(NetConnectStatusView netConnectStatusView) {
        super(0);
        this.e = netConnectStatusView;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final ImageView invoke() {
        return new ImageView(this.e.getContext());
    }
}
