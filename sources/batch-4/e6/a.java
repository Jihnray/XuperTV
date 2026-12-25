package e6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static final a p = new C0010a().a();
    private final long a;
    private final String b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f525f;
    private final String g;
    private final int h;
    private final int i;
    private final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f527l;
    private final String m;
    private final long n;
    private final String o;

    /* JADX INFO: renamed from: e6.a$a, reason: collision with other inner class name */
    public static final class C0010a {
        private long a = 0L;
        private String b = "";
        private String c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f528d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f529e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f530f = "";
        private String g = "";
        private int h = 0;
        private int i = 0;
        private String j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f531k = 0L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f532l = b.UNKNOWN_EVENT;
        private String m = "";
        private long n = 0L;
        private String o = "";

        public a a() {
            return new a(this.a, this.b, this.c, this.f528d, this.f529e, this.f530f, this.g, this.h, this.i, this.j, this.f531k, this.f532l, this.m, this.n, this.o);
        }

        public C0010a b(String str) {
            this.m = str;
            return this;
        }

        public C0010a c(String str) {
            this.g = str;
            return this;
        }

        public C0010a d(String str) {
            this.o = str;
            return this;
        }

        public C0010a e(b bVar) {
            this.f532l = bVar;
            return this;
        }

        public C0010a f(String str) {
            this.c = str;
            return this;
        }

        public C0010a g(String str) {
            this.b = str;
            return this;
        }

        public C0010a h(c cVar) {
            this.f528d = cVar;
            return this;
        }

        public C0010a i(String str) {
            this.f530f = str;
            return this;
        }

        public C0010a j(long j) {
            this.a = j;
            return this;
        }

        public C0010a k(d dVar) {
            this.f529e = dVar;
            return this;
        }

        public C0010a l(String str) {
            this.j = str;
            return this;
        }

        public C0010a m(int i) {
            this.i = i;
            return this;
        }

        C0010a() {
        }
    }

    public enum b implements t5.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int a;

        @Override // t5.c
        public int a() {
            return this.a;
        }

        b(int i) {
            this.a = i;
        }
    }

    public enum c implements t5.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int a;

        @Override // t5.c
        public int a() {
            return this.a;
        }

        c(int i) {
            this.a = i;
        }
    }

    public enum d implements t5.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int a;

        @Override // t5.c
        public int a() {
            return this.a;
        }

        d(int i) {
            this.a = i;
        }
    }

    a(long j, String str, String str2, c cVar, d dVar, String str3, String str4, int i, int i2, String str5, long j2, b bVar, String str6, long j3, String str7) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.f523d = cVar;
        this.f524e = dVar;
        this.f525f = str3;
        this.g = str4;
        this.h = i;
        this.i = i2;
        this.j = str5;
        this.f526k = j2;
        this.f527l = bVar;
        this.m = str6;
        this.n = j3;
        this.o = str7;
    }

    public static C0010a p() {
        return new C0010a();
    }

    @t5.d(tag = 13)
    public String a() {
        return this.m;
    }

    @t5.d(tag = 11)
    public long b() {
        return this.f526k;
    }

    @t5.d(tag = 14)
    public long c() {
        return this.n;
    }

    @t5.d(tag = 7)
    public String d() {
        return this.g;
    }

    @t5.d(tag = 15)
    public String e() {
        return this.o;
    }

    @t5.d(tag = 12)
    public b f() {
        return this.f527l;
    }

    @t5.d(tag = 3)
    public String g() {
        return this.c;
    }

    @t5.d(tag = 2)
    public String h() {
        return this.b;
    }

    @t5.d(tag = 4)
    public c i() {
        return this.f523d;
    }

    @t5.d(tag = 6)
    public String j() {
        return this.f525f;
    }

    @t5.d(tag = 8)
    public int k() {
        return this.h;
    }

    @t5.d(tag = 1)
    public long l() {
        return this.a;
    }

    @t5.d(tag = 5)
    public d m() {
        return this.f524e;
    }

    @t5.d(tag = 10)
    public String n() {
        return this.j;
    }

    @t5.d(tag = 9)
    public int o() {
        return this.i;
    }
}
