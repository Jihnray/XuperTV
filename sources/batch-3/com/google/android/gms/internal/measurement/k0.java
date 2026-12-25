package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k0 extends x {
    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, w4 w4Var, List list) {
        n0 n0Var = n0.ADD;
        int iOrdinal = x5.e(str).ordinal();
        if (iOrdinal == 0) {
            x5.h(n0.ADD.name(), 2, list);
            q qVarB = w4Var.b((q) list.get(0));
            q qVarB2 = w4Var.b((q) list.get(1));
            return ((qVarB instanceof m) || (qVarB instanceof u) || (qVarB2 instanceof m) || (qVarB2 instanceof u)) ? new u(String.valueOf(qVarB.f()).concat(String.valueOf(qVarB2.f()))) : new i(Double.valueOf(qVarB.a().doubleValue() + qVarB2.a().doubleValue()));
        }
        if (iOrdinal == 21) {
            x5.h(n0.DIVIDE.name(), 2, list);
            return new i(Double.valueOf(w4Var.b((q) list.get(0)).a().doubleValue() / w4Var.b((q) list.get(1)).a().doubleValue()));
        }
        if (iOrdinal == 59) {
            x5.h(n0.SUBTRACT.name(), 2, list);
            return new i(Double.valueOf(w4Var.b((q) list.get(0)).a().doubleValue() + new i(Double.valueOf(-w4Var.b((q) list.get(1)).a().doubleValue())).a().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            x5.h(str, 2, list);
            q qVarB3 = w4Var.b((q) list.get(0));
            w4Var.b((q) list.get(1));
            return qVarB3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            x5.h(str, 1, list);
            return w4Var.b((q) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                x5.h(n0.MODULUS.name(), 2, list);
                return new i(Double.valueOf(w4Var.b((q) list.get(0)).a().doubleValue() % w4Var.b((q) list.get(1)).a().doubleValue()));
            case 45:
                x5.h(n0.MULTIPLY.name(), 2, list);
                return new i(Double.valueOf(w4Var.b((q) list.get(0)).a().doubleValue() * w4Var.b((q) list.get(1)).a().doubleValue()));
            case 46:
                x5.h(n0.NEGATE.name(), 1, list);
                return new i(Double.valueOf(-w4Var.b((q) list.get(0)).a().doubleValue()));
            default:
                return super.b(str);
        }
    }

    protected k0() {
        this.a.add(n0.ADD);
        this.a.add(n0.DIVIDE);
        this.a.add(n0.MODULUS);
        this.a.add(n0.MULTIPLY);
        this.a.add(n0.NEGATE);
        this.a.add(n0.POST_DECREMENT);
        this.a.add(n0.POST_INCREMENT);
        this.a.add(n0.PRE_DECREMENT);
        this.a.add(n0.PRE_INCREMENT);
        this.a.add(n0.SUBTRACT);
    }
}
