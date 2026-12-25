package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j2 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ d1 f;
    final /* synthetic */ z2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j2(z2 z2Var, String str, d1 d1Var) {
        super(z2Var, true);
        this.g = z2Var;
        this.e = str;
        this.f = d1Var;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.g.i)).getMaxUserProperties(this.e, this.f);
    }

    @Override // com.google.android.gms.internal.measurement.o2
    protected final void b() {
        this.f.a(null);
    }
}
