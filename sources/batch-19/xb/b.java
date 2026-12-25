package xb;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    private int a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;

    public b() {
        this(0, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && k.a(this.b, bVar.b) && k.a(this.c, bVar.c) && k.a(this.d, bVar.d) && k.a(this.e, bVar.e) && k.a(this.f, bVar.f) && k.a(this.g, bVar.g) && k.a(this.h, bVar.h) && k.a(this.i, bVar.i) && k.a(this.j, bVar.j);
    }

    public int hashCode() {
        return (((((((((((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode();
    }

    public String toString() {
        return "MultiTrackInfo(id=" + this.a + ", type=" + this.b + ", codec=" + this.c + ", frame_rate=" + this.d + ", pixel_format=" + this.e + ", resolution=" + this.f + ", lang=" + this.g + ", channels=" + this.h + ", sample_rate=" + this.i + ", bit_depth=" + this.j + ')';
    }

    public b(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        k.f(str, "type");
        k.f(str2, "codec");
        k.f(str3, "frame_rate");
        k.f(str4, "pixel_format");
        k.f(str5, "resolution");
        k.f(str6, "lang");
        k.f(str7, "channels");
        k.f(str8, "sample_rate");
        k.f(str9, "bit_depth");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.g;
    }

    public final String d() {
        return this.b;
    }

    public final void e(String str) {
        k.f(str, "<set-?>");
        this.h = str;
    }

    public final void f(String str) {
        k.f(str, "<set-?>");
        this.c = str;
    }

    public final void g(String str) {
        k.f(str, "<set-?>");
        this.d = str;
    }

    public final void h(int i) {
        this.a = i;
    }

    public final void i(String str) {
        k.f(str, "<set-?>");
        this.g = str;
    }

    public final void j(String str) {
        k.f(str, "<set-?>");
        this.e = str;
    }

    public final void k(String str) {
        k.f(str, "<set-?>");
        this.f = str;
    }

    public final void l(String str) {
        k.f(str, "<set-?>");
        this.i = str;
    }

    public final void m(String str) {
        k.f(str, "<set-?>");
        this.b = str;
    }

    public /* synthetic */ b(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, g gVar) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? "" : str8, (i2 & 512) == 0 ? str9 : "");
    }
}
