package oa;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    public static int a(Context context) {
        return context.getSharedPreferences("UMPushConfig", 0).getInt("versionCode", 0);
    }

    public static String b(Context context, String str) {
        return context.getSharedPreferences("DomainCache", 0).getString(str, "");
    }

    public static void c(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("UMPushConfig", 0).edit();
        editorEdit.putInt("versionCode", i);
        editorEdit.apply();
    }
}
