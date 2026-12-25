package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class id extends SafeRunnable {
    public final /* synthetic */ C0028od a;
    public final /* synthetic */ AdRevenue b;
    public final /* synthetic */ boolean c;

    public id(C0028od c0028od, AdRevenue adRevenue, boolean z) {
        this.a = c0028od;
        this.b = adRevenue;
        this.c = z;
    }

    public final void runSafety() {
        C0028od.a(this.a).reportAdRevenue(this.b, this.c);
    }
}
