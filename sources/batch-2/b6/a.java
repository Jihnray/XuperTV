package b6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a extends d {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f326c;
    private final f d;
    private final d.b e;

    static final class b extends d.a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f328c;
        private f d;
        private d.b e;

        @Override // b6.d.a
        public d a() {
            return new a(this.a, this.f327b, this.f328c, this.d, this.e);
        }

        @Override // b6.d.a
        public d.a b(f fVar) {
            this.d = fVar;
            return this;
        }

        @Override // b6.d.a
        public d.a c(String str) {
            this.f327b = str;
            return this;
        }

        @Override // b6.d.a
        public d.a d(String str) {
            this.f328c = str;
            return this;
        }

        @Override // b6.d.a
        public d.a e(d.b bVar) {
            this.e = bVar;
            return this;
        }

        @Override // b6.d.a
        public d.a f(String str) {
            this.a = str;
            return this;
        }

        b() {
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.a;
        if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
            String str2 = this.f325b;
            if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                String str3 = this.f326c;
                if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                    f fVar = this.d;
                    if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                        d.b bVar = this.e;
                        if (bVar == null) {
                            if (dVar.e() == null) {
                                return true;
                            }
                        } else if (bVar.equals(dVar.e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.a = str;
        this.f325b = str2;
        this.f326c = str3;
        this.d = fVar;
        this.e = bVar;
    }

    @Override // b6.d
    public f b() {
        return this.d;
    }

    @Override // b6.d
    public String c() {
        return this.f325b;
    }

    @Override // b6.d
    public String d() {
        return this.f326c;
    }

    @Override // b6.d
    public d.b e() {
        return this.e;
    }

    @Override // b6.d
    public String f() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f325b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f326c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.a + ", fid=" + this.f325b + ", refreshToken=" + this.f326c + ", authToken=" + this.d + ", responseCode=" + this.e + "}";
    }
}
