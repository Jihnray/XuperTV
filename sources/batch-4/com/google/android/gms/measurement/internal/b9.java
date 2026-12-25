package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b9 implements Callable {
    final /* synthetic */ t9 a;
    final /* synthetic */ g9 b;

    b9(g9 g9Var, t9 t9Var) {
        this.b = g9Var;
        this.a = t9Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        r4.b bVarV = this.b.V((String) a4.n.i(this.a.a));
        r4.a aVar = r4.a.c;
        if (bVarV.i(aVar) && r4.b.b(this.a.v).i(aVar)) {
            return this.b.S(this.a).e0();
        }
        this.b.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
