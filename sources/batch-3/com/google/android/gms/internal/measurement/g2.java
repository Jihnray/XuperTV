package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g2 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ boolean g;
    final /* synthetic */ d1 h;
    final /* synthetic */ z2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g2(z2 z2Var, String str, String str2, boolean z, d1 d1Var) {
        super(z2Var, true);
        this.i = z2Var;
        this.e = str;
        this.f = str2;
        this.g = z;
        this.h = d1Var;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.i.i)).getUserProperties(this.e, this.f, this.g, this.h);
    }

    @Override // com.google.android.gms.internal.measurement.o2
    protected final void b() {
        this.h.a(null);
    }
}
