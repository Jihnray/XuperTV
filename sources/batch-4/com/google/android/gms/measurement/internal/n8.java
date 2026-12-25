package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n8 {
    private m8 a;
    final /* synthetic */ r8 b;

    n8(r8 r8Var) {
        this.b = r8Var;
    }

    final void a(long j) {
        this.a = new m8(this, ((j5) this.b).a.c().currentTimeMillis(), j);
        this.b.c.postDelayed(this.a, 2000L);
    }

    final void b() {
        this.b.h();
        m8 m8Var = this.a;
        if (m8Var != null) {
            this.b.c.removeCallbacks(m8Var);
        }
        ((j5) this.b).a.F().q.a(false);
    }
}
