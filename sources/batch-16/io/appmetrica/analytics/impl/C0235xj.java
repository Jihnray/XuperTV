package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0235xj implements Ra {
    public final /* synthetic */ Revenue a;

    public C0235xj(Revenue revenue) {
        this.a = revenue;
    }

    public final void a(Sa sa) {
        sa.reportRevenue(this.a);
    }
}
