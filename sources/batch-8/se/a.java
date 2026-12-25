package se;

import android.util.Log;
import java.util.logging.Level;
import re.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements g {
    private static final boolean b;
    private final String a;

    static {
        boolean z;
        try {
            Class.forName("android.util.Log");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        b = z;
    }

    public static boolean c() {
        return b;
    }

    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(d(level), this.a, str);
        }
    }

    public void b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(d(level), this.a, str + "\n" + Log.getStackTraceString(th));
        }
    }

    public a(String str) {
        this.a = str;
    }

    private int d(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            if (iIntValue < 500) {
                return 2;
            }
            return 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        if (iIntValue < 1000) {
            return 5;
        }
        return 6;
    }
}
