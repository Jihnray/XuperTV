package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Yh implements Runnable {
    public final /* synthetic */ AdRevenue a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hi c;

    public Yh(hi hiVar, AdRevenue adRevenue, boolean z) {
        this.c = hiVar;
        this.a = adRevenue;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.c;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportAdRevenue(this.a, this.b);
    }
}
