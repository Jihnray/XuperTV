package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class f9 {
    final String a;
    long b;

    /* synthetic */ f9(g9 g9Var, String str, r4.d0 d0Var) {
        this(g9Var, str);
    }

    /* synthetic */ f9(g9 g9Var, r4.d0 d0Var) {
        this(g9Var, g9Var.h0().q());
    }

    private f9(g9 g9Var, String str) {
        this.a = str;
        this.b = g9Var.c().elapsedRealtime();
    }
}
