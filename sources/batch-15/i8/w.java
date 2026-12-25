package i8;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w {
    private final int a;
    private final String b;
    private final Integer c;
    private final Integer d;
    private final Integer e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.a == wVar.a && kotlin.jvm.internal.k.a(this.b, wVar.b) && kotlin.jvm.internal.k.a(this.c, wVar.c) && kotlin.jvm.internal.k.a(this.d, wVar.d) && kotlin.jvm.internal.k.a(this.e, wVar.e);
    }

    public int hashCode() {
        int iHashCode = ((this.a * 31) + this.b.hashCode()) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "MenuItem(id=" + this.a + ", title=" + this.b + ", iconNormalRes=" + this.c + ", iconSecondRes=" + this.d + ", iconFocusRes=" + this.e + ")";
    }

    public w(int i, String str, Integer num, Integer num2, Integer num3) {
        kotlin.jvm.internal.k.f(str, "title");
        this.a = i;
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = num3;
    }

    public final Integer a() {
        return this.e;
    }

    public final Integer b() {
        return this.c;
    }

    public final Integer c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    public final String e() {
        return this.b;
    }
}
