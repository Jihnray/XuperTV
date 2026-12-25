package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class r5 implements Runnable {
    public final /* synthetic */ p6 a;
    public final /* synthetic */ String b;

    public /* synthetic */ r5(p6 p6Var, String str) {
        this.a = p6Var;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p6 p6Var = this.a;
        if (((j5) p6Var).a.B().w(this.b)) {
            ((j5) p6Var).a.B().v();
        }
    }
}
