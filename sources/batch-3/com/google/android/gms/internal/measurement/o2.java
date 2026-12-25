package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class o2 implements Runnable {
    final long a;
    final long b;
    final boolean c;
    final /* synthetic */ z2 d;

    abstract void a();

    protected void b() {
    }

    o2(z2 z2Var, boolean z) {
        this.d = z2Var;
        this.a = z2Var.b.currentTimeMillis();
        this.b = z2Var.b.elapsedRealtime();
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            this.d.k(e, false, this.c);
            b();
        }
    }
}
