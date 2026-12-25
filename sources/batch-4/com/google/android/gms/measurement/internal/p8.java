package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.hd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p8 {
    protected long a;
    protected long b;
    private final o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ r8 f141d;

    public p8(r8 r8Var) {
        this.f141d = r8Var;
        this.c = new o8(this, ((j5) r8Var).a);
        long jElapsedRealtime = ((j5) r8Var).a.c().elapsedRealtime();
        this.a = jElapsedRealtime;
        this.b = jElapsedRealtime;
    }

    final void a() {
        this.c.b();
        this.a = 0L;
        this.b = 0L;
    }

    final void b(long j) {
        this.c.b();
    }

    final void c(long j) {
        this.f141d.h();
        this.c.b();
        this.a = j;
        this.b = j;
    }

    public final boolean d(boolean z, boolean z2, long j) {
        this.f141d.h();
        this.f141d.i();
        hd.c();
        if (!((j5) this.f141d).a.z().B(null, c3.f38f0) || ((j5) this.f141d).a.o()) {
            ((j5) this.f141d).a.F().o.b(((j5) this.f141d).a.c().currentTimeMillis());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            ((j5) this.f141d).a.b().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.b;
            this.b = j;
        }
        ((j5) this.f141d).a.b().v().b("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        o9.y(((j5) this.f141d).a.K().s(!((j5) this.f141d).a.z().D()), bundle, true);
        if (!z2) {
            ((j5) this.f141d).a.I().u("auto", "_e", bundle);
        }
        this.a = j;
        this.c.b();
        this.c.d(3600000L);
        return true;
    }
}
