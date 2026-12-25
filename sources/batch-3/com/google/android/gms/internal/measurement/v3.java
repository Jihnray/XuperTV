package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v3 {
    final y a;
    final w4 b;
    final w4 c;
    final a8 d;

    public final q a(w4 w4Var, u5... u5VarArr) {
        q qVarA = q.N;
        for (u5 u5Var : u5VarArr) {
            qVarA = z6.a(u5Var);
            x5.c(this.c);
            if ((qVarA instanceof r) || (qVarA instanceof p)) {
                qVarA = this.a.a(w4Var, qVarA);
            }
        }
        return qVarA;
    }

    public v3() {
        y yVar = new y();
        this.a = yVar;
        w4 w4Var = new w4(null, yVar);
        this.c = w4Var;
        this.b = w4Var.a();
        a8 a8Var = new a8();
        this.d = a8Var;
        w4Var.g("require", new ye(a8Var));
        a8Var.a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.u2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new af();
            }
        });
        w4Var.g("runtime.counter", new i(Double.valueOf(0.0d)));
    }
}
