package com.google.android.gms.internal.measurement;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w1 extends o2 {
    final /* synthetic */ Activity e;
    final /* synthetic */ String f;
    final /* synthetic */ String g;
    final /* synthetic */ z2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w1(z2 z2Var, Activity activity, String str, String str2) {
        super(z2Var, true);
        this.h = z2Var;
        this.e = activity;
        this.f = str;
        this.g = str2;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        ((h1) a4.n.i(this.h.i)).setCurrentScreen(h4.b.g0(this.e), this.f, this.g, this.a);
    }
}
