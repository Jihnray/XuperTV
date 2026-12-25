package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b3 {
    private static final Object h = new Object();
    private final String a;
    private final y2 b;
    private final Object c;
    private final Object d;
    private final Object e = new Object();
    private volatile Object f = null;
    private volatile Object g = null;

    /* synthetic */ b3(String str, Object obj, Object obj2, y2 y2Var, r4.d dVar) {
        this.a = str;
        this.c = obj;
        this.d = obj2;
        this.b = y2Var;
    }

    public final String b() {
        return this.a;
    }

    public final Object a(Object obj) {
        synchronized (this.e) {
        }
        if (obj != null) {
            return obj;
        }
        if (z2.a == null) {
            return this.c;
        }
        synchronized (h) {
            if (c.a()) {
                return this.g == null ? this.c : this.g;
            }
            try {
                for (b3 b3Var : c3.b()) {
                    if (c.a()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    Object objB = null;
                    try {
                        y2 y2Var = b3Var.b;
                        if (y2Var != null) {
                            objB = y2Var.b();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (h) {
                        b3Var.g = objB;
                    }
                }
            } catch (SecurityException unused2) {
            }
            y2 y2Var2 = this.b;
            if (y2Var2 == null) {
                return this.c;
            }
            try {
                return y2Var2.b();
            } catch (IllegalStateException unused3) {
                return this.c;
            } catch (SecurityException unused4) {
                return this.c;
            }
        }
    }
}
