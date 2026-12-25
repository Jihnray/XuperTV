package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c2 extends o2 {
    final /* synthetic */ d1 e;
    final /* synthetic */ z2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c2(z2 z2Var, d1 d1Var) {
        super(z2Var, true);
        this.f = z2Var;
        this.e = d1Var;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.f.i)).getCachedAppInstanceId(this.e);
    }

    @Override // com.google.android.gms.internal.measurement.o2
    protected final void b() {
        this.e.a(null);
    }
}
