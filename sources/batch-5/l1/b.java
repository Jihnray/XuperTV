package l1;

import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static boolean e(int i8, int i9) {
        return i8 != Integer.MIN_VALUE && i9 != Integer.MIN_VALUE && i8 <= 512 && i9 <= 384;
    }

    public static boolean c(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean a(Uri uri) {
        if (c(uri) && uri.getPathSegments().contains("picker")) {
            return true;
        }
        return false;
    }

    public static boolean b(Uri uri) {
        if (c(uri) && !f(uri)) {
            return true;
        }
        return false;
    }

    public static boolean d(Uri uri) {
        if (c(uri) && f(uri)) {
            return true;
        }
        return false;
    }

    private static boolean f(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
