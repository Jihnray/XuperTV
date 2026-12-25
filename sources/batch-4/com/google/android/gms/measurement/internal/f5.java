package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class f5 implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ i5 b;

    f5(i5 i5Var, String str) {
        this.b = i5Var;
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.b.a.e();
        return this.b.a.W().c0(this.a);
    }
}
