package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y extends c0.b {
    private final int a;
    private final String b;
    private final int c;
    private final long d;
    private final long e;
    private final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f124i;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0.b)) {
            return false;
        }
        c0.b bVar = (c0.b) obj;
        return this.a == bVar.a() && this.b.equals(bVar.g()) && this.c == bVar.b() && this.d == bVar.j() && this.e == bVar.d() && this.f == bVar.e() && this.f122g == bVar.i() && this.f123h.equals(bVar.f()) && this.f124i.equals(bVar.h());
    }

    @Override // g5.c0.b
    public int a() {
        return this.a;
    }

    @Override // g5.c0.b
    public int b() {
        return this.c;
    }

    @Override // g5.c0.b
    public long d() {
        return this.e;
    }

    @Override // g5.c0.b
    public boolean e() {
        return this.f;
    }

    @Override // g5.c0.b
    public String f() {
        return this.f123h;
    }

    @Override // g5.c0.b
    public String g() {
        return this.b;
    }

    @Override // g5.c0.b
    public String h() {
        return this.f124i;
    }

    public int hashCode() {
        int iHashCode = (((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003;
        long j2 = this.d;
        int i8 = (iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j8 = this.e;
        return ((((((((i8 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.f122g) * 1000003) ^ this.f123h.hashCode()) * 1000003) ^ this.f124i.hashCode();
    }

    @Override // g5.c0.b
    public int i() {
        return this.f122g;
    }

    @Override // g5.c0.b
    public long j() {
        return this.d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.a + ", model=" + this.b + ", availableProcessors=" + this.c + ", totalRam=" + this.d + ", diskSpace=" + this.e + ", isEmulator=" + this.f + ", state=" + this.f122g + ", manufacturer=" + this.f123h + ", modelClass=" + this.f124i + "}";
    }

    y(int i8, String str, int i9, long j2, long j8, boolean z, int i10, String str2, String str3) {
        this.a = i8;
        if (str != null) {
            this.b = str;
            this.c = i9;
            this.d = j2;
            this.e = j8;
            this.f = z;
            this.f122g = i10;
            if (str2 != null) {
                this.f123h = str2;
                if (str3 != null) {
                    this.f124i = str3;
                    return;
                }
                throw new NullPointerException("Null modelClass");
            }
            throw new NullPointerException("Null manufacturer");
        }
        throw new NullPointerException("Null model");
    }
}
