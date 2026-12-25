package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m2 extends o2 {
    final /* synthetic */ Long e;
    final /* synthetic */ String f;
    final /* synthetic */ String g;
    final /* synthetic */ Bundle h;
    final /* synthetic */ boolean i;
    final /* synthetic */ boolean j;
    final /* synthetic */ z2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m2(z2 z2Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(z2Var, true);
        this.k = z2Var;
        this.e = l;
        this.f = str;
        this.g = str2;
        this.h = bundle;
        this.i = z;
        this.j = z2;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        Long l = this.e;
        ((h1) a4.n.i(this.k.i)).logEvent(this.f, this.g, this.h, this.i, this.j, l == null ? this.a : l.longValue());
    }
}
