package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u4 implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ i5 f180d;

    u4(i5 i5Var, String str, String str2, String str3) {
        this.f180d = i5Var;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f180d.a.e();
        return this.f180d.a.W().d0(this.a, this.b, this.c);
    }
}
