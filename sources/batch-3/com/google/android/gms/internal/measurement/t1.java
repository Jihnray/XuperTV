package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t1 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ Bundle g;
    final /* synthetic */ z2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t1(z2 z2Var, String str, String str2, Bundle bundle) {
        super(z2Var, true);
        this.h = z2Var;
        this.e = str;
        this.f = str2;
        this.g = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.h.i)).clearConditionalUserProperty(this.e, this.f, this.g);
    }
}
