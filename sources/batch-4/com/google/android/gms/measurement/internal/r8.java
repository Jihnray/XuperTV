package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r8 extends x3 {
    private Handler c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final q8 f165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final p8 f166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final n8 f167f;

    protected final boolean n() {
        return false;
    }

    r8(q4 q4Var) {
        super(q4Var);
        this.f165d = new q8(this);
        this.f166e = new p8(this);
        this.f167f = new n8(this);
    }

    static /* bridge */ /* synthetic */ void q(r8 r8Var, long j) {
        r8Var.h();
        r8Var.s();
        ((j5) r8Var).a.b().v().b("Activity paused, time", Long.valueOf(j));
        r8Var.f167f.a(j);
        if (((j5) r8Var).a.z().D()) {
            r8Var.f166e.b(j);
        }
    }

    static /* bridge */ /* synthetic */ void r(r8 r8Var, long j) {
        r8Var.h();
        r8Var.s();
        ((j5) r8Var).a.b().v().b("Activity resumed, time", Long.valueOf(j));
        if (((j5) r8Var).a.z().D() || ((j5) r8Var).a.F().q.b()) {
            r8Var.f166e.c(j);
        }
        r8Var.f167f.b();
        q8 q8Var = r8Var.f165d;
        q8Var.a.h();
        if (!((j5) q8Var.a).a.o()) {
            return;
        }
        q8Var.b(((j5) q8Var.a).a.c().currentTimeMillis(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.c == null) {
            this.c = new com.google.android.gms.internal.measurement.c1(Looper.getMainLooper());
        }
    }
}
