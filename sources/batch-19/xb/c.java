package xb;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    private long a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private List<String> g;
    private long h;
    private String i;
    private String j;
    private f k;
    private a l;
    private e m;
    private ArrayList<b> n;

    public c() {
        this(0L, null, null, null, null, null, null, 0L, null, null, null, null, null, null, 16383, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && k.a(this.b, cVar.b) && k.a(this.c, cVar.c) && k.a(this.d, cVar.d) && k.a(this.e, cVar.e) && k.a(this.f, cVar.f) && k.a(this.g, cVar.g) && this.h == cVar.h && k.a(this.i, cVar.i) && k.a(this.j, cVar.j) && k.a(this.k, cVar.k) && k.a(this.l, cVar.l) && k.a(this.m, cVar.m) && k.a(this.n, cVar.n);
    }

    public int hashCode() {
        int iA = ((((((((((p0.a.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        List<String> list = this.g;
        int iHashCode = (((((((iA + (list == null ? 0 : list.hashCode())) * 31) + p0.a.a(this.h)) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31;
        f fVar = this.k;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        a aVar = this.l;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        e eVar = this.m;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        ArrayList<b> arrayList = this.n;
        return iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "PlayStatus(duration=" + this.a + ", program=" + this.b + ", title=" + this.c + ", buss=" + this.d + ", media=" + this.e + ", play_url=" + this.f + ", links=" + this.g + ", latency=" + this.h + ", format=" + this.i + ", player=" + this.j + ", video=" + this.k + ", audio=" + this.l + ", subtitle=" + this.m + ", tracks=" + this.n + ')';
    }

    public c(long j, String str, String str2, String str3, String str4, String str5, List<String> list, long j2, String str6, String str7, f fVar, a aVar, e eVar, ArrayList<b> arrayList) {
        k.f(str, "program");
        k.f(str2, "title");
        k.f(str3, "buss");
        k.f(str4, "media");
        k.f(str5, "play_url");
        k.f(str6, "format");
        k.f(str7, "player");
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = list;
        this.h = j2;
        this.i = str6;
        this.j = str7;
        this.k = fVar;
        this.l = aVar;
        this.m = eVar;
        this.n = arrayList;
    }

    public final a a() {
        return this.l;
    }

    public final String b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.j;
    }

    public final ArrayList<b> f() {
        return this.n;
    }

    public final f g() {
        return this.k;
    }

    public final void h(a aVar) {
        this.l = aVar;
    }

    public final void i(String str) {
        k.f(str, "<set-?>");
        this.d = str;
    }

    public final void j(long j) {
        this.a = j;
    }

    public final void k(String str) {
        k.f(str, "<set-?>");
        this.i = str;
    }

    public final void l(long j) {
        this.h = j;
    }

    public final void m(List<String> list) {
        this.g = list;
    }

    public final void n(String str) {
        k.f(str, "<set-?>");
        this.e = str;
    }

    public final void o(String str) {
        k.f(str, "<set-?>");
        this.f = str;
    }

    public final void p(String str) {
        k.f(str, "<set-?>");
        this.j = str;
    }

    public final void q(String str) {
        k.f(str, "<set-?>");
        this.b = str;
    }

    public final void r(e eVar) {
        this.m = eVar;
    }

    public final void s(String str) {
        k.f(str, "<set-?>");
        this.c = str;
    }

    public final void t(ArrayList<b> arrayList) {
        this.n = arrayList;
    }

    public final void u(f fVar) {
        this.k = fVar;
    }

    public /* synthetic */ c(long j, String str, String str2, String str3, String str4, String str5, List list, long j2, String str6, String str7, f fVar, a aVar, e eVar, ArrayList arrayList, int i, g gVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? null : list, (i & 128) != 0 ? -1L : j2, (i & 256) != 0 ? "" : str6, (i & 512) == 0 ? str7 : "", (i & 1024) != 0 ? null : fVar, (i & 2048) != 0 ? null : aVar, (i & 4096) != 0 ? null : eVar, (i & 8192) != 0 ? null : arrayList);
    }
}
