package com.module.view;

import android.widget.TextView;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class f extends l implements ee.a<TextView> {
    final /* synthetic */ NetConnectStatusView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(NetConnectStatusView netConnectStatusView) {
        super(0);
        this.e = netConnectStatusView;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final TextView invoke() {
        return new TextView(this.e.getContext());
    }
}
