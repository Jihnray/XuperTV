package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m3 extends k5 {
    private char c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f98d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f99e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k3 f100f;
    private final k3 g;
    private final k3 h;
    private final k3 i;
    private final k3 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final k3 f101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final k3 f102l;
    private final k3 m;
    private final k3 n;

    protected static Object z(String str) {
        if (str == null) {
            return null;
        }
        return new l3(str);
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    protected final String C() {
        String str;
        synchronized (this) {
            if (this.f99e == null) {
                if (((j5) this).a.Q() != null) {
                    this.f99e = ((j5) this).a.Q();
                } else {
                    this.f99e = ((j5) this).a.z().w();
                }
            }
            a4.n.i(this.f99e);
            str = this.f99e;
        }
        return str;
    }

    protected final boolean j() {
        return false;
    }

    public final k3 q() {
        return this.m;
    }

    public final k3 r() {
        return this.f100f;
    }

    public final k3 s() {
        return this.h;
    }

    public final k3 t() {
        return this.g;
    }

    public final k3 u() {
        return this.f102l;
    }

    public final k3 v() {
        return this.n;
    }

    public final k3 w() {
        return this.i;
    }

    public final k3 x() {
        return this.f101k;
    }

    public final k3 y() {
        return this.j;
    }

    static String A(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strB = B(z, obj);
        String strB2 = B(z, obj2);
        String strB3 = B(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb.append(str2);
            sb.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb.append(str3);
            sb.append(strB3);
        }
        return sb.toString();
    }

    static String B(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l2 = (Long) obj;
            if (Math.abs(l2.longValue()) < 100) {
                return obj.toString();
            }
            String str = obj.toString().charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l2.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof l3) {
                return ((l3) obj).a;
            }
            return z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strG = G(q4.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && G(className).equals(strG)) {
                sb.append(": ");
                sb.append(stackTraceElement);
                break;
            }
        }
        return sb.toString();
    }

    protected final void F(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(C(), i)) {
            Log.println(i, C(), A(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        a4.n.i(str);
        o4 o4VarG = ((j5) this).a.G();
        if (o4VarG == null) {
            Log.println(6, C(), "Scheduler not set. Not logging error/warn");
        } else if (o4VarG.n()) {
            o4VarG.z(new j3(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
        } else {
            Log.println(6, C(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    m3(q4 q4Var) {
        super(q4Var);
        this.c = (char) 0;
        this.f98d = -1L;
        this.f100f = new k3(this, 6, false, false);
        this.g = new k3(this, 6, true, false);
        this.h = new k3(this, 6, false, true);
        this.i = new k3(this, 5, false, false);
        this.j = new k3(this, 5, true, false);
        this.f101k = new k3(this, 5, false, true);
        this.f102l = new k3(this, 4, false, false);
        this.m = new k3(this, 3, false, false);
        this.n = new k3(this, 2, false, false);
    }

    private static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return str;
        }
        return str.substring(0, iLastIndexOf);
    }
}
