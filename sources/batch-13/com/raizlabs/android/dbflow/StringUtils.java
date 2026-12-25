package com.raizlabs.android.dbflow;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class StringUtils {
    public static boolean isNotNullOrEmpty(String str) {
        return (str == null || str.equals("") || str.length() <= 0) ? false : true;
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.equals("") || str.length() <= 0;
    }
}
