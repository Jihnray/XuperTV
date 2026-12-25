package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class X0 implements Runnable {
    public final /* synthetic */ Revenue a;
    public final /* synthetic */ C0147u1 b;

    public X0(C0147u1 c0147u1, Revenue revenue) {
        this.b = c0147u1;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.b).reportRevenue(this.a);
    }
}
