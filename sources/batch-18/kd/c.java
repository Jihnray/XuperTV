package kd;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c {
    private static boolean a = true;

    public static boolean e() {
        return a;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str) || !a) {
            return str;
        }
        try {
            return hb.b.a(str, hb.b.a);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str) || !a) {
            return str;
        }
        try {
            return hb.b.a(str, str2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str) || !a) {
            return str;
        }
        try {
            return hb.b.b(str, hb.b.a);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String d(String str, String str2) {
        if (TextUtils.isEmpty(str) || !a) {
            return str;
        }
        try {
            return hb.b.b(str, str2);
        } catch (Exception unused) {
            return "";
        }
    }
}
