package g2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c {

    private static class b extends c {
        private volatile boolean a;

        b() {
            super();
        }

        @Override // g2.c
        public void b(boolean z) {
            this.a = z;
        }

        @Override // g2.c
        public void c() {
            if (this.a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    private c() {
    }

    abstract void b(boolean z);

    public abstract void c();

    public static c a() {
        return new b();
    }
}
