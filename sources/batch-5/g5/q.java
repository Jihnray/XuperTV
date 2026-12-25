package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q extends a0.e.d.a.b.AbstractC0017e {
    private final String a;
    private final int b;
    private final b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> c;

    static final class b extends a0.e.d.a.b.AbstractC0017e.AbstractC0018a {
        private String a;
        private Integer b;
        private b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> c;

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0018a
        public a0.e.d.a.b.AbstractC0017e a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.b == null) {
                str = str + " importance";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new q(this.a, this.b.intValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0018a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0018a b(b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> b0Var) {
            if (b0Var == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = b0Var;
            return this;
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0018a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0018a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.d.a.b.AbstractC0017e.AbstractC0018a
        public a0.e.d.a.b.AbstractC0017e.AbstractC0018a c(int i8) {
            this.b = Integer.valueOf(i8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.d.a.b.AbstractC0017e)) {
            return false;
        }
        a0.e.d.a.b.AbstractC0017e abstractC0017e = (a0.e.d.a.b.AbstractC0017e) obj;
        return this.a.equals(abstractC0017e.d()) && this.b == abstractC0017e.c() && this.c.equals(abstractC0017e.b());
    }

    private q(String str, int i8, b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> b0Var) {
        this.a = str;
        this.b = i8;
        this.c = b0Var;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e
    public b0<a0.e.d.a.b.AbstractC0017e.AbstractC0019b> b() {
        return this.c;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e
    public int c() {
        return this.b;
    }

    @Override // g5.a0.e.d.a.b.AbstractC0017e
    public String d() {
        return this.a;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }
}
