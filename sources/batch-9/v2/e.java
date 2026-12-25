package v2;

import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    private static final StringBuilder a = new StringBuilder();

    public static void a(String str) {
        StringBuilder sb = a;
        if (sb.length() > 0) {
            sb.append("_");
        }
        sb.append(str);
    }

    public static void b(String str) {
        Log.d("MarkCoreUtil", "tag=" + str);
    }

    public static void c(String str, long j) {
        Log.d("MarkCoreUtil", "tag=" + str + " cost=" + j);
    }

    public static void d(int i, String str) {
        Log.d("MarkCoreUtil", "key=" + i + " info=" + str);
    }
}
