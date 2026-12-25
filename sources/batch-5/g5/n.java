package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n extends a0.e.d.a.b.AbstractC0011a {
    private final long a;
    private final long b;
    private final String c;
    private final String d;

    static final class b extends a0.e.d.a.b.AbstractC0011a.AbstractC0012a {
        private Long a;
        private Long b;
        private String c;
        private String d;

        @Override // g5.a0.e.d.a.b.AbstractC0011a.AbstractC0012a
        public a0.e.d.a.b.AbstractC0011a a() {
            String str = "";
            if (this.a == null) {
                str = " baseAddress";
            }
            if (this.b == null) {
                str = str + " size";
            }
            if (this.c == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new n(this.a.longValue(), this.b.longValue(), this.c, this.d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.a.b.AbstractC0011a.AbstractC0012a
        public a0.e.d.a.b.AbstractC0011a.AbstractC0012a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.c = str;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0011a.AbstractC0012a
        public a0.e.d.a.b.AbstractC0011a.AbstractC0012a e(String str) {
            this.d = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.d.a.b.AbstractC0011a.AbstractC0012a
        public a0.e.d.a.b.AbstractC0011a.AbstractC0012a b(long j2) {
            this.a = Long.valueOf(j2);
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0011a.AbstractC0012a
        public a0.e.d.a.b.AbstractC0011a.AbstractC0012a d(long j2) {
            this.b = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.a.b.AbstractC0011a)) {
            return false;
        }
        a0.e.d.a.b.AbstractC0011a abstractC0011a = (a0.e.d.a.b.AbstractC0011a) obj;
        if (this.a == abstractC0011a.b() && this.b == abstractC0011a.d() && this.c.equals(abstractC0011a.c())) {
            String str = this.d;
            if (str == null) {
                if (abstractC0011a.e() == null) {
                    return true;
                }
            } else if (str.equals(abstractC0011a.e())) {
                return true;
            }
        }
        return false;
    }

    private n(long j2, long j8, String str, String str2) {
        this.a = j2;
        this.b = j8;
        this.c = str;
        this.d = str2;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0011a
    public long b() {
        return this.a;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0011a
    public String c() {
        return this.c;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0011a
    public long d() {
        return this.b;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0011a
    public String e() {
        return this.d;
    }

    public int hashCode() {
        long j2 = this.a;
        long j8 = this.b;
        int iHashCode = (((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ this.c.hashCode()) * 1000003;
        String str = this.d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.a + ", size=" + this.b + ", name=" + this.c + ", uuid=" + this.d + "}";
    }
}
