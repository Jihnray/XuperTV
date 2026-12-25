package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h extends a0.e.a {
    private final String a;
    private final String b;
    private final String c;
    private final a0.e.a.b d;
    private final String e;
    private final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f114g;

    static final class b extends a0.e.a.AbstractC0009a {
        private String a;
        private String b;
        private String c;
        private a0.e.a.b d;
        private String e;
        private String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f115g;

        @Override // g5.a0.e.a.AbstractC0009a
        public a0.e.a a() {
            String str = "";
            if (this.a == null) {
                str = " identifier";
            }
            if (this.b == null) {
                str = str + " version";
            }
            if (str.isEmpty()) {
                return new h(this.a, this.b, this.c, this.d, this.e, this.f, this.f115g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.a.AbstractC0009a
        public a0.e.a.AbstractC0009a b(String str) {
            this.f = str;
            return this;
        }

        @Override // g5.a0.e.a.AbstractC0009a
        public a0.e.a.AbstractC0009a c(String str) {
            this.f115g = str;
            return this;
        }

        @Override // g5.a0.e.a.AbstractC0009a
        public a0.e.a.AbstractC0009a d(String str) {
            this.c = str;
            return this;
        }

        @Override // g5.a0.e.a.AbstractC0009a
        public a0.e.a.AbstractC0009a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.a = str;
            return this;
        }

        @Override // g5.a0.e.a.AbstractC0009a
        public a0.e.a.AbstractC0009a f(String str) {
            this.e = str;
            return this;
        }

        @Override // g5.a0.e.a.AbstractC0009a
        public a0.e.a.AbstractC0009a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.b = str;
            return this;
        }

        b() {
        }
    }

    public boolean equals(Object obj) {
        String str;
        a0.e.a.b bVar;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.a)) {
            return false;
        }
        a0.e.a aVar = (a0.e.a) obj;
        if (this.a.equals(aVar.e()) && this.b.equals(aVar.h()) && ((str = this.c) != null ? str.equals(aVar.d()) : aVar.d() == null) && ((bVar = this.d) != null ? bVar.equals(aVar.g()) : aVar.g() == null) && ((str2 = this.e) != null ? str2.equals(aVar.f()) : aVar.f() == null) && ((str3 = this.f) != null ? str3.equals(aVar.b()) : aVar.b() == null)) {
            String str4 = this.f114g;
            if (str4 == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (str4.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    private h(String str, String str2, String str3, a0.e.a.b bVar, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bVar;
        this.e = str4;
        this.f = str5;
        this.f114g = str6;
    }

    @Override // g5.a0.e.a
    public String b() {
        return this.f;
    }

    @Override // g5.a0.e.a
    public String c() {
        return this.f114g;
    }

    @Override // g5.a0.e.a
    public String d() {
        return this.c;
    }

    @Override // g5.a0.e.a
    public String e() {
        return this.a;
    }

    @Override // g5.a0.e.a
    public String f() {
        return this.e;
    }

    @Override // g5.a0.e.a
    public a0.e.a.b g() {
        return this.d;
    }

    @Override // g5.a0.e.a
    public String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        a0.e.a.b bVar = this.d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f114g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.a + ", version=" + this.b + ", displayVersion=" + this.c + ", organization=" + this.d + ", installationUuid=" + this.e + ", developmentPlatform=" + this.f + ", developmentPlatformVersion=" + this.f114g + "}";
    }
}
