package ob;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class c {
    private final String a;
    private long b;

    public c(String str) {
        kotlin.jvm.internal.k.f(str, "trace");
        this.a = str;
        this.b = System.currentTimeMillis();
    }

    public final long a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final void c() {
        this.b = System.currentTimeMillis();
    }
}
