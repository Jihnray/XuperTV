package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e extends a0.d {
    private final b0<a0.d.b> a;
    private final String b;

    static final class b extends a0.d.a {
        private b0<a0.d.b> a;
        private String b;

        @Override // g5.a0.d.a
        public a0.d a() {
            String str = "";
            if (this.a == null) {
                str = " files";
            }
            if (str.isEmpty()) {
                return new e(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.d.a
        public a0.d.a b(b0<a0.d.b> b0Var) {
            if (b0Var == null) {
                throw new NullPointerException("Null files");
            }
            this.a = b0Var;
            return this;
        }

        @Override // g5.a0.d.a
        public a0.d.a c(String str) {
            this.b = str;
            return this;
        }

        b() {
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.d)) {
            return false;
        }
        a0.d dVar = (a0.d) obj;
        if (this.a.equals(dVar.b())) {
            String str = this.b;
            if (str == null) {
                if (dVar.c() == null) {
                    return true;
                }
            } else if (str.equals(dVar.c())) {
                return true;
            }
        }
        return false;
    }

    private e(b0<a0.d.b> b0Var, String str) {
        this.a = b0Var;
        this.b = str;
    }

    @Override // g5.a0.d
    public b0<a0.d.b> b() {
        return this.a;
    }

    @Override // g5.a0.d
    public String c() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.a + ", orgId=" + this.b + "}";
    }
}
