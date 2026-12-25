package jd;

import android.text.TextUtils;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final a a = new a();
    private static String b = "3";
    private static String c = "";
    private static String d = "";
    private static String e = "";
    private static String f = "";
    private static String g = "";
    private static String h = "";
    private static String i = "";
    private static String j = "";
    private static String k = "";

    private a() {
    }

    public static void updateRuntimeConfig(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            d = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            f = str2;
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        c = str3;
    }

    public final String a() {
        return c;
    }

    public final String b() {
        return h;
    }

    public final String c() {
        return d;
    }

    public final String d() {
        return k;
    }

    public final String e() {
        return g;
    }

    public final String f() {
        return b;
    }

    public final String g() {
        return j;
    }

    public final String h() {
        return f;
    }

    public final String i() {
        return e;
    }

    public final String j() {
        return i;
    }

    public final void k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        k.f(str, "loginType");
        k.f(str2, "appId");
        k.f(str3, "appVersion");
        k.f(str4, "sn");
        k.f(str5, "reserve1");
        k.f(str6, "deviceToken");
        k.f(str7, "appLanguage");
        k.f(str8, "sysVersion");
        k.f(str9, "portalCode");
        k.f(str10, "b29");
        b = str;
        c = str2;
        d = str3;
        e = str4;
        f = str5;
        g = str6;
        h = str7;
        i = str8;
        j = str9;
        k = str10;
    }

    public final void l(String str) {
        k.f(str, "<set-?>");
        g = str;
    }

    public final void m(String str) {
        k.f(str, "<set-?>");
        j = str;
    }

    public final void n(String str) {
        k.f(str, "<set-?>");
        e = str;
    }
}
