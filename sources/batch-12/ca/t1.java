package ca;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t1 {
    public static boolean a() {
        SharedPreferences sharedPreferencesG = l1.b.e().g();
        return sharedPreferencesG.getInt("key_last_version", 0) != sharedPreferencesG.getInt("key_current_version", 0);
    }

    public static void b(int i) {
        SharedPreferences sharedPreferencesG = l1.b.e().g();
        int i2 = sharedPreferencesG.getInt("key_current_version", 0);
        if (i2 == i) {
            return;
        }
        sharedPreferencesG.edit().putInt("key_last_version", i2).putInt("key_current_version", i).apply();
    }

    public static void c(int i, int i2) {
        l1.b.e().g().edit().putInt("key_last_version", i).putInt("key_current_version", i2).apply();
    }
}
