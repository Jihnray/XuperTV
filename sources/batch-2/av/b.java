package av;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static volatile boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f210b;

    public static native String a(String str, String str2, String str3);

    public static native void b();

    public static native String c();

    public static native String d(String str, int i, int i2, int i3, int i4);

    public static native String e(String str);

    public static native String f(String str);

    public static native String g(String str);

    public static native String h(String str, String str2);

    public static native String i(String str);

    public static boolean l() {
        if (f210b) {
            return true;
        }
        synchronized (b.class) {
            try {
                if (f210b) {
                    return true;
                }
                if (!a) {
                    a = true;
                    try {
                        System.loadLibrary("ijkext");
                        f210b = true;
                    } catch (Throwable unused) {
                        f210b = false;
                    }
                }
                return f210b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
