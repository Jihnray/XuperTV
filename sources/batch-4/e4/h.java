package e4;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h {
    private static Boolean a;
    private static Boolean b;
    private static Boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f479d;

    public static boolean b() {
        int i = x3.q.a;
        return "user".equals(Build.TYPE);
    }

    @TargetApi(21)
    public static boolean e(Context context) {
        if (b == null) {
            boolean z = false;
            if (k.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z = true;
            }
            b = Boolean.valueOf(z);
        }
        return b.booleanValue();
    }

    public static boolean f(Context context) {
        if (c == null) {
            boolean z = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z = false;
            }
            c = Boolean.valueOf(z);
        }
        return c.booleanValue();
    }

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f479d == null) {
            boolean z = false;
            if (k.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            f479d = Boolean.valueOf(z);
        }
        return f479d.booleanValue();
    }

    @TargetApi(20)
    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (a == null) {
            boolean z = false;
            if (k.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            a = Boolean.valueOf(z);
        }
        return a.booleanValue();
    }

    @TargetApi(26)
    public static boolean d(Context context) {
        if (!c(context) || k.g()) {
            if (e(context)) {
                if (!k.h() || k.k()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
