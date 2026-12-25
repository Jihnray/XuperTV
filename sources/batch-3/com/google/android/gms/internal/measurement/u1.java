package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u1 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ d1 g;
    final /* synthetic */ z2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u1(z2 z2Var, String str, String str2, d1 d1Var) {
        super(z2Var, true);
        this.h = z2Var;
        this.e = str;
        this.f = str2;
        this.g = d1Var;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.h.i)).getConditionalUserProperties(this.e, this.f, this.g);
    }

    @Override // com.google.android.gms.internal.measurement.o2
    protected final void b() {
        this.g.a(null);
    }
}
