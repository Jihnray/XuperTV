package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0257yj implements Ra {
    public final /* synthetic */ ECommerceEvent a;

    public C0257yj(ECommerceEvent eCommerceEvent) {
        this.a = eCommerceEvent;
    }

    public final void a(Sa sa) {
        sa.reportECommerce(this.a);
    }
}
