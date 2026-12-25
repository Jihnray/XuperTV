package com.google.android.gms.internal.measurement;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w2 extends o2 {
    final /* synthetic */ Activity e;
    final /* synthetic */ d1 f;
    final /* synthetic */ y2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w2(y2 y2Var, Activity activity, d1 d1Var) {
        super(y2Var.a, true);
        this.g = y2Var;
        this.e = activity;
        this.f = d1Var;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.g.a.i)).onActivitySaveInstanceState(h4.b.g0(this.e), this.f, this.b);
    }
}
