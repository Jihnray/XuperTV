package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l6 implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ p6 b;

    l6(p6 p6Var, boolean z) {
        this.b = p6Var;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = ((j5) this.b).a.o();
        boolean zN = ((j5) this.b).a.n();
        ((j5) this.b).a.k(this.a);
        if (zN == this.a) {
            ((j5) this.b).a.b().v().b("Default data collection state already set to", Boolean.valueOf(this.a));
        }
        if (((j5) this.b).a.o() == zO || ((j5) this.b).a.o() != ((j5) this.b).a.n()) {
            ((j5) this.b).a.b().x().c("Default data collection is different than actual status", Boolean.valueOf(this.a), Boolean.valueOf(zO));
        }
        this.b.P();
    }
}
