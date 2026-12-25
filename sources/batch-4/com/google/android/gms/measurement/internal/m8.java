package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m8 implements Runnable {
    final long a;
    final long b;
    final /* synthetic */ n8 c;

    m8(n8 n8Var, long j, long j2) {
        this.c = n8Var;
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((j5) this.c.b).a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.l8
            @Override // java.lang.Runnable
            public final void run() {
                m8 m8Var = this.a;
                n8 n8Var = m8Var.c;
                long j = m8Var.a;
                long j2 = m8Var.b;
                n8Var.b.h();
                ((j5) n8Var.b).a.b().q().a("Application going to the background");
                ((j5) n8Var.b).a.F().q.a(true);
                Bundle bundle = new Bundle();
                if (!((j5) n8Var.b).a.z().D()) {
                    n8Var.b.f166e.b(j2);
                    n8Var.b.f166e.d(false, false, j2);
                }
                ((j5) n8Var.b).a.I().v("auto", "_ab", j, bundle);
            }
        });
    }
}
