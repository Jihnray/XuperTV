package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class yb {
    private static final Unsafe a;
    private static final Class b;
    private static final boolean c;
    private static final xb d;
    private static final boolean e;
    private static final boolean f;
    static final long g;
    static final boolean h;

    private yb() {
    }

    static boolean C() {
        return f;
    }

    static boolean D() {
        return e;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040 */
    static {
        boolean z;
        boolean z2;
        xb xbVar;
        Unsafe unsafeL = l();
        a = unsafeL;
        b = p7.a();
        Class<?> cls = Long.TYPE;
        boolean zA = A(cls);
        c = zA;
        boolean zA2 = A(Integer.TYPE);
        xb vbVar = null;
        if (unsafeL != null) {
            if (zA) {
                vbVar = new wb(unsafeL);
            } else if (zA2) {
                vbVar = new vb(unsafeL);
            }
        }
        d = vbVar;
        if (vbVar == null) {
            z = false;
        } else {
            try {
                Class<?> cls2 = vbVar.a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                if (b() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                m(th);
            }
        }
        e = z;
        xb xbVar2 = d;
        if (xbVar2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls3 = xbVar2.a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class<?> cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                m(th2);
                z2 = false;
            }
        }
        f = z2;
        g = E(byte[].class);
        E(boolean[].class);
        a(boolean[].class);
        E(int[].class);
        a(int[].class);
        E(long[].class);
        a(long[].class);
        E(float[].class);
        a(float[].class);
        E(double[].class);
        a(double[].class);
        E(Object[].class);
        a(Object[].class);
        Field fieldB = b();
        if (fieldB != null && (xbVar = d) != null) {
            xbVar.l(fieldB);
        }
        h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i = p7.a;
        try {
            Class cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean B(Object obj, long j) {
        return d.g(obj, j);
    }

    private static int E(Class cls) {
        if (f) {
            return d.h(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f) {
            return d.i(cls);
        }
        return -1;
    }

    private static Field b() {
        int i = p7.a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j, byte b2) {
        long j3 = (-4) & j;
        xb xbVar = d;
        int i = ((((int) j) ^ (-1)) & 3) << 3;
        xbVar.n(obj, j3, ((255 & b2) << i) | (xbVar.j(obj, j3) & ((255 << i) ^ (-1))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j, byte b2) {
        long j3 = (-4) & j;
        xb xbVar = d;
        int i = (((int) j) & 3) << 3;
        xbVar.n(obj, j3, ((255 & b2) << i) | (xbVar.j(obj, j3) & ((255 << i) ^ (-1))));
    }

    static double f(Object obj, long j) {
        return d.a(obj, j);
    }

    static float g(Object obj, long j) {
        return d.b(obj, j);
    }

    static int h(Object obj, long j) {
        return d.j(obj, j);
    }

    static long i(Object obj, long j) {
        return d.k(obj, j);
    }

    static Object j(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static Object k(Object obj, long j) {
        return d.m(obj, j);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new ub());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(yb.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j, boolean z) {
        d.c(obj, j, z);
    }

    static void s(byte[] bArr, long j, byte b2) {
        d.d(bArr, g + j, b2);
    }

    static void t(Object obj, long j, double d2) {
        d.e(obj, j, d2);
    }

    static void u(Object obj, long j, float f3) {
        d.f(obj, j, f3);
    }

    static void v(Object obj, long j, int i) {
        d.n(obj, j, i);
    }

    static void w(Object obj, long j, long j3) {
        d.o(obj, j, j3);
    }

    static void x(Object obj, long j, Object obj2) {
        d.p(obj, j, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j) {
        return ((byte) ((d.j(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j) {
        return ((byte) ((d.j(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
