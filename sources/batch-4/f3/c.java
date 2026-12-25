package f3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c extends f3.a {
    private final Integer a;
    private final String b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f578f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f580l;

    static final class b extends f3.a.AbstractC0014a {
        private Integer a;
        private String b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f583f;
        private String g;
        private String h;
        private String i;
        private String j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f584k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f585l;

        @Override // f3.a.AbstractC0014a
        public f3.a a() {
            return new c(this.a, this.b, this.c, this.f581d, this.f582e, this.f583f, this.g, this.h, this.i, this.j, this.f584k, this.f585l);
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a b(String str) {
            this.f585l = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a c(String str) {
            this.j = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a d(String str) {
            this.f581d = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a e(String str) {
            this.h = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a f(String str) {
            this.c = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a g(String str) {
            this.i = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a h(String str) {
            this.g = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a i(String str) {
            this.f584k = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a j(String str) {
            this.b = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a k(String str) {
            this.f583f = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a l(String str) {
            this.f582e = str;
            return this;
        }

        @Override // f3.a.AbstractC0014a
        public f3.a.AbstractC0014a m(Integer num) {
            this.a = num;
            return this;
        }

        b() {
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f3.a)) {
            return false;
        }
        f3.a aVar = (f3.a) obj;
        Integer num = this.a;
        if (num != null ? num.equals(aVar.m()) : aVar.m() == null) {
            String str = this.b;
            if (str != null ? str.equals(aVar.j()) : aVar.j() == null) {
                String str2 = this.c;
                if (str2 != null ? str2.equals(aVar.f()) : aVar.f() == null) {
                    String str3 = this.f576d;
                    if (str3 != null ? str3.equals(aVar.d()) : aVar.d() == null) {
                        String str4 = this.f577e;
                        if (str4 != null ? str4.equals(aVar.l()) : aVar.l() == null) {
                            String str5 = this.f578f;
                            if (str5 != null ? str5.equals(aVar.k()) : aVar.k() == null) {
                                String str6 = this.g;
                                if (str6 != null ? str6.equals(aVar.h()) : aVar.h() == null) {
                                    String str7 = this.h;
                                    if (str7 != null ? str7.equals(aVar.e()) : aVar.e() == null) {
                                        String str8 = this.i;
                                        if (str8 != null ? str8.equals(aVar.g()) : aVar.g() == null) {
                                            String str9 = this.j;
                                            if (str9 != null ? str9.equals(aVar.c()) : aVar.c() == null) {
                                                String str10 = this.f579k;
                                                if (str10 != null ? str10.equals(aVar.i()) : aVar.i() == null) {
                                                    String str11 = this.f580l;
                                                    if (str11 == null) {
                                                        if (aVar.b() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(aVar.b())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private c(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.f576d = str3;
        this.f577e = str4;
        this.f578f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.f579k = str10;
        this.f580l = str11;
    }

    @Override // f3.a
    public String b() {
        return this.f580l;
    }

    @Override // f3.a
    public String c() {
        return this.j;
    }

    @Override // f3.a
    public String d() {
        return this.f576d;
    }

    @Override // f3.a
    public String e() {
        return this.h;
    }

    @Override // f3.a
    public String f() {
        return this.c;
    }

    @Override // f3.a
    public String g() {
        return this.i;
    }

    @Override // f3.a
    public String h() {
        return this.g;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f576d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f577e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f578f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f579k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f580l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // f3.a
    public String i() {
        return this.f579k;
    }

    @Override // f3.a
    public String j() {
        return this.b;
    }

    @Override // f3.a
    public String k() {
        return this.f578f;
    }

    @Override // f3.a
    public String l() {
        return this.f577e;
    }

    @Override // f3.a
    public Integer m() {
        return this.a;
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.a + ", model=" + this.b + ", hardware=" + this.c + ", device=" + this.f576d + ", product=" + this.f577e + ", osBuild=" + this.f578f + ", manufacturer=" + this.g + ", fingerprint=" + this.h + ", locale=" + this.i + ", country=" + this.j + ", mccMnc=" + this.f579k + ", applicationBuild=" + this.f580l + "}";
    }
}
