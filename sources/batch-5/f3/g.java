package f3;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g extends m {
    private final long a;
    private final long b;
    private final k c;
    private final Integer d;
    private final String e;
    private final List<l> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f8g;

    static final class b extends m.a {
        private Long a;
        private Long b;
        private k c;
        private Integer d;
        private String e;
        private List<l> f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f9g;

        @Override // f3.m.a
        public m a() {
            String str = "";
            if (this.a == null) {
                str = " requestTimeMs";
            }
            if (this.b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.f9g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f3.m.a
        public m.a b(k kVar) {
            this.c = kVar;
            return this;
        }

        @Override // f3.m.a
        public m.a c(List<l> list) {
            this.f = list;
            return this;
        }

        @Override // f3.m.a
        m.a d(Integer num) {
            this.d = num;
            return this;
        }

        @Override // f3.m.a
        m.a e(String str) {
            this.e = str;
            return this;
        }

        @Override // f3.m.a
        public m.a f(p pVar) {
            this.f9g = pVar;
            return this;
        }

        b() {
        }

        @Override // f3.m.a
        public m.a g(long j2) {
            this.a = Long.valueOf(j2);
            return this;
        }

        @Override // f3.m.a
        public m.a h(long j2) {
            this.b = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.a == mVar.g() && this.b == mVar.h() && ((kVar = this.c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f) != null ? list.equals(mVar.c()) : mVar.c() == null)) {
            p pVar = this.f8g;
            if (pVar == null) {
                if (mVar.f() == null) {
                    return true;
                }
            } else if (pVar.equals(mVar.f())) {
                return true;
            }
        }
        return false;
    }

    private g(long j2, long j8, k kVar, Integer num, String str, List<l> list, p pVar) {
        this.a = j2;
        this.b = j8;
        this.c = kVar;
        this.d = num;
        this.e = str;
        this.f = list;
        this.f8g = pVar;
    }

    @Override // f3.m
    public k b() {
        return this.c;
    }

    @Override // f3.m
    public List<l> c() {
        return this.f;
    }

    @Override // f3.m
    public Integer d() {
        return this.d;
    }

    @Override // f3.m
    public String e() {
        return this.e;
    }

    @Override // f3.m
    public p f() {
        return this.f8g;
    }

    @Override // f3.m
    public long g() {
        return this.a;
    }

    @Override // f3.m
    public long h() {
        return this.b;
    }

    public int hashCode() {
        long j2 = this.a;
        long j8 = this.b;
        int i8 = (((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        k kVar = this.c;
        int iHashCode = (i8 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<l> list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f8g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.f8g + "}";
    }
}
