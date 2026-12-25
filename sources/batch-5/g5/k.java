package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k extends a0.e.d {
    private final long a;
    private final String b;
    private final a0.e.d.a c;
    private final a0.e.d.c d;
    private final a0.e.d.AbstractC0021d e;

    static final class b extends a0.e.d.b {
        private Long a;
        private String b;
        private a0.e.d.a c;
        private a0.e.d.c d;
        private a0.e.d.AbstractC0021d e;

        b() {
        }

        @Override // g5.a0.e.d.b
        public a0.e.d a() {
            String str = "";
            if (this.a == null) {
                str = " timestamp";
            }
            if (this.b == null) {
                str = str + " type";
            }
            if (this.c == null) {
                str = str + " app";
            }
            if (this.d == null) {
                str = str + " device";
            }
            if (str.isEmpty()) {
                return new k(this.a.longValue(), this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.b
        public a0.e.d.b b(a0.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.c = aVar;
            return this;
        }

        @Override // g5.a0.e.d.b
        public a0.e.d.b c(a0.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.d = cVar;
            return this;
        }

        @Override // g5.a0.e.d.b
        public a0.e.d.b d(a0.e.d.AbstractC0021d abstractC0021d) {
            this.e = abstractC0021d;
            return this;
        }

        @Override // g5.a0.e.d.b
        public a0.e.d.b f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.b = str;
            return this;
        }

        private b(a0.e.d dVar) {
            this.a = Long.valueOf(dVar.e());
            this.b = dVar.f();
            this.c = dVar.b();
            this.d = dVar.c();
            this.e = dVar.d();
        }

        @Override // g5.a0.e.d.b
        public a0.e.d.b e(long j2) {
            this.a = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d)) {
            return false;
        }
        a0.e.d dVar = (a0.e.d) obj;
        if (this.a == dVar.e() && this.b.equals(dVar.f()) && this.c.equals(dVar.b()) && this.d.equals(dVar.c())) {
            a0.e.d.AbstractC0021d abstractC0021d = this.e;
            if (abstractC0021d == null) {
                if (dVar.d() == null) {
                    return true;
                }
            } else if (abstractC0021d.equals(dVar.d())) {
                return true;
            }
        }
        return false;
    }

    private k(long j2, String str, a0.e.d.a aVar, a0.e.d.c cVar, a0.e.d.AbstractC0021d abstractC0021d) {
        this.a = j2;
        this.b = str;
        this.c = aVar;
        this.d = cVar;
        this.e = abstractC0021d;
    }

    @Override // g5.a0.e.d
    public a0.e.d.a b() {
        return this.c;
    }

    @Override // g5.a0.e.d
    public a0.e.d.c c() {
        return this.d;
    }

    @Override // g5.a0.e.d
    public a0.e.d.AbstractC0021d d() {
        return this.e;
    }

    @Override // g5.a0.e.d
    public long e() {
        return this.a;
    }

    @Override // g5.a0.e.d
    public String f() {
        return this.b;
    }

    @Override // g5.a0.e.d
    public a0.e.d.b g() {
        return new b(this);
    }

    public int hashCode() {
        long j2 = this.a;
        int iHashCode = (((((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        a0.e.d.AbstractC0021d abstractC0021d = this.e;
        return (abstractC0021d == null ? 0 : abstractC0021d.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + "}";
    }
}
