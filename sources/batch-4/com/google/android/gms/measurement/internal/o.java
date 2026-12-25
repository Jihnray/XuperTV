package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Handler f117d;
    private final l5 a;
    private final Runnable b;
    private volatile long c;

    public abstract void c();

    public final boolean e() {
        return this.c != 0;
    }

    private final Handler f() {
        Handler handler;
        if (f117d != null) {
            return f117d;
        }
        synchronized (o.class) {
            if (f117d == null) {
                f117d = new com.google.android.gms.internal.measurement.c1(this.a.f().getMainLooper());
            }
            handler = f117d;
        }
        return handler;
    }

    final void b() {
        this.c = 0L;
        f().removeCallbacks(this.b);
    }

    o(l5 l5Var) {
        a4.n.i(l5Var);
        this.a = l5Var;
        this.b = new n(this, l5Var);
    }

    public final void d(long j) {
        b();
        if (j >= 0) {
            this.c = this.a.c().currentTimeMillis();
            if (!f().postDelayed(this.b, j)) {
                this.a.b().r().b("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }
}
