package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a0 {
    public static Collection a(Object obj) {
        if ((obj instanceof fe.a) && !(obj instanceof fe.b)) {
            m(obj, "kotlin.collections.MutableCollection");
        }
        return e(obj);
    }

    public static List b(Object obj) {
        if (obj instanceof fe.a) {
            m(obj, "kotlin.collections.MutableList");
        }
        return f(obj);
    }

    public static Map c(Object obj) {
        if (obj instanceof fe.a) {
            m(obj, "kotlin.collections.MutableMap");
        }
        return g(obj);
    }

    public static Object d(Object obj, int i8) {
        if (obj != null && !i(obj, i8)) {
            m(obj, "kotlin.jvm.functions.Function" + i8);
        }
        return obj;
    }

    public static Collection e(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw l(e);
        }
    }

    public static List f(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw l(e);
        }
    }

    public static Map g(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            throw l(e);
        }
    }

    public static int h(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).getArity();
        }
        if (obj instanceof ee.a) {
            return 0;
        }
        if (obj instanceof ee.l) {
            return 1;
        }
        if (obj instanceof ee.p) {
            return 2;
        }
        if (obj instanceof ee.q) {
            return 3;
        }
        if (obj instanceof ee.r) {
            return 4;
        }
        if (obj instanceof ee.s) {
            return 5;
        }
        if (obj instanceof ee.t) {
            return 6;
        }
        if (obj instanceof ee.u) {
            return 7;
        }
        if (obj instanceof ee.v) {
            return 8;
        }
        if (obj instanceof ee.w) {
            return 9;
        }
        if (obj instanceof ee.b) {
            return 10;
        }
        if (obj instanceof ee.c) {
            return 11;
        }
        if (obj instanceof ee.d) {
            return 12;
        }
        if (obj instanceof ee.e) {
            return 13;
        }
        if (obj instanceof ee.f) {
            return 14;
        }
        if (obj instanceof ee.g) {
            return 15;
        }
        if (obj instanceof ee.h) {
            return 16;
        }
        if (obj instanceof ee.i) {
            return 17;
        }
        if (obj instanceof ee.j) {
            return 18;
        }
        if (obj instanceof ee.k) {
            return 19;
        }
        if (obj instanceof ee.m) {
            return 20;
        }
        if (obj instanceof ee.n) {
            return 21;
        }
        return obj instanceof ee.o ? 22 : -1;
    }

    public static boolean i(Object obj, int i8) {
        return (obj instanceof td.c) && h(obj) == i8;
    }

    public static boolean j(Object obj) {
        return (obj instanceof List) && !(obj instanceof fe.a);
    }

    private static <T extends Throwable> T k(T t) {
        return (T) k.l(t, a0.class.getName());
    }

    public static void m(Object obj, String str) {
        n((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void n(String str) {
        throw l(new ClassCastException(str));
    }

    public static ClassCastException l(ClassCastException classCastException) {
        throw ((ClassCastException) k(classCastException));
    }
}
