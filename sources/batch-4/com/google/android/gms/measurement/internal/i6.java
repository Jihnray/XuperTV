package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i6 implements Runnable {
    final /* synthetic */ Boolean a;
    final /* synthetic */ p6 b;

    i6(p6 p6Var, Boolean bool) {
        this.b = p6Var;
        this.a = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.O(this.a, true);
    }
}
