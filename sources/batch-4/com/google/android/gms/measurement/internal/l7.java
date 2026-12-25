package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l7 extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b8 f97e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l7(b8 b8Var, l5 l5Var) {
        super(l5Var);
        this.f97e = b8Var;
    }

    @Override // com.google.android.gms.measurement.internal.o
    public final void c() {
        b8 b8Var = this.f97e;
        b8Var.h();
        if (b8Var.z()) {
            ((j5) b8Var).a.b().v().a("Inactivity, disconnecting from the service");
            b8Var.Q();
        }
    }
}
