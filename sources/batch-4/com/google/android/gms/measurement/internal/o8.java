package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class o8 extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ p8 f126e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o8(p8 p8Var, l5 l5Var) {
        super(l5Var);
        this.f126e = p8Var;
    }

    @Override // com.google.android.gms.measurement.internal.o
    public final void c() {
        p8 p8Var = this.f126e;
        p8Var.f141d.h();
        p8Var.d(false, false, ((j5) p8Var.f141d).a.c().elapsedRealtime());
        ((j5) p8Var.f141d).a.y().n(((j5) p8Var.f141d).a.c().elapsedRealtime());
    }
}
