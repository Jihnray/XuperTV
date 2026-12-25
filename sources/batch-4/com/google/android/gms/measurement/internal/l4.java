package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l4 implements Thread.UncaughtExceptionHandler {
    private final String a;
    final /* synthetic */ o4 b;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        ((j5) this.b).a.b().r().b(this.a, th);
    }

    public l4(o4 o4Var, String str) {
        this.b = o4Var;
        a4.n.i(str);
        this.a = str;
    }
}
