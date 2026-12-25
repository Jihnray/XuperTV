package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Y0 implements Runnable {
    public final /* synthetic */ AdRevenue a;
    public final /* synthetic */ C0147u1 b;

    public Y0(C0147u1 c0147u1, AdRevenue adRevenue) {
        this.b = c0147u1;
        this.a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.b).reportAdRevenue(this.a);
    }
}
