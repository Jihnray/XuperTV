package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m0 extends x {
    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, w4 w4Var, List list) {
        String str2;
        n0 n0Var = n0.ADD;
        int iOrdinal = x5.e(str).ordinal();
        int i = 0;
        if (iOrdinal == 3) {
            x5.h(n0.ASSIGN.name(), 2, list);
            q qVarB = w4Var.b((q) list.get(0));
            if (!(qVarB instanceof u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", qVarB.getClass().getCanonicalName()));
            }
            if (!w4Var.h(qVarB.f())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", qVarB.f()));
            }
            q qVarB2 = w4Var.b((q) list.get(1));
            w4Var.g(qVarB.f(), qVarB2);
            return qVarB2;
        }
        if (iOrdinal == 14) {
            x5.i(n0.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                q qVarB3 = w4Var.b((q) list.get(i2));
                if (!(qVarB3 instanceof u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", qVarB3.getClass().getCanonicalName()));
                }
                w4Var.f(qVarB3.f(), w4Var.b((q) list.get(i2 + 1)));
            }
            return q.N;
        }
        if (iOrdinal == 24) {
            x5.i(n0.EXPRESSION_LIST.name(), 1, list);
            q qVarB4 = q.N;
            while (i < list.size()) {
                qVarB4 = w4Var.b((q) list.get(i));
                if (qVarB4 instanceof h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i++;
            }
            return qVarB4;
        }
        if (iOrdinal == 33) {
            x5.h(n0.GET.name(), 1, list);
            q qVarB5 = w4Var.b((q) list.get(0));
            if (qVarB5 instanceof u) {
                return w4Var.d(qVarB5.f());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", qVarB5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            x5.h(n0.NULL.name(), 0, list);
            return q.O;
        }
        if (iOrdinal == 58) {
            x5.h(n0.SET_PROPERTY.name(), 3, list);
            q qVarB6 = w4Var.b((q) list.get(0));
            q qVarB7 = w4Var.b((q) list.get(1));
            q qVarB8 = w4Var.b((q) list.get(2));
            if (qVarB6 == q.N || qVarB6 == q.O) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", qVarB7.f(), qVarB6.f()));
            }
            if ((qVarB6 instanceof f) && (qVarB7 instanceof i)) {
                ((f) qVarB6).z(qVarB7.a().intValue(), qVarB8);
            } else if (qVarB6 instanceof m) {
                ((m) qVarB6).l(qVarB7.f(), qVarB8);
            }
            return qVarB8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new f();
            }
            f fVar = new f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                q qVarB9 = w4Var.b((q) it.next());
                if (qVarB9 instanceof h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                fVar.z(i, qVarB9);
                i++;
            }
            return fVar;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            n nVar = new n();
            while (i < list.size() - 1) {
                q qVarB10 = w4Var.b((q) list.get(i));
                q qVarB11 = w4Var.b((q) list.get(i + 1));
                if ((qVarB10 instanceof h) || (qVarB11 instanceof h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                nVar.l(qVarB10.f(), qVarB11);
                i += 2;
            }
            return nVar;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            x5.h(n0.GET_PROPERTY.name(), 2, list);
            q qVarB12 = w4Var.b((q) list.get(0));
            q qVarB13 = w4Var.b((q) list.get(1));
            if ((qVarB12 instanceof f) && x5.k(qVarB13)) {
                return ((f) qVarB12).s(qVarB13.a().intValue());
            }
            if (qVarB12 instanceof m) {
                return ((m) qVarB12).o(qVarB13.f());
            }
            if (qVarB12 instanceof u) {
                if ("length".equals(qVarB13.f())) {
                    return new i(Double.valueOf(qVarB12.f().length()));
                }
                if (x5.k(qVarB13) && qVarB13.a().doubleValue() < qVarB12.f().length()) {
                    return new u(String.valueOf(qVarB12.f().charAt(qVarB13.a().intValue())));
                }
            }
            return q.N;
        }
        switch (iOrdinal) {
            case 62:
                x5.h(n0.TYPEOF.name(), 1, list);
                q qVarB14 = w4Var.b((q) list.get(0));
                if (qVarB14 instanceof v) {
                    str2 = "undefined";
                } else if (qVarB14 instanceof g) {
                    str2 = "boolean";
                } else if (qVarB14 instanceof i) {
                    str2 = "number";
                } else if (qVarB14 instanceof u) {
                    str2 = "string";
                } else if (qVarB14 instanceof p) {
                    str2 = "function";
                } else {
                    if ((qVarB14 instanceof r) || (qVarB14 instanceof h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", qVarB14));
                    }
                    str2 = "object";
                }
                return new u(str2);
            case 63:
                x5.h(n0.UNDEFINED.name(), 0, list);
                return q.N;
            case 64:
                x5.i(n0.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    q qVarB15 = w4Var.b((q) it2.next());
                    if (!(qVarB15 instanceof u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", qVarB15.getClass().getCanonicalName()));
                    }
                    w4Var.e(qVarB15.f(), q.N);
                }
                return q.N;
            default:
                return super.b(str);
        }
    }

    protected m0() {
        this.a.add(n0.ASSIGN);
        this.a.add(n0.CONST);
        this.a.add(n0.CREATE_ARRAY);
        this.a.add(n0.CREATE_OBJECT);
        this.a.add(n0.EXPRESSION_LIST);
        this.a.add(n0.GET);
        this.a.add(n0.GET_INDEX);
        this.a.add(n0.GET_PROPERTY);
        this.a.add(n0.NULL);
        this.a.add(n0.SET_PROPERTY);
        this.a.add(n0.TYPEOF);
        this.a.add(n0.UNDEFINED);
        this.a.add(n0.VAR);
    }
}
