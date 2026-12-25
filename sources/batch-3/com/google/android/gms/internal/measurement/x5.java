package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x5 {
    public static n0 e(String str) {
        n0 n0VarA = null;
        if (str != null && !str.isEmpty()) {
            n0VarA = n0.a(Integer.parseInt(str));
        }
        if (n0VarA != null) {
            return n0VarA;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static boolean k(q qVar) {
        if (qVar == null) {
            return false;
        }
        Double dA = qVar.a();
        return !dA.isNaN() && dA.doubleValue() >= 0.0d && dA.equals(Double.valueOf(Math.floor(dA.doubleValue())));
    }

    public static int c(w4 w4Var) {
        int iB = b(w4Var.d("runtime.counter").a().doubleValue() + 1.0d);
        if (iB > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        w4Var.g("runtime.counter", new i(Double.valueOf(iB)));
        return iB;
    }

    public static Object f(q qVar) {
        if (q.O.equals(qVar)) {
            return null;
        }
        if (q.N.equals(qVar)) {
            return BuildConfig.FLAVOR;
        }
        if (qVar instanceof n) {
            return g((n) qVar);
        }
        if (!(qVar instanceof f)) {
            return !qVar.a().isNaN() ? qVar.a() : qVar.f();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((f) qVar).iterator();
        while (it.hasNext()) {
            Object objF = f((q) it.next());
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        return arrayList;
    }

    public static Map g(n nVar) {
        HashMap map = new HashMap();
        for (String str : nVar.b()) {
            Object objF = f(nVar.o(str));
            if (objF != null) {
                map.put(str, objF);
            }
        }
        return map;
    }

    public static double a(double d) {
        int i;
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (!Double.isInfinite(d) && d != 0.0d && d != 0.0d) {
            if (d > 0.0d) {
                i = 1;
            } else {
                i = -1;
            }
            double d2 = i;
            double dFloor = Math.floor(Math.abs(d));
            Double.isNaN(d2);
            return d2 * dFloor;
        }
        return d;
    }

    public static int b(double d) {
        int i;
        if (!Double.isNaN(d) && !Double.isInfinite(d) && d != 0.0d) {
            if (d > 0.0d) {
                i = 1;
            } else {
                i = -1;
            }
            double d2 = i;
            double dFloor = Math.floor(Math.abs(d));
            Double.isNaN(d2);
            return (int) ((d2 * dFloor) % 4.294967296E9d);
        }
        return 0;
    }

    public static long d(double d) {
        return ((long) b(d)) & 4294967295L;
    }

    public static void h(String str, int i, List list) {
        if (list.size() == i) {
        } else {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static void i(String str, int i, List list) {
        if (list.size() >= i) {
        } else {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static void j(String str, int i, List list) {
        if (list.size() <= i) {
        } else {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static boolean l(q qVar, q qVar2) {
        if (!qVar.getClass().equals(qVar2.getClass())) {
            return false;
        }
        if ((qVar instanceof v) || (qVar instanceof o)) {
            return true;
        }
        if (qVar instanceof i) {
            if (Double.isNaN(qVar.a().doubleValue()) || Double.isNaN(qVar2.a().doubleValue())) {
                return false;
            }
            return qVar.a().equals(qVar2.a());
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
}
