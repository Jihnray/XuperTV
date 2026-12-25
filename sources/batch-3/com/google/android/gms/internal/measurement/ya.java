package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ya {
    private static final Class a;
    private static final ob b;
    private static final ob c;
    private static final ob d;

    private static ob C(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (ob) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static ob a() {
        return c;
    }

    public static ob b() {
        return d;
    }

    public static ob b0() {
        return b;
    }

    static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = C(false);
        c = C(true);
        d = new qb();
    }

    static int Q(int i, Object obj, wa waVar) {
        if (!(obj instanceof q9)) {
            return m8.a(i << 3) + m8.B((la) obj, waVar);
        }
        int iA = m8.a(i << 3);
        int iA2 = ((q9) obj).a();
        return iA + m8.a(iA2) + iA2;
    }

    static Object c(int i, List list, i9 i9Var, Object obj, ob obVar) {
        if (i9Var == null) {
            return obj;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                if (i9Var.b(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    obj = d(i, iIntValue, obj, obVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!i9Var.b(iIntValue2)) {
                    obj = d(i, iIntValue2, obj, obVar);
                    it.remove();
                }
            }
        }
        return obj;
    }

    static Object d(int i, int i2, Object obj, ob obVar) {
        if (obj == null) {
            obj = obVar.e();
        }
        obVar.f(obj, i, i2);
        return obj;
    }

    public static void g(Class cls) {
        Class cls2;
        if (!f9.class.isAssignableFrom(cls) && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void h(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.i(i, list, z);
    }

    public static void i(int i, List list, hc hcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.c(i, list);
    }

    public static void j(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.B(i, list, z);
    }

    public static void k(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.o(i, list, z);
    }

    public static void l(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.l(i, list, z);
    }

    public static void m(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.t(i, list, z);
    }

    public static void n(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.E(i, list, z);
    }

    public static void o(int i, List list, hc hcVar, wa waVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((n8) hcVar).y(i, list.get(i2), waVar);
        }
    }

    public static void p(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.m(i, list, z);
    }

    public static void q(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.x(i, list, z);
    }

    public static void r(int i, List list, hc hcVar, wa waVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((n8) hcVar).F(i, list.get(i2), waVar);
        }
    }

    public static void s(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.A(i, list, z);
    }

    public static void t(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.b(i, list, z);
    }

    public static void u(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.w(i, list, z);
    }

    public static void v(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.H(i, list, z);
    }

    public static void w(int i, List list, hc hcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.r(i, list);
    }

    public static void x(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.k(i, list, z);
    }

    public static void y(int i, List list, hc hcVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hcVar.z(i, list, z);
    }

    static int A(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (m8.a(i << 3) + 1);
    }

    static void B(ga gaVar, Object obj, Object obj2, long j) {
        yb.x(obj, j, ga.b(yb.k(obj, j), yb.k(obj2, j)));
    }

    static int D(List list) {
        return list.size();
    }

    static int E(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = size * m8.D(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iD += m8.x((e8) list.get(i2));
        }
        return iD;
    }

    static int F(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * m8.D(i));
    }

    static int G(List list) {
        int iZ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g9) {
            g9 g9Var = (g9) list;
            iZ = 0;
            while (i < size) {
                iZ += m8.z(g9Var.f(i));
                i++;
            }
        } else {
            iZ = 0;
            while (i < size) {
                iZ += m8.z(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZ;
    }

    static int H(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (m8.a(i << 3) + 4);
    }

    static int I(List list) {
        return list.size() * 4;
    }

    static int J(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (m8.a(i << 3) + 8);
    }

    static int K(List list) {
        return list.size() * 8;
    }

    static int L(int i, List list, wa waVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iY += m8.y(i, (la) list.get(i2), waVar);
        }
        return iY;
    }

    static int M(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * m8.D(i));
    }

    static int N(List list) {
        int iZ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g9) {
            g9 g9Var = (g9) list;
            iZ = 0;
            while (i < size) {
                iZ += m8.z(g9Var.f(i));
                i++;
            }
        } else {
            iZ = 0;
            while (i < size) {
                iZ += m8.z(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZ;
    }

    static int O(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return P(list) + (list.size() * m8.D(i));
    }

    static int P(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof aa) {
            aa aaVar = (aa) list;
            iB = 0;
            while (i < size) {
                iB += m8.b(aaVar.b(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += m8.b(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iB;
    }

    static int R(int i, List list, wa waVar) {
        int iB;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = m8.D(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof q9) {
                iB = m8.A((q9) obj);
            } else {
                iB = m8.B((la) obj, waVar);
            }
            iD += iB;
        }
        return iD;
    }

    static int S(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * m8.D(i));
    }

    static int T(List list) {
        int iA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g9) {
            g9 g9Var = (g9) list;
            iA = 0;
            while (i < size) {
                int iF = g9Var.f(i);
                iA += m8.a((iF >> 31) ^ (iF + iF));
                i++;
            }
        } else {
            iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += m8.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iA;
    }

    static int U(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return V(list) + (size * m8.D(i));
    }

    static int V(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof aa) {
            aa aaVar = (aa) list;
            iB = 0;
            while (i < size) {
                long jB = aaVar.b(i);
                iB += m8.b((jB >> 63) ^ (jB + jB));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iB += m8.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iB;
    }

    static int W(int i, List list) {
        int iC;
        int iC2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iD = m8.D(i) * size;
        if (list instanceof s9) {
            s9 s9Var = (s9) list;
            while (i2 < size) {
                Object objQ = s9Var.q(i2);
                if (objQ instanceof e8) {
                    iC2 = m8.x((e8) objQ);
                } else {
                    iC2 = m8.C((String) objQ);
                }
                iD += iC2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof e8) {
                    iC = m8.x((e8) obj);
                } else {
                    iC = m8.C((String) obj);
                }
                iD += iC;
                i2++;
            }
        }
        return iD;
    }

    static int X(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Y(list) + (size * m8.D(i));
    }

    static int Y(List list) {
        int iA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g9) {
            g9 g9Var = (g9) list;
            iA = 0;
            while (i < size) {
                iA += m8.a(g9Var.f(i));
                i++;
            }
        } else {
            iA = 0;
            while (i < size) {
                iA += m8.a(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iA;
    }

    static int Z(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return a0(list) + (size * m8.D(i));
    }

    static int a0(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof aa) {
            aa aaVar = (aa) list;
            iB = 0;
            while (i < size) {
                iB += m8.b(aaVar.b(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += m8.b(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iB;
    }

    static void e(s8 s8Var, Object obj, Object obj2) {
        s8Var.a(obj2);
        throw null;
    }

    static void f(ob obVar, Object obj, Object obj2) {
        obVar.h(obj, obVar.d(obVar.c(obj), obVar.c(obj2)));
    }
}
