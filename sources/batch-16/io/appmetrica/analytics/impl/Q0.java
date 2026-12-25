package io.appmetrica.analytics.impl;

import android.location.Location;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Q0 implements Runnable {
    public final /* synthetic */ Location a;
    public final /* synthetic */ C0147u1 b;

    public Q0(C0147u1 c0147u1, Location location) {
        this.b = c0147u1;
        this.a = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0263z0 c0263z0 = this.b.a;
        Location location = this.a;
        c0263z0.getClass();
        C0241y0.c().a(location);
    }
}
