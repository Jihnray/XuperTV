package nc;

import core.request.result.PosterList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    private Integer a;
    private Integer b;
    private String c;
    private String d;
    private String e;
    private List<PosterList> f;

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.d;
    }

    public final Integer c() {
        return this.a;
    }

    public final String d() {
        return this.c;
    }

    public final Integer e() {
        return this.b;
    }

    public final List<PosterList> f() {
        return this.f;
    }

    public String toString() {
        return "HomeVodColumn(id=" + this.a + ", parentId=" + this.b + ", name=" + this.c + ", code=" + this.d + ", alias=" + this.e + ", posterList=" + this.f + ')';
    }

    public c(Integer num, Integer num2, String str, String str2, String str3, List<PosterList> list) {
        this.a = num;
        this.b = num2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = list;
    }
}
