package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r extends a0.e.d.a.b.AbstractC0017e.AbstractC0019b {
    private final long a;
    private final String b;
    private final String c;
    private final long d;
    private final int e;

    static final class b extends a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a {
        private Long a;
        private String b;
        private String c;
        private Long d;
        private Integer e;

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0019b a() {
            String str = "";
            if (this.a == null) {
                str = " pc";
            }
            if (this.b == null) {
                str = str + " symbol";
            }
            if (this.d == null) {
                str = str + " offset";
            }
            if (this.e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new r(this.a.longValue(), this.b, this.c, this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a b(String str) {
            this.c = str;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.b = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a c(int i8) {
            this.e = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a d(long j2) {
            this.d = Long.valueOf(j2);
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a e(long j2) {
            this.a = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.a.b.AbstractC0017e.AbstractC0019b)) {
            return false;
        }
        a0.e.d.a.b.AbstractC0017e.AbstractC0019b abstractC0019b = (a0.e.d.a.b.AbstractC0017e.AbstractC0019b) obj;
        return this.a == abstractC0019b.e() && this.b.equals(abstractC0019b.f()) && ((str = this.c) != null ? str.equals(abstractC0019b.b()) : abstractC0019b.b() == null) && this.d == abstractC0019b.d() && this.e == abstractC0019b.c();
    }

    private r(long j2, String str, String str2, long j8, int i8) {
        this.a = j2;
        this.b = str;
        this.c = str2;
        this.d = j8;
        this.e = i8;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b
    public String b() {
        return this.c;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b
    public int c() {
        return this.e;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b
    public long d() {
        return this.d;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b
    public long e() {
        return this.a;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0019b
    public String f() {
        return this.b;
    }

    public int hashCode() {
        long j2 = this.a;
        int iHashCode = (((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j8 = this.d;
        return this.e ^ ((iHashCode2 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.a + ", symbol=" + this.b + ", file=" + this.c + ", offset=" + this.d + ", importance=" + this.e + "}";
    }
}
