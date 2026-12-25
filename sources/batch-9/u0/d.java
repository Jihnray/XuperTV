package u0;

import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    public static final d a = new d();
    private static boolean b;

    private d() {
    }

    public final void a(String str, String str2) {
        if (b && str2 != null) {
            Log.d(str, str2);
        }
    }
}
