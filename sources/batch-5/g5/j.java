package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j extends a0.e.c {
    private final int a;
    private final String b;
    private final int c;
    private final long d;
    private final long e;
    private final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f118i;

    static final class b extends a0.e.c.a {
        private Integer a;
        private String b;
        private Integer c;
        private Long d;
        private Long e;
        private Boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f119g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f120h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f121i;

        @Override // g5.a0.e.c.a
        public a0.e.c a() {
            String str = "";
            if (this.a == null) {
                str = " arch";
            }
            if (this.b == null) {
                str = str + " model";
            }
            if (this.c == null) {
                str = str + " cores";
            }
            if (this.d == null) {
                str = str + " ram";
            }
            if (this.e == null) {
                str = str + " diskSpace";
            }
            if (this.f == null) {
                str = str + " simulator";
            }
            if (this.f119g == null) {
                str = str + " state";
            }
            if (this.f120h == null) {
                str = str + " manufacturer";
            }
            if (this.f121i == null) {
                str = str + " modelClass";
            }
            if (str.isEmpty()) {
                return new j(this.a.intValue(), this.b, this.c.intValue(), this.d.longValue(), this.e.longValue(), this.f.booleanValue(), this.f119g.intValue(), this.f120h, this.f121i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f120h = str;
            return this;
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.b = str;
            return this;
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f121i = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a b(int i8) {
            this.a = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a c(int i8) {
            this.c = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a d(long j2) {
            this.e = Long.valueOf(j2);
            return this;
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a h(long j2) {
            this.d = Long.valueOf(j2);
            return this;
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a i(boolean z) {
            this.f = Boolean.valueOf(z);
            return this;
        }

        @Override // g5.a0.e.c.a
        public a0.e.c.a j(int i8) {
            this.f119g = Integer.valueOf(i8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.c)) {
            return false;
        }
        a0.e.c cVar = (a0.e.c) obj;
        return this.a == cVar.b() && this.b.equals(cVar.f()) && this.c == cVar.c() && this.d == cVar.h() && this.e == cVar.d() && this.f == cVar.j() && this.f116g == cVar.i() && this.f117h.equals(cVar.e()) && this.f118i.equals(cVar.g());
    }

    private j(int i8, String str, int i9, long j2, long j8, boolean z, int i10, String str2, String str3) {
        this.a = i8;
        this.b = str;
        this.c = i9;
        this.d = j2;
        this.e = j8;
        this.f = z;
        this.f116g = i10;
        this.f117h = str2;
        this.f118i = str3;
    }

    @Override // g5.a0.e.c
    public int b() {
        return this.a;
    }

    @Override // g5.a0.e.c
    public int c() {
        return this.c;
    }

    @Override // g5.a0.e.c
    public long d() {
        return this.e;
    }

    @Override // g5.a0.e.c
    public String e() {
        return this.f117h;
    }

    @Override // g5.a0.e.c
    public String f() {
        return this.b;
    }

    @Override // g5.a0.e.c
    public String g() {
        return this.f118i;
    }

    @Override // g5.a0.e.c
    public long h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003;
        long j2 = this.d;
        int i8 = (iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j8 = this.e;
        return ((((((((i8 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.f116g) * 1000003) ^ this.f117h.hashCode()) * 1000003) ^ this.f118i.hashCode();
    }

    @Override // g5.a0.e.c
    public int i() {
        return this.f116g;
    }

    @Override // g5.a0.e.c
    public boolean j() {
        return this.f;
    }

    public String toString() {
        return "Device{arch=" + this.a + ", model=" + this.b + ", cores=" + this.c + ", ram=" + this.d + ", diskSpace=" + this.e + ", simulator=" + this.f + ", state=" + this.f116g + ", manufacturer=" + this.f117h + ", modelClass=" + this.f118i + "}";
    }
}
