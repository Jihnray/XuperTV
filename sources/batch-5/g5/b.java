package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends a0 {
    private final String b;
    private final String c;
    private final int d;
    private final String e;
    private final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f97g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a0.e f98h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a0.d f99i;

    /* JADX INFO: renamed from: g5.b$b, reason: collision with other inner class name */
    static final class C0023b extends a0.b {
        private String a;
        private String b;
        private Integer c;
        private String d;
        private String e;
        private String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private a0.e f100g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private a0.d f101h;

        C0023b() {
        }

        @Override // g5.a0.b
        public a0 a() {
            String str = "";
            if (this.a == null) {
                str = " sdkVersion";
            }
            if (this.b == null) {
                str = str + " gmpAppId";
            }
            if (this.c == null) {
                str = str + " platform";
            }
            if (this.d == null) {
                str = str + " installationUuid";
            }
            if (this.e == null) {
                str = str + " buildVersion";
            }
            if (this.f == null) {
                str = str + " displayVersion";
            }
            if (str.isEmpty()) {
                return new b(this.a, this.b, this.c.intValue(), this.d, this.e, this.f, this.f100g, this.f101h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.b
        public a0.b b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.e = str;
            return this;
        }

        @Override // g5.a0.b
        public a0.b c(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f = str;
            return this;
        }

        @Override // g5.a0.b
        public a0.b d(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.b = str;
            return this;
        }

        @Override // g5.a0.b
        public a0.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.d = str;
            return this;
        }

        @Override // g5.a0.b
        public a0.b f(a0.d dVar) {
            this.f101h = dVar;
            return this;
        }

        @Override // g5.a0.b
        public a0.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.a = str;
            return this;
        }

        @Override // g5.a0.b
        public a0.b i(a0.e eVar) {
            this.f100g = eVar;
            return this;
        }

        private C0023b(a0 a0Var) {
            this.a = a0Var.i();
            this.b = a0Var.e();
            this.c = Integer.valueOf(a0Var.h());
            this.d = a0Var.f();
            this.e = a0Var.c();
            this.f = a0Var.d();
            this.f100g = a0Var.j();
            this.f101h = a0Var.g();
        }

        @Override // g5.a0.b
        public a0.b g(int i8) {
            this.c = Integer.valueOf(i8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        a0.e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (this.b.equals(a0Var.i()) && this.c.equals(a0Var.e()) && this.d == a0Var.h() && this.e.equals(a0Var.f()) && this.f.equals(a0Var.c()) && this.f97g.equals(a0Var.d()) && ((eVar = this.f98h) != null ? eVar.equals(a0Var.j()) : a0Var.j() == null)) {
            a0.d dVar = this.f99i;
            if (dVar == null) {
                if (a0Var.g() == null) {
                    return true;
                }
            } else if (dVar.equals(a0Var.g())) {
                return true;
            }
        }
        return false;
    }

    private b(String str, String str2, int i8, String str3, String str4, String str5, a0.e eVar, a0.d dVar) {
        this.b = str;
        this.c = str2;
        this.d = i8;
        this.e = str3;
        this.f = str4;
        this.f97g = str5;
        this.f98h = eVar;
        this.f99i = dVar;
    }

    @Override // g5.a0
    public String c() {
        return this.f;
    }

    @Override // g5.a0
    public String d() {
        return this.f97g;
    }

    @Override // g5.a0
    public String e() {
        return this.c;
    }

    @Override // g5.a0
    public String f() {
        return this.e;
    }

    @Override // g5.a0
    public a0.d g() {
        return this.f99i;
    }

    @Override // g5.a0
    public int h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.f97g.hashCode()) * 1000003;
        a0.e eVar = this.f98h;
        int iHashCode2 = (iHashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        a0.d dVar = this.f99i;
        return iHashCode2 ^ (dVar != null ? dVar.hashCode() : 0);
    }

    @Override // g5.a0
    public String i() {
        return this.b;
    }

    @Override // g5.a0
    public a0.e j() {
        return this.f98h;
    }

    @Override // g5.a0
    protected a0.b k() {
        return new C0023b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", buildVersion=" + this.f + ", displayVersion=" + this.f97g + ", session=" + this.f98h + ", ndkPayload=" + this.f99i + "}";
    }
}
