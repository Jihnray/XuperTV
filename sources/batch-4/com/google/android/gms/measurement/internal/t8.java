package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t8 extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u8 f172e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t8(u8 u8Var, l5 l5Var) {
        super(l5Var);
        this.f172e = u8Var;
    }

    @Override // com.google.android.gms.measurement.internal.o
    public final void c() {
        this.f172e.m();
        ((j5) this.f172e).a.b().v().a("Starting upload from DelayedRunnable");
        this.f172e.b.C();
    }
}
