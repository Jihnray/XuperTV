package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x5 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ p6 b;

    x5(p6 p6Var, long j) {
        this.b = p6Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.z(this.a, true);
        ((j5) this.b).a.L().S(new AtomicReference());
    }
}
