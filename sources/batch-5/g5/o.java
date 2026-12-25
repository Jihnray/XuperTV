package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class o extends a0.e.d.a.b.c {
    private final String a;
    private final String b;
    private final b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> c;
    private final a0.e.d.a.b.c d;
    private final int e;

    static final class b extends a0.e.d.a.b.c.AbstractC0014a {
        private String a;
        private String b;
        private b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> c;
        private a0.e.d.a.b.c d;
        private Integer e;

        @Override // g5.a0.e.d.a.b.c.AbstractC0014a
        public a0.e.d.a.b.c a() {
            String str = "";
            if (this.a == null) {
                str = " type";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (this.e == null) {
                str = str + " overflowCount";
            }
            if (str.isEmpty()) {
                return new o(this.a, this.b, this.c, this.d, this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.a.b.c.AbstractC0014a
        public a0.e.d.a.b.c.AbstractC0014a b(a0.e.d.a.b.c cVar) {
            this.d = cVar;
            return this;
        }

        @Override // g5.a0.e.d.a.b.c.AbstractC0014a
        public a0.e.d.a.b.c.AbstractC0014a c(b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> b0Var) {
            if (b0Var == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = b0Var;
            return this;
        }

        @Override // g5.a0.e.d.a.b.c.AbstractC0014a
        public a0.e.d.a.b.c.AbstractC0014a e(String str) {
            this.b = str;
            return this;
        }

        @Override // g5.a0.e.d.a.b.c.AbstractC0014a
        public a0.e.d.a.b.c.AbstractC0014a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.a = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.d.a.b.c.AbstractC0014a
        public a0.e.d.a.b.c.AbstractC0014a d(int i8) {
            this.e = Integer.valueOf(i8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        a0.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.a.b.c)) {
            return false;
        }
        a0.e.d.a.b.c cVar2 = (a0.e.d.a.b.c) obj;
        return this.a.equals(cVar2.f()) && ((str = this.b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.c.equals(cVar2.c()) && ((cVar = this.d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.e == cVar2.d();
    }

    private o(String str, String str2, b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> b0Var, a0.e.d.a.b.c cVar, int i8) {
        this.a = str;
        this.b = str2;
        this.c = b0Var;
        this.d = cVar;
        this.e = i8;
    }

    @Override // g5.a0.e.d.a.b.c
    public a0.e.d.a.b.c b() {
        return this.d;
    }

    @Override // g5.a0.e.d.a.b.c
    public b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> c() {
        return this.c;
    }

    @Override // g5.a0.e.d.a.b.c
    public int d() {
        return this.e;
    }

    @Override // g5.a0.e.d.a.b.c
    public String e() {
        return this.b;
    }

    @Override // g5.a0.e.d.a.b.c
    public String f() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        a0.e.d.a.b.c cVar = this.d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public String toString() {
        return "Exception{type=" + this.a + ", reason=" + this.b + ", frames=" + this.c + ", causedBy=" + this.d + ", overflowCount=" + this.e + "}";
    }
}
