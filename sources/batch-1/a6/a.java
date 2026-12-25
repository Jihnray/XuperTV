package a6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f216d;
    private final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f219h;

    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f223d;
        private Long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f224f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f225g;

        b() {
        }

        @Override // a6.d.a
        public d a() {
            String str = "";
            if (this.f221b == null) {
                str = " registrationStatus";
            }
            if (this.e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f224f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f220a, this.f221b, this.f222c, this.f223d, this.e.longValue(), this.f224f.longValue(), this.f225g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // a6.d.a
        public d.a b(String str) {
            this.f222c = str;
            return this;
        }

        @Override // a6.d.a
        public d.a d(String str) {
            this.f220a = str;
            return this;
        }

        @Override // a6.d.a
        public d.a e(String str) {
            this.f225g = str;
            return this;
        }

        @Override // a6.d.a
        public d.a f(String str) {
            this.f223d = str;
            return this;
        }

        @Override // a6.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f221b = aVar;
            return this;
        }

        private b(d dVar) {
            this.f220a = dVar.d();
            this.f221b = dVar.g();
            this.f222c = dVar.b();
            this.f223d = dVar.f();
            this.e = Long.valueOf(dVar.c());
            this.f224f = Long.valueOf(dVar.h());
            this.f225g = dVar.e();
        }

        @Override // a6.d.a
        public d.a c(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // a6.d.a
        public d.a h(long j) {
            this.f224f = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f214b;
        if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
            if (this.f215c.equals(dVar.g()) && ((str = this.f216d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f217f == dVar.c() && this.f218g == dVar.h()) {
                String str4 = this.f219h;
                if (str4 == null) {
                    if (dVar.e() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    private a(String str, c.a aVar, String str2, String str3, long j, long j2, String str4) {
        this.f214b = str;
        this.f215c = aVar;
        this.f216d = str2;
        this.e = str3;
        this.f217f = j;
        this.f218g = j2;
        this.f219h = str4;
    }

    @Override // a6.d
    public String b() {
        return this.f216d;
    }

    @Override // a6.d
    public long c() {
        return this.f217f;
    }

    @Override // a6.d
    public String d() {
        return this.f214b;
    }

    @Override // a6.d
    public String e() {
        return this.f219h;
    }

    @Override // a6.d
    public String f() {
        return this.e;
    }

    @Override // a6.d
    public c.a g() {
        return this.f215c;
    }

    @Override // a6.d
    public long h() {
        return this.f218g;
    }

    public int hashCode() {
        String str = this.f214b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f215c.hashCode()) * 1000003;
        String str2 = this.f216d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f217f;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f218g;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.f219h;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // a6.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f214b + ", registrationStatus=" + this.f215c + ", authToken=" + this.f216d + ", refreshToken=" + this.e + ", expiresInSecs=" + this.f217f + ", tokenCreationEpochInSecs=" + this.f218g + ", fisError=" + this.f219h + "}";
    }
}
