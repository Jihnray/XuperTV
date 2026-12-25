package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n5 implements r4.g {
    final /* synthetic */ q4 a;

    n5(o5 o5Var, q4 q4Var) {
        this.a = q4Var;
    }

    @Override // r4.g
    public final boolean b() {
        return this.a.q() && Log.isLoggable(this.a.b().C(), 3);
    }
}
