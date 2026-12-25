package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c6 implements Runnable {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f42d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ p6 f43e;

    c6(p6 p6Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.f43e = p6Var;
        this.a = atomicReference;
        this.b = str2;
        this.c = str3;
        this.f42d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((j5) this.f43e).a.L().W(this.a, null, this.b, this.c, this.f42d);
    }
}
