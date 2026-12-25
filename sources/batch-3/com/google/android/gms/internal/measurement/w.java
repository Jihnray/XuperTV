package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w extends x {
    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, w4 w4Var, List list) {
        n0 n0Var = n0.ADD;
        switch (x5.e(str).ordinal()) {
            case 4:
                x5.h(n0.BITWISE_AND.name(), 2, list);
                return new i(Double.valueOf(x5.b(w4Var.b((q) list.get(0)).a().doubleValue()) & x5.b(w4Var.b((q) list.get(1)).a().doubleValue())));
            case 5:
                x5.h(n0.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(x5.b(w4Var.b((q) list.get(0)).a().doubleValue()) << ((int) (x5.d(w4Var.b((q) list.get(1)).a().doubleValue()) & 31))));
            case 6:
                x5.h(n0.BITWISE_NOT.name(), 1, list);
                return new i(Double.valueOf(x5.b(w4Var.b((q) list.get(0)).a().doubleValue()) ^ (-1)));
            case 7:
                x5.h(n0.BITWISE_OR.name(), 2, list);
                return new i(Double.valueOf(x5.b(w4Var.b((q) list.get(0)).a().doubleValue()) | x5.b(w4Var.b((q) list.get(1)).a().doubleValue())));
            case 8:
                x5.h(n0.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(x5.b(w4Var.b((q) list.get(0)).a().doubleValue()) >> ((int) (x5.d(w4Var.b((q) list.get(1)).a().doubleValue()) & 31))));
            case 9:
                x5.h(n0.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(x5.d(w4Var.b((q) list.get(0)).a().doubleValue()) >>> ((int) (x5.d(w4Var.b((q) list.get(1)).a().doubleValue()) & 31))));
            case 10:
                x5.h(n0.BITWISE_XOR.name(), 2, list);
                return new i(Double.valueOf(x5.b(w4Var.b((q) list.get(0)).a().doubleValue()) ^ x5.b(w4Var.b((q) list.get(1)).a().doubleValue())));
            default:
                return super.b(str);
        }
    }

    public w() {
        this.a.add(n0.BITWISE_AND);
        this.a.add(n0.BITWISE_LEFT_SHIFT);
        this.a.add(n0.BITWISE_NOT);
        this.a.add(n0.BITWISE_OR);
        this.a.add(n0.BITWISE_RIGHT_SHIFT);
        this.a.add(n0.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.a.add(n0.BITWISE_XOR);
    }
}
