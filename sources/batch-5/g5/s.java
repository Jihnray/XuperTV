package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s extends a0.e.d.c {
    private final Double a;
    private final int b;
    private final boolean c;
    private final int d;
    private final long e;
    private final long f;

    static final class b extends a0.e.d.c.a {
        private Double a;
        private Integer b;
        private Boolean c;
        private Integer d;
        private Long e;
        private Long f;

        @Override // g5.a0.e.d.c.a
        public a0.e.d.c a() {
            String str = "";
            if (this.b == null) {
                str = " batteryVelocity";
            }
            if (this.c == null) {
                str = str + " proximityOn";
            }
            if (this.d == null) {
                str = str + " orientation";
            }
            if (this.e == null) {
                str = str + " ramUsed";
            }
            if (this.f == null) {
                str = str + " diskUsed";
            }
            if (str.isEmpty()) {
                return new s(this.a, this.b.intValue(), this.c.booleanValue(), this.d.intValue(), this.e.longValue(), this.f.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.c.a
        public a0.e.d.c.a b(Double d) {
            this.a = d;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.d.c.a
        public a0.e.d.c.a c(int i8) {
            this.b = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.e.d.c.a
        public a0.e.d.c.a d(long j2) {
            this.f = Long.valueOf(j2);
            return this;
        }

        @Override // g5.a0.e.d.c.a
        public a0.e.d.c.a e(int i8) {
            this.d = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.e.d.c.a
        public a0.e.d.c.a f(boolean z) {
            this.c = Boolean.valueOf(z);
            return this;
        }

        @Override // g5.a0.e.d.c.a
        public a0.e.d.c.a g(long j2) {
            this.e = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.c)) {
            return false;
        }
        a0.e.d.c cVar = (a0.e.d.c) obj;
        Double d = this.a;
        if (d != null ? d.equals(cVar.b()) : cVar.b() == null) {
            if (this.b == cVar.c() && this.c == cVar.g() && this.d == cVar.e() && this.e == cVar.f() && this.f == cVar.d()) {
                return true;
            }
        }
        return false;
    }

    private s(Double d, int i8, boolean z, int i9, long j2, long j8) {
        this.a = d;
        this.b = i8;
        this.c = z;
        this.d = i9;
        this.e = j2;
        this.f = j8;
    }

    @Override // g5.a0.e.d.c
    public Double b() {
        return this.a;
    }

    @Override // g5.a0.e.d.c
    public int c() {
        return this.b;
    }

    @Override // g5.a0.e.d.c
    public long d() {
        return this.f;
    }

    @Override // g5.a0.e.d.c
    public int e() {
        return this.d;
    }

    @Override // g5.a0.e.d.c
    public long f() {
        return this.e;
    }

    @Override // g5.a0.e.d.c
    public boolean g() {
        return this.c;
    }

    public int hashCode() {
        Double d = this.a;
        int iHashCode = ((((((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ (this.c ? 1231 : 1237)) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        long j8 = this.f;
        return ((iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.a + ", batteryVelocity=" + this.b + ", proximityOn=" + this.c + ", orientation=" + this.d + ", ramUsed=" + this.e + ", diskUsed=" + this.f + "}";
    }
}
