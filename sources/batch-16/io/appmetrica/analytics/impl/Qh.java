package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Qh implements Runnable {
    public final /* synthetic */ AdRevenue a;
    public final /* synthetic */ hi b;

    public Qh(hi hiVar, AdRevenue adRevenue) {
        this.b = hiVar;
        this.a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportAdRevenue(this.a);
    }
}
