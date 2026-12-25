package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Sh implements Runnable {
    public final /* synthetic */ ECommerceEvent a;
    public final /* synthetic */ hi b;

    public Sh(hi hiVar, ECommerceEvent eCommerceEvent) {
        this.b = hiVar;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportECommerce(this.a);
    }
}
