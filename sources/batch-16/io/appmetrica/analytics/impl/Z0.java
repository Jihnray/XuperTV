package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Z0 implements Runnable {
    public final /* synthetic */ ECommerceEvent a;
    public final /* synthetic */ C0147u1 b;

    public Z0(C0147u1 c0147u1, ECommerceEvent eCommerceEvent) {
        this.b = c0147u1;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.b).reportECommerce(this.a);
    }
}
