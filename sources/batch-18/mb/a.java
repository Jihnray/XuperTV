package mb;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum a {
    SHOW_IN_BOTTOM,
    SHOW_IN_CENTER;

    public static a e(String str) {
        if ("1".equals(str)) {
            return SHOW_IN_BOTTOM;
        }
        return "2".equals(str) ? SHOW_IN_CENTER : SHOW_IN_CENTER;
    }
}
