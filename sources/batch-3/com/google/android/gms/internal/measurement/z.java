package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z extends x {
    private static boolean d(q qVar, q qVar2) {
        if (qVar instanceof m) {
            qVar = new u(qVar.f());
        }
        if (qVar2 instanceof m) {
            qVar2 = new u(qVar2.f());
        }
        if ((qVar instanceof u) && (qVar2 instanceof u)) {
            return qVar.f().compareTo(qVar2.f()) < 0;
        }
        double dDoubleValue = qVar.a().doubleValue();
        double dDoubleValue2 = qVar2.a().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(q qVar, q qVar2) {
        if (qVar instanceof m) {
            qVar = new u(qVar.f());
        }
        if (qVar2 instanceof m) {
            qVar2 = new u(qVar2.f());
        }
        return (((qVar instanceof u) && (qVar2 instanceof u)) || !(Double.isNaN(qVar.a().doubleValue()) || Double.isNaN(qVar2.a().doubleValue()))) && !d(qVar2, qVar);
    }

    public z() {
        this.a.add(n0.EQUALS);
        this.a.add(n0.GREATER_THAN);
        this.a.add(n0.GREATER_THAN_EQUALS);
        this.a.add(n0.IDENTITY_EQUALS);
        this.a.add(n0.IDENTITY_NOT_EQUALS);
        this.a.add(n0.LESS_THAN);
        this.a.add(n0.LESS_THAN_EQUALS);
        this.a.add(n0.NOT_EQUALS);
    }

    private static boolean c(q qVar, q qVar2) {
        if (qVar.getClass().equals(qVar2.getClass())) {
            if ((qVar instanceof v) || (qVar instanceof o)) {
                return true;
            }
            if (qVar instanceof i) {
                if (Double.isNaN(qVar.a().doubleValue()) || Double.isNaN(qVar2.a().doubleValue()) || qVar.a().doubleValue() != qVar2.a().doubleValue()) {
                    return false;
                }
                return true;
            }
            if (qVar instanceof u) {
                return qVar.f().equals(qVar2.f());
            }
            if (qVar instanceof g) {
                return qVar.h().equals(qVar2.h());
            }
            if (qVar != qVar2) {
                return false;
            }
            return true;
        }
        if (((qVar instanceof v) || (qVar instanceof o)) && ((qVar2 instanceof v) || (qVar2 instanceof o))) {
            return true;
        }
        boolean z = qVar instanceof i;
        if (z && (qVar2 instanceof u)) {
            return c(qVar, new i(qVar2.a()));
        }
        boolean z2 = qVar instanceof u;
        if (z2 && (qVar2 instanceof i)) {
            return c(new i(qVar.a()), qVar2);
        }
        if (qVar instanceof g) {
            return c(new i(qVar.a()), qVar2);
        }
        if (qVar2 instanceof g) {
            return c(qVar, new i(qVar2.a()));
        }
        if ((!z2 && !z) || !(qVar2 instanceof m)) {
            if (!(qVar instanceof m) || (!(qVar2 instanceof u) && !(qVar2 instanceof i))) {
                return false;
            }
            return c(new u(qVar.f()), qVar2);
        }
        return c(qVar, new u(qVar2.f()));
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, w4 w4Var, List list) {
        boolean zC;
        boolean zC2;
        x5.h(x5.e(str).name(), 2, list);
        q qVarB = w4Var.b((q) list.get(0));
        q qVarB2 = w4Var.b((q) list.get(1));
        int iOrdinal = x5.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal != 48) {
                if (iOrdinal != 42) {
                    if (iOrdinal != 43) {
                        switch (iOrdinal) {
                            case 37:
                                zC = d(qVarB2, qVarB);
                                break;
                            case 38:
                                zC = e(qVarB2, qVarB);
                                break;
                            case 39:
                                zC = x5.l(qVarB, qVarB2);
                                break;
                            case 40:
                                zC2 = x5.l(qVarB, qVarB2);
                                break;
                            default:
                                return super.b(str);
                        }
                    } else {
                        zC = e(qVarB, qVarB2);
                    }
                } else {
                    zC = d(qVarB, qVarB2);
                }
            } else {
                zC2 = c(qVarB, qVarB2);
            }
            zC = !zC2;
        } else {
            zC = c(qVarB, qVarB2);
        }
        if (zC) {
            return q.S;
        }
        return q.T;
    }
}
