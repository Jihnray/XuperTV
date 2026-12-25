package bd;

import android.util.TypedValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c {
    private static int a(int i) {
        return (i >> 0) & 15;
    }

    public static boolean b(TypedValue typedValue) {
        return typedValue != null && typedValue.type == 5 && a(typedValue.data) == 0;
    }
}
