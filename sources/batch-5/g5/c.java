package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c extends a0.a {
    private final int a;
    private final String b;
    private final int c;
    private final int d;
    private final long e;
    private final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f103h;

    static final class b extends a0.a.AbstractC0008a {
        private Integer a;
        private String b;
        private Integer c;
        private Integer d;
        private Long e;
        private Long f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f104g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f105h;

        @Override // g5.a0.a.AbstractC0008a
        public a0.a a() {
            String str = "";
            if (this.a == null) {
                str = " pid";
            }
            if (this.b == null) {
                str = str + " processName";
            }
            if (this.c == null) {
                str = str + " reasonCode";
            }
            if (this.d == null) {
                str = str + " importance";
            }
            if (this.e == null) {
                str = str + " pss";
            }
            if (this.f == null) {
                str = str + " rss";
            }
            if (this.f104g == null) {
                str = str + " timestamp";
            }
            if (str.isEmpty()) {
                return new c(this.a.intValue(), this.b, this.c.intValue(), this.d.intValue(), this.e.longValue(), this.f.longValue(), this.f104g.longValue(), this.f105h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.b = str;
            return this;
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a i(String str) {
            this.f105h = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a b(int i8) {
            this.d = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a c(int i8) {
            this.a = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a e(long j2) {
            this.e = Long.valueOf(j2);
            return this;
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a f(int i8) {
            this.c = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a g(long j2) {
            this.f = Long.valueOf(j2);
            return this;
        }

        @Override // g5.a0.a.AbstractC0008a
        public a0.a.AbstractC0008a h(long j2) {
            this.f104g = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.a)) {
            return false;
        }
        a0.a aVar = (a0.a) obj;
        if (this.a == aVar.c() && this.b.equals(aVar.d()) && this.c == aVar.f() && this.d == aVar.b() && this.e == aVar.e() && this.f == aVar.g() && this.f102g == aVar.h()) {
            String str = this.f103h;
            if (str == null) {
                if (aVar.i() == null) {
                    return true;
                }
            } else if (str.equals(aVar.i())) {
                return true;
            }
        }
        return false;
    }

    private c(int i8, String str, int i9, int i10, long j2, long j8, long j9, String str2) {
        this.a = i8;
        this.b = str;
        this.c = i9;
        this.d = i10;
        this.e = j2;
        this.f = j8;
        this.f102g = j9;
        this.f103h = str2;
    }

    @Override // g5.a0.a
    public int b() {
        return this.d;
    }

    @Override // g5.a0.a
    public int c() {
        return this.a;
    }

    @Override // g5.a0.a
    public String d() {
        return this.b;
    }

    @Override // g5.a0.a
    public long e() {
        return this.e;
    }

    @Override // g5.a0.a
    public int f() {
        return this.c;
    }

    @Override // g5.a0.a
    public long g() {
        return this.f;
    }

    @Override // g5.a0.a
    public long h() {
        return this.f102g;
    }

    public int hashCode() {
        int iHashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        int i8 = (iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j8 = this.f;
        int i9 = (i8 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        long j9 = this.f102g;
        int i10 = (i9 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        String str = this.f103h;
        return i10 ^ (str == null ? 0 : str.hashCode());
    }

    @Override // g5.a0.a
    public String i() {
        return this.f103h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.a + ", processName=" + this.b + ", reasonCode=" + this.c + ", importance=" + this.d + ", pss=" + this.e + ", rss=" + this.f + ", timestamp=" + this.f102g + ", traceFile=" + this.f103h + "}";
    }
}
