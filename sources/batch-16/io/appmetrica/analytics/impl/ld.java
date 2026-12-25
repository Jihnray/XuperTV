package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ld extends SafeRunnable {
    public final /* synthetic */ C0028od a;
    public final /* synthetic */ boolean b;

    public ld(C0028od c0028od, boolean z) {
        this.a = c0028od;
        this.b = z;
    }

    public final void runSafety() {
        C0028od.a(this.a).a(this.b, false);
    }
}
