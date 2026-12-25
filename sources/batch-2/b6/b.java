package b6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends f {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f330c;

    /* JADX INFO: renamed from: b6.b$b, reason: collision with other inner class name */
    static final class C0016b extends f.a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f332c;

        @Override // b6.f.a
        public f a() {
            String str = "";
            if (this.f331b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.a, this.f331b.longValue(), this.f332c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b6.f.a
        public f.a b(f.b bVar) {
            this.f332c = bVar;
            return this;
        }

        @Override // b6.f.a
        public f.a c(String str) {
            this.a = str;
            return this;
        }

        C0016b() {
        }

        @Override // b6.f.a
        public f.a d(long j) {
            this.f331b = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.a;
        if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
            if (this.f329b == fVar.d()) {
                f.b bVar = this.f330c;
                if (bVar == null) {
                    if (fVar.b() == null) {
                        return true;
                    }
                } else if (bVar.equals(fVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    private b(String str, long j, f.b bVar) {
        this.a = str;
        this.f329b = j;
        this.f330c = bVar;
    }

    @Override // b6.f
    public f.b b() {
        return this.f330c;
    }

    @Override // b6.f
    public String c() {
        return this.a;
    }

    @Override // b6.f
    public long d() {
        return this.f329b;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f329b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        f.b bVar = this.f330c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.f329b + ", responseCode=" + this.f330c + "}";
    }
}
