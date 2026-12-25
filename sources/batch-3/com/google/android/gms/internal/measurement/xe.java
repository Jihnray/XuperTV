package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xe extends j {
    private final bf c;

    public xe(bf bfVar) {
        super("internal.registerCallback");
        this.c = bfVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        x5.h(this.a, 3, list);
        String strF = w4Var.b((q) list.get(0)).f();
        q qVarB = w4Var.b((q) list.get(1));
        if (!(qVarB instanceof p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        q qVarB2 = w4Var.b((q) list.get(2));
        if (!(qVarB2 instanceof n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        n nVar = (n) qVarB2;
        if (!nVar.k("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.c.a(strF, nVar.k("priority") ? x5.b(nVar.o("priority").a().doubleValue()) : 1000, (p) qVarB, nVar.o("type").f());
        return q.N;
    }
}
