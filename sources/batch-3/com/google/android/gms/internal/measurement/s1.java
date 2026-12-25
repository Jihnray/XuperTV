package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s1 extends o2 {
    final /* synthetic */ Bundle e;
    final /* synthetic */ z2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s1(z2 z2Var, Bundle bundle) {
        super(z2Var, true);
        this.f = z2Var;
        this.e = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.f.i)).setConditionalUserProperty(this.e, this.a);
    }
}
