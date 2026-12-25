package ca;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f1 {
    private String a;
    private String b;
    private Double c;
    private String d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return kotlin.jvm.internal.k.a(this.a, f1Var.a) && kotlin.jvm.internal.k.a(this.b, f1Var.b) && kotlin.jvm.internal.k.a(this.c, f1Var.c) && kotlin.jvm.internal.k.a(this.d, f1Var.d);
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Double d = this.c;
        return ((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "PingResult(http_code=" + this.a + ", msg=" + this.b + ", total_ms=" + this.c + ", host=" + this.d + ')';
    }

    public f1(String str, String str2, Double d, String str3) {
        kotlin.jvm.internal.k.f(str, "http_code");
        kotlin.jvm.internal.k.f(str2, "msg");
        kotlin.jvm.internal.k.f(str3, "host");
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = str3;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final Double d() {
        return this.c;
    }
}
