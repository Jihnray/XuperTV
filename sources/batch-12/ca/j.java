package ca;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j {
    public static final j a = new j();
    private static long b;

    private j() {
    }

    public final boolean a() {
        if (System.currentTimeMillis() - b < 1000) {
            return true;
        }
        b = System.currentTimeMillis();
        return false;
    }
}
