package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n2 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ Object g;
    final /* synthetic */ boolean h;
    final /* synthetic */ z2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n2(z2 z2Var, String str, String str2, Object obj, boolean z) {
        super(z2Var, true);
        this.i = z2Var;
        this.e = str;
        this.f = str2;
        this.g = obj;
        this.h = z;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.i.i)).setUserProperty(this.e, this.f, h4.b.g0(this.g), this.h, this.a);
    }
}
