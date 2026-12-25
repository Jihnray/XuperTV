package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b9 extends j {
    private final c c;

    public b9(c cVar) {
        super("internal.eventLogger");
        this.c = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        x5.h(this.a, 3, list);
        String strF = w4Var.b((q) list.get(0)).f();
        long jA = (long) x5.a(w4Var.b((q) list.get(1)).a().doubleValue());
        q qVarB = w4Var.b((q) list.get(2));
        this.c.e(strF, jA, qVarB instanceof n ? x5.g((n) qVarB) : new HashMap());
        return q.N;
    }
}
