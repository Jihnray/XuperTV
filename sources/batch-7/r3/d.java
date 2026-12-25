package r3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements j3.b<r3.a> {

    private static final class a {
        private static final d a = new d();
    }

    public static d a() {
        return a.a;
    }

    public static r3.a c() {
        return (r3.a) j3.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public r3.a get() {
        return c();
    }
}
