package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ph implements Runnable {
    public final /* synthetic */ Revenue a;
    public final /* synthetic */ hi b;

    public Ph(hi hiVar, Revenue revenue) {
        this.b = hiVar;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportRevenue(this.a);
    }
}
