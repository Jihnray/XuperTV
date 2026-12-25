package ca;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c1 {
    private double a;
    private Double b;
    private Double c;
    private Double d;
    private String e;
    private String f;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return Double.compare(this.a, c1Var.a) == 0 && kotlin.jvm.internal.k.a(this.b, c1Var.b) && kotlin.jvm.internal.k.a(this.c, c1Var.c) && kotlin.jvm.internal.k.a(this.d, c1Var.d) && kotlin.jvm.internal.k.a(this.e, c1Var.e) && kotlin.jvm.internal.k.a(this.f, c1Var.f);
    }

    public int hashCode() {
        int iA = b1.a(this.a) * 31;
        Double d = this.b;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.d;
        return ((((iHashCode2 + (d3 != null ? d3.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    public String toString() {
        return "OneUrlTotalPingResult(rateOfSuccess=" + this.a + ", minTimeMs=" + this.b + ", maxTimeMs=" + this.c + ", avgTimeMs=" + this.d + ", msg=" + this.e + ", pingHost=" + this.f + ')';
    }

    public c1(double d, Double d2, Double d3, Double d4, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "msg");
        kotlin.jvm.internal.k.f(str2, "pingHost");
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = str;
        this.f = str2;
    }

    public final Double a() {
        return this.d;
    }

    public final Double b() {
        return this.c;
    }

    public final Double c() {
        return this.b;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.f;
    }

    public final double f() {
        return this.a;
    }
}
