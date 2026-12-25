package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y1 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ z2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    y1(z2 z2Var, String str) {
        super(z2Var, true);
        this.f = z2Var;
        this.e = str;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.f.i)).beginAdUnitExposure(this.e, this.b);
    }
}
