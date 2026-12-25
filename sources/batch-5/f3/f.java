package f3;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class f extends l {
    private final long a;
    private final Integer b;
    private final long c;
    private final byte[] d;
    private final String e;
    private final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f6g;

    static final class b extends l.a {
        private Long a;
        private Integer b;
        private Long c;
        private byte[] d;
        private String e;
        private Long f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o f7g;

        @Override // f3.l.a
        public l a() {
            String str = "";
            if (this.a == null) {
                str = " eventTimeMs";
            }
            if (this.c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.f7g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f3.l.a
        public l.a b(Integer num) {
            this.b = num;
            return this;
        }

        @Override // f3.l.a
        public l.a e(o oVar) {
            this.f7g = oVar;
            return this;
        }

        @Override // f3.l.a
        l.a f(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // f3.l.a
        l.a g(String str) {
            this.e = str;
            return this;
        }

        b() {
        }

        @Override // f3.l.a
        public l.a c(long j2) {
            this.a = Long.valueOf(j2);
            return this;
        }

        @Override // f3.l.a
        public l.a d(long j2) {
            this.c = Long.valueOf(j2);
            return this;
        }

        @Override // f3.l.a
        public l.a h(long j2) {
            this.f = Long.valueOf(j2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.a == lVar.c() && ((num = this.b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.c == lVar.d()) {
            if (Arrays.equals(this.d, lVar instanceof f ? ((f) lVar).d : lVar.f()) && ((str = this.e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f == lVar.h()) {
                o oVar = this.f6g;
                if (oVar == null) {
                    if (lVar.e() == null) {
                        return true;
                    }
                } else if (oVar.equals(lVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    private f(long j2, Integer num, long j8, byte[] bArr, String str, long j9, o oVar) {
        this.a = j2;
        this.b = num;
        this.c = j8;
        this.d = bArr;
        this.e = str;
        this.f = j9;
        this.f6g = oVar;
    }

    @Override // f3.l
    public Integer b() {
        return this.b;
    }

    @Override // f3.l
    public long c() {
        return this.a;
    }

    @Override // f3.l
    public long d() {
        return this.c;
    }

    @Override // f3.l
    public o e() {
        return this.f6g;
    }

    @Override // f3.l
    public byte[] f() {
        return this.d;
    }

    @Override // f3.l
    public String g() {
        return this.e;
    }

    @Override // f3.l
    public long h() {
        return this.f;
    }

    public int hashCode() {
        long j2 = this.a;
        int i8 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j8 = this.c;
        int iHashCode2 = (((((i8 ^ iHashCode) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j9 = this.f;
        int i9 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j9 >>> 32) ^ j9))) * 1000003;
        o oVar = this.f6g;
        return i9 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.f6g + "}";
    }
}
