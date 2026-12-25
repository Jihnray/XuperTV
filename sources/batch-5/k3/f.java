package k3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f {
    private static final f c = new a().a();
    private final long a;
    private final long b;

    public static final class a {
        private long a = 0L;
        private long b = 0L;

        public f a() {
            return new f(this.a, this.b);
        }

        public a b(long j2) {
            this.b = j2;
            return this;
        }

        public a c(long j2) {
            this.a = j2;
            return this;
        }

        a() {
        }
    }

    public static a c() {
        return new a();
    }

    @t5.d(tag = 2)
    public long a() {
        return this.b;
    }

    @t5.d(tag = 1)
    public long b() {
        return this.a;
    }

    f(long j2, long j8) {
        this.a = j2;
        this.b = j8;
    }
}
