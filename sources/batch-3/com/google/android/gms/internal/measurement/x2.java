package com.google.android.gms.internal.measurement;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x2 extends o2 {
    final /* synthetic */ Activity e;
    final /* synthetic */ y2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x2(y2 y2Var, Activity activity) {
        super(y2Var.a, true);
        this.f = y2Var;
        this.e = activity;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.f.a.i)).onActivityDestroyed(h4.b.g0(this.e), this.b);
    }
}
