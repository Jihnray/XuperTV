package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u extends a0.e.AbstractC0022e {
    private final int a;
    private final String b;
    private final String c;
    private final boolean d;

    static final class b extends a0.e.AbstractC0022e.a {
        private Integer a;
        private String b;
        private String c;
        private Boolean d;

        @Override // g5.a0.e.AbstractC0022e.a
        public a0.e.AbstractC0022e a() {
            String str = "";
            if (this.a == null) {
                str = " platform";
            }
            if (this.b == null) {
                str = str + " version";
            }
            if (this.c == null) {
                str = str + " buildVersion";
            }
            if (this.d == null) {
                str = str + " jailbroken";
            }
            if (str.isEmpty()) {
                return new u(this.a.intValue(), this.b, this.c, this.d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.AbstractC0022e.a
        public a0.e.AbstractC0022e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.c = str;
            return this;
        }

        @Override // g5.a0.e.AbstractC0022e.a
        public a0.e.AbstractC0022e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.b = str;
            return this;
        }

        b() {
        }

        @Override // g5.a0.e.AbstractC0022e.a
        public a0.e.AbstractC0022e.a c(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }

        @Override // g5.a0.e.AbstractC0022e.a
        public a0.e.AbstractC0022e.a d(int i8) {
            this.a = Integer.valueOf(i8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.e.AbstractC0022e)) {
            return false;
        }
        a0.e.AbstractC0022e abstractC0022e = (a0.e.AbstractC0022e) obj;
        return this.a == abstractC0022e.c() && this.b.equals(abstractC0022e.d()) && this.c.equals(abstractC0022e.b()) && this.d == abstractC0022e.e();
    }

    private u(int i8, String str, String str2, boolean z) {
        this.a = i8;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    @Override // g5.a0.e.AbstractC0022e
    public String b() {
        return this.c;
    }

    @Override // g5.a0.e.AbstractC0022e
    public int c() {
        return this.a;
    }

    @Override // g5.a0.e.AbstractC0022e
    public String d() {
        return this.b;
    }

    @Override // g5.a0.e.AbstractC0022e
    public boolean e() {
        return this.d;
    }

    public int hashCode() {
        return ((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ (this.d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.a + ", version=" + this.b + ", buildVersion=" + this.c + ", jailbroken=" + this.d + "}";
    }
}
