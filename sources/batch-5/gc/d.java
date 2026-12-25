package gc;

import bc.m0;
import yb.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    public static void a(String str) {
        m0.l.a().K(yb.d.e, e.l, f(str));
    }

    public static void b(String str, String str2) {
        m0.l.a().K(yb.d.c, e(str), f(str2));
    }

    public static void c(String str, String str2) {
        m0.l.a().K(yb.d.d, g(str), f(str2));
    }

    public static void d(String str, String str2) {
        m0.l.a().K(yb.d.b, h(str), f(str2));
    }

    private static e e(String str) {
        str.hashCode();
        switch (str) {
            case "battery":
                return e.i;
            case "disk":
                return e.e;
            case "ring":
                return e.h;
            case "mouse":
                return e.f;
            case "keyboard":
                return e.g;
            default:
                return e.l;
        }
    }

    private static yb.c f(String str) {
        str.hashCode();
        switch (str) {
            case "resume":
                return yb.c.d;
            case "stop":
                return yb.c.e;
            case "pause":
                return yb.c.c;
            case "start":
                return yb.c.b;
            default:
                return yb.c.b;
        }
    }

    private static e g(String str) {
        str.hashCode();
        if (!str.equals("home")) {
            if (!str.equals("task")) {
                return e.l;
            }
            return e.k;
        }
        return e.j;
    }

    private static e h(String str) {
        str.hashCode();
        switch (str) {
            case "cellular":
                return e.d;
            case "wlan":
                return e.c;
            case "wired":
                return e.b;
            default:
                return e.l;
        }
    }
}
