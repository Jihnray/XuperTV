package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w5 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ p6 f202e;

    w5(p6 p6Var, String str, String str2, Object obj, long j) {
        this.f202e = p6Var;
        this.a = str;
        this.b = str2;
        this.c = obj;
        this.f201d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f202e.M(this.a, this.b, this.c, this.f201d);
    }
}
