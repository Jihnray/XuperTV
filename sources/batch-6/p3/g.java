package p3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g implements j3.b<String> {

    private static final class a {
        private static final g a = new g();
    }

    public static g a() {
        return a.a;
    }

    public static String b() {
        return (String) j3.d.c(f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public String get() {
        return b();
    }
}
