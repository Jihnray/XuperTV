package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t extends a0.e.d.AbstractC0021d {
    private final String a;

    static final class b extends a0.e.d.AbstractC0021d.a {
        private String a;

        @Override // g5.a0.e.d.AbstractC0021d.a
        public a0.e.d.AbstractC0021d a() {
            String str = "";
            if (this.a == null) {
                str = " content";
            }
            if (str.isEmpty()) {
                return new t(this.a);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g5.a0.e.d.AbstractC0021d.a
        public a0.e.d.AbstractC0021d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.a = str;
            return this;
        }

        b() {
        }
    }

    private t(String str) {
        this.a = str;
    }

    @Override // g5.a0.e.d.AbstractC0021d
    public String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0.e.d.AbstractC0021d) {
            return this.a.equals(((a0.e.d.AbstractC0021d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.a + "}";
    }
}
