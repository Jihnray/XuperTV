package k3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    private static final c c = new a().a();
    private final long a;
    private final b b;

    public static final class a {
        private long a = 0L;
        private b b = b.REASON_UNKNOWN;

        public c a() {
            return new c(this.a, this.b);
        }

        public a b(long j2) {
            this.a = j2;
            return this;
        }

        public a c(b bVar) {
            this.b = bVar;
            return this;
        }

        a() {
        }
    }

    public enum b implements t5.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int a;

        public int a() {
            return this.a;
        }

        b(int i8) {
            this.a = i8;
        }
    }

    public static a c() {
        return new a();
    }

    @t5.d(tag = 1)
    public long a() {
        return this.a;
    }

    @t5.d(tag = 3)
    public b b() {
        return this.b;
    }

    c(long j2, b bVar) {
        this.a = j2;
        this.b = bVar;
    }
}
