package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e0 extends x {
    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, w4 w4Var, List list) {
        n0 n0Var = n0.ADD;
        int iOrdinal = x5.e(str).ordinal();
        if (iOrdinal == 1) {
            x5.h(n0.AND.name(), 2, list);
            q qVarB = w4Var.b((q) list.get(0));
            return !qVarB.h().booleanValue() ? qVarB : w4Var.b((q) list.get(1));
        }
        if (iOrdinal == 47) {
            x5.h(n0.NOT.name(), 1, list);
            return new g(Boolean.valueOf(!w4Var.b((q) list.get(0)).h().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.b(str);
        }
        x5.h(n0.OR.name(), 2, list);
        q qVarB2 = w4Var.b((q) list.get(0));
        return qVarB2.h().booleanValue() ? qVarB2 : w4Var.b((q) list.get(1));
    }

    protected e0() {
        this.a.add(n0.AND);
        this.a.add(n0.NOT);
        this.a.add(n0.OR);
    }
}
