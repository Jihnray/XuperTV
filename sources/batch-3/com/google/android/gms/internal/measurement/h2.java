package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h2 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ Object f;
    final /* synthetic */ z2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h2(z2 z2Var, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(z2Var, false);
        this.g = z2Var;
        this.e = str;
        this.f = obj;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.g.i)).logHealthData(5, this.e, h4.b.g0(this.f), h4.b.g0(null), h4.b.g0(null));
    }
}
