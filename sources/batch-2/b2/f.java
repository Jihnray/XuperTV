package b2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface f {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean a;

        boolean e() {
            return this.a;
        }

        a(boolean z) {
            this.a = z;
        }
    }

    boolean a();

    boolean b(e eVar);

    f c();

    void d(e eVar);

    void f(e eVar);

    boolean h(e eVar);

    boolean k(e eVar);
}
