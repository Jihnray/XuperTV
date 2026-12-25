package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l extends a0.e.d.a {
    private final a0.e.d.a.b a;
    private final b0<a0.c> b;
    private final b0<a0.c> c;
    private final Boolean d;
    private final int e;

    static final class b extends a0.e.d.a.AbstractC0010a {
        private a0.e.d.a.b a;
        private b0<a0.c> b;
        private b0<a0.c> c;
        private Boolean d;
        private Integer e;

        b() {
        }

        @Override // g5.a0.e.d.a.AbstractC0010a
        public a0.e.d.a a() {
            String str = "";
            if (this.a == null) {
                str = " execution";
            }
            if (this.e == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new l(this.a, this.b, this.c, this.d, this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.a.AbstractC0010a
        public a0.e.d.a.AbstractC0010a b(Boolean bool) {
            this.d = bool;
            return this;
        }

        @Override // g5.a0.e.d.a.AbstractC0010a
        public a0.e.d.a.AbstractC0010a c(b0<a0.c> b0Var) {
            this.b = b0Var;
            return this;
        }

        @Override // g5.a0.e.d.a.AbstractC0010a
        public a0.e.d.a.AbstractC0010a d(a0.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.a = bVar;
            return this;
        }

        @Override // g5.a0.e.d.a.AbstractC0010a
        public a0.e.d.a.AbstractC0010a e(b0<a0.c> b0Var) {
            this.c = b0Var;
            return this;
        }

        private b(a0.e.d.a aVar) {
            this.a = aVar.d();
            this.b = aVar.c();
            this.c = aVar.e();
            this.d = aVar.b();
            this.e = Integer.valueOf(aVar.f());
        }

        @Override // g5.a0.e.d.a.AbstractC0010a
        public a0.e.d.a.AbstractC0010a f(int i8) {
            this.e = Integer.valueOf(i8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        b0<a0.c> b0Var;
        b0<a0.c> b0Var2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.a)) {
            return false;
        }
        a0.e.d.a aVar = (a0.e.d.a) obj;
        return this.a.equals(aVar.d()) && ((b0Var = this.b) != null ? b0Var.equals(aVar.c()) : aVar.c() == null) && ((b0Var2 = this.c) != null ? b0Var2.equals(aVar.e()) : aVar.e() == null) && ((bool = this.d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.e == aVar.f();
    }

    private l(a0.e.d.a.b bVar, b0<a0.c> b0Var, b0<a0.c> b0Var2, Boolean bool, int i8) {
        this.a = bVar;
        this.b = b0Var;
        this.c = b0Var2;
        this.d = bool;
        this.e = i8;
    }

    @Override // g5.a0.e.d.a
    public Boolean b() {
        return this.d;
    }

    @Override // g5.a0.e.d.a
    public b0<a0.c> c() {
        return this.b;
    }

    @Override // g5.a0.e.d.a
    public a0.e.d.a.b d() {
        return this.a;
    }

    @Override // g5.a0.e.d.a
    public b0<a0.c> e() {
        return this.c;
    }

    @Override // g5.a0.e.d.a
    public int f() {
        return this.e;
    }

    @Override // g5.a0.e.d.a
    public a0.e.d.a.AbstractC0010a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        b0<a0.c> b0Var = this.b;
        int iHashCode2 = (iHashCode ^ (b0Var == null ? 0 : b0Var.hashCode())) * 1000003;
        b0<a0.c> b0Var2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (b0Var2 == null ? 0 : b0Var2.hashCode())) * 1000003;
        Boolean bool = this.d;
        return ((iHashCode3 ^ (bool != null ? bool.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public String toString() {
        return "Application{execution=" + this.a + ", customAttributes=" + this.b + ", internalKeys=" + this.c + ", background=" + this.d + ", uiOrientation=" + this.e + "}";
    }
}
