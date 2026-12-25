package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m extends a0.e.d.a.b {
    private final b0<a0.e.d.a.b.AbstractC0017e> a;
    private final a0.e.d.a.b.c b;
    private final a0.a c;
    private final a0.e.d.a.b.AbstractC0015d d;
    private final b0<a0.e.d.a.b.AbstractC0011a> e;

    static final class b extends a0.e.d.a.b.AbstractC0013b {
        private b0<a0.e.d.a.b.AbstractC0017e> a;
        private a0.e.d.a.b.c b;
        private a0.a c;
        private a0.e.d.a.b.AbstractC0015d d;
        private b0<a0.e.d.a.b.AbstractC0011a> e;

        @Override // g5.a0.e.d.a.b.AbstractC0013b
        public a0.e.d.a.b a() {
            String str = "";
            if (this.d == null) {
                str = " signal";
            }
            if (this.e == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new m(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.a.b.AbstractC0013b
        public a0.e.d.a.b.AbstractC0013b b(a0.a aVar) {
            this.c = aVar;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0013b
        public a0.e.d.a.b.AbstractC0013b c(b0<a0.e.d.a.b.AbstractC0011a> b0Var) {
            if (b0Var == null) {
                throw new NullPointerException("Null binaries");
            }
            this.e = b0Var;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0013b
        public a0.e.d.a.b.AbstractC0013b d(a0.e.d.a.b.c cVar) {
            this.b = cVar;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0013b
        public a0.e.d.a.b.AbstractC0013b e(a0.e.d.a.b.AbstractC0015d abstractC0015d) {
            if (abstractC0015d == null) {
                throw new NullPointerException("Null signal");
            }
            this.d = abstractC0015d;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0013b
        public a0.e.d.a.b.AbstractC0013b f(b0<a0.e.d.a.b.AbstractC0017e> b0Var) {
            this.a = b0Var;
            return this;
        }

        b() {
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.a.b)) {
            return false;
        }
        a0.e.d.a.b bVar = (a0.e.d.a.b) obj;
        b0<a0.e.d.a.b.AbstractC0017e> b0Var = this.a;
        if (b0Var != null ? b0Var.equals(bVar.f()) : bVar.f() == null) {
            a0.e.d.a.b.c cVar = this.b;
            if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                a0.a aVar = this.c;
                if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                    if (this.d.equals(bVar.e()) && this.e.equals(bVar.c())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private m(b0<a0.e.d.a.b.AbstractC0017e> b0Var, a0.e.d.a.b.c cVar, a0.a aVar, a0.e.d.a.b.AbstractC0015d abstractC0015d, b0<a0.e.d.a.b.AbstractC0011a> b0Var2) {
        this.a = b0Var;
        this.b = cVar;
        this.c = aVar;
        this.d = abstractC0015d;
        this.e = b0Var2;
    }

    @Override // g5.a0.e.d.a.b
    public a0.a b() {
        return this.c;
    }

    @Override // g5.a0.e.d.a.b
    public b0<a0.e.d.a.b.AbstractC0011a> c() {
        return this.e;
    }

    @Override // g5.a0.e.d.a.b
    public a0.e.d.a.b.c d() {
        return this.b;
    }

    @Override // g5.a0.e.d.a.b
    public a0.e.d.a.b.AbstractC0015d e() {
        return this.d;
    }

    @Override // g5.a0.e.d.a.b
    public b0<a0.e.d.a.b.AbstractC0017e> f() {
        return this.a;
    }

    public int hashCode() {
        b0<a0.e.d.a.b.AbstractC0017e> b0Var = this.a;
        int iHashCode = ((b0Var == null ? 0 : b0Var.hashCode()) ^ 1000003) * 1000003;
        a0.e.d.a.b.c cVar = this.b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        a0.a aVar = this.c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", signal=" + this.d + ", binaries=" + this.e + "}";
    }
}
