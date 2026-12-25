package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p extends a0.e.d.a.b.AbstractC0015d {
    private final String a;
    private final String b;
    private final long c;

    static final class b extends a0.e.d.a.b.AbstractC0015d.AbstractC0016a {
        private String a;
        private String b;
        private Long c;

        @Override // g5.a0.e.d.a.b.AbstractC0015d.AbstractC0016a
        public a0.e.d.a.b.AbstractC0015d a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.b == null) {
                str = str + " code";
            }
            if (this.c == null) {
                str = str + " address";
            }
            if (str.isEmpty()) {
                return new p(this.a, this.b, this.c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.a.b.AbstractC0015d.AbstractC0016a
        public a0.e.d.a.b.AbstractC0015d.AbstractC0016a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.b = str;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0015d.AbstractC0016a
        public a0.e.d.a.b.AbstractC0015d.AbstractC0016a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.d.a.b.AbstractC0015d.AbstractC0016a
        public a0.e.d.a.b.AbstractC0015d.AbstractC0016a b(long j2) {
            this.c = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.a.b.AbstractC0015d)) {
            return false;
        }
        a0.e.d.a.b.AbstractC0015d abstractC0015d = (a0.e.d.a.b.AbstractC0015d) obj;
        return this.a.equals(abstractC0015d.d()) && this.b.equals(abstractC0015d.c()) && this.c == abstractC0015d.b();
    }

    private p(String str, String str2, long j2) {
        this.a = str;
        this.b = str2;
        this.c = j2;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0015d
    public long b() {
        return this.c;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0015d
    public String c() {
        return this.b;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0015d
    public String d() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j2 = this.c;
        return iHashCode ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.a + ", code=" + this.b + ", address=" + this.c + "}";
    }
}
