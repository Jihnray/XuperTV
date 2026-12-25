package bd;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b {
    public static void e(View view) {
        b(view, 3, 3);
    }

    public static void f(View view, int i) {
        b(view, 4, i);
    }

    public static void c(View view) {
        b(view, 16, 3);
    }

    public static void d(View view) {
        b(view, 8, 3);
    }

    public static void a(View view) {
        e(view);
        d(view);
        c(view);
        f(view, 3);
    }

    public static void b(View view, int i, int i2) {
        com.zhy.autolayout.a aVarC = com.zhy.autolayout.a.c(view, i, i2);
        if (aVarC != null) {
            aVarC.b(view);
        }
    }

    public static int g(int i) {
        return (int) (((i * 1.0f) / ad.a.d().b()) * ad.a.d().f());
    }

    public static int h(int i) {
        int iF = ad.a.d().f();
        int iB = ad.a.d().b();
        int i2 = i * iF;
        if (i2 % iB == 0) {
            return i2 / iB;
        }
        return (i2 / iB) + 1;
    }

    public static float i() {
        return (ad.a.d().g() * 1.0f) / ad.a.d().c();
    }

    public static int j(int i) {
        return (int) (((i * 1.0f) / ad.a.d().c()) * ad.a.d().g());
    }

    public static int k(int i) {
        int iG = ad.a.d().g();
        int iC = ad.a.d().c();
        int i2 = i * iG;
        if (i2 % iC == 0) {
            return i2 / iC;
        }
        return (i2 / iC) + 1;
    }
}
