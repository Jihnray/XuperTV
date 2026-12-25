package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g extends a0.e {
    private final String a;
    private final String b;
    private final long c;
    private final Long d;
    private final boolean e;
    private final a0.e.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a0.e.f f106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a0.e.AbstractC0022e f107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a0.e.c f108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b0<a0.e.d> f109j;
    private final int k;

    static final class b extends a0.e.b {
        private String a;
        private String b;
        private Long c;
        private Long d;
        private Boolean e;
        private a0.e.a f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private a0.e.f f110g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private a0.e.AbstractC0022e f111h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private a0.e.c f112i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private b0<a0.e.d> f113j;
        private Integer k;

        b() {
        }

        @Override // g5.a0.e.b
        public a0.e a() {
            String str = "";
            if (this.a == null) {
                str = " generator";
            }
            if (this.b == null) {
                str = str + " identifier";
            }
            if (this.c == null) {
                str = str + " startedAt";
            }
            if (this.e == null) {
                str = str + " crashed";
            }
            if (this.f == null) {
                str = str + " app";
            }
            if (this.k == null) {
                str = str + " generatorType";
            }
            if (str.isEmpty()) {
                return new g(this.a, this.b, this.c.longValue(), this.d, this.e.booleanValue(), this.f, this.f110g, this.f111h, this.f112i, this.f113j, this.k.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.b
        public a0.e.b b(a0.e.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f = aVar;
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b d(a0.e.c cVar) {
            this.f112i = cVar;
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b e(Long l8) {
            this.d = l8;
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b f(b0<a0.e.d> b0Var) {
            this.f113j = b0Var;
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b g(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.a = str;
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b i(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.b = str;
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b k(a0.e.AbstractC0022e abstractC0022e) {
            this.f111h = abstractC0022e;
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b m(a0.e.f fVar) {
            this.f110g = fVar;
            return this;
        }

        private b(a0.e eVar) {
            this.a = eVar.f();
            this.b = eVar.h();
            this.c = Long.valueOf(eVar.k());
            this.d = eVar.d();
            this.e = Boolean.valueOf(eVar.m());
            this.f = eVar.b();
            this.f110g = eVar.l();
            this.f111h = eVar.j();
            this.f112i = eVar.c();
            this.f113j = eVar.e();
            this.k = Integer.valueOf(eVar.g());
        }

        @Override // g5.a0.e.b
        public a0.e.b c(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b h(int i8) {
            this.k = Integer.valueOf(i8);
            return this;
        }

        @Override // g5.a0.e.b
        public a0.e.b l(long j2) {
            this.c = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        Long l8;
        a0.e.f fVar;
        a0.e.AbstractC0022e abstractC0022e;
        a0.e.c cVar;
        b0<a0.e.d> b0Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e)) {
            return false;
        }
        a0.e eVar = (a0.e) obj;
        return this.a.equals(eVar.f()) && this.b.equals(eVar.h()) && this.c == eVar.k() && ((l8 = this.d) != null ? l8.equals(eVar.d()) : eVar.d() == null) && this.e == eVar.m() && this.f.equals(eVar.b()) && ((fVar = this.f106g) != null ? fVar.equals(eVar.l()) : eVar.l() == null) && ((abstractC0022e = this.f107h) != null ? abstractC0022e.equals(eVar.j()) : eVar.j() == null) && ((cVar = this.f108i) != null ? cVar.equals(eVar.c()) : eVar.c() == null) && ((b0Var = this.f109j) != null ? b0Var.equals(eVar.e()) : eVar.e() == null) && this.k == eVar.g();
    }

    private g(String str, String str2, long j2, Long l8, boolean z, a0.e.a aVar, a0.e.f fVar, a0.e.AbstractC0022e abstractC0022e, a0.e.c cVar, b0<a0.e.d> b0Var, int i8) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = l8;
        this.e = z;
        this.f = aVar;
        this.f106g = fVar;
        this.f107h = abstractC0022e;
        this.f108i = cVar;
        this.f109j = b0Var;
        this.k = i8;
    }

    @Override // g5.a0.e
    public a0.e.a b() {
        return this.f;
    }

    @Override // g5.a0.e
    public a0.e.c c() {
        return this.f108i;
    }

    @Override // g5.a0.e
    public Long d() {
        return this.d;
    }

    @Override // g5.a0.e
    public b0<a0.e.d> e() {
        return this.f109j;
    }

    @Override // g5.a0.e
    public String f() {
        return this.a;
    }

    @Override // g5.a0.e
    public int g() {
        return this.k;
    }

    @Override // g5.a0.e
    public String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j2 = this.c;
        int i8 = (iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        Long l8 = this.d;
        int iHashCode2 = (((((i8 ^ (l8 == null ? 0 : l8.hashCode())) * 1000003) ^ (this.e ? 1231 : 1237)) * 1000003) ^ this.f.hashCode()) * 1000003;
        a0.e.f fVar = this.f106g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        a0.e.AbstractC0022e abstractC0022e = this.f107h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0022e == null ? 0 : abstractC0022e.hashCode())) * 1000003;
        a0.e.c cVar = this.f108i;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        b0<a0.e.d> b0Var = this.f109j;
        return ((iHashCode5 ^ (b0Var != null ? b0Var.hashCode() : 0)) * 1000003) ^ this.k;
    }

    @Override // g5.a0.e
    public a0.e.AbstractC0022e j() {
        return this.f107h;
    }

    @Override // g5.a0.e
    public long k() {
        return this.c;
    }

    @Override // g5.a0.e
    public a0.e.f l() {
        return this.f106g;
    }

    @Override // g5.a0.e
    public boolean m() {
        return this.e;
    }

    @Override // g5.a0.e
    public a0.e.b n() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.a + ", identifier=" + this.b + ", startedAt=" + this.c + ", endedAt=" + this.d + ", crashed=" + this.e + ", app=" + this.f + ", user=" + this.f106g + ", os=" + this.f107h + ", device=" + this.f108i + ", events=" + this.f109j + ", generatorType=" + this.k + "}";
    }
}
