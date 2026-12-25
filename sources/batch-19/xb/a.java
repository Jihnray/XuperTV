package xb;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private int a;
    private String b;
    private String c;
    private String d;
    private float e;
    private long f;
    private long g;

    public a() {
        this(0, null, null, null, 0.0f, 0L, 0L, 127, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && k.a(this.b, aVar.b) && k.a(this.c, aVar.c) && k.a(this.d, aVar.d) && Float.compare(this.e, aVar.e) == 0 && this.f == aVar.f && this.g == aVar.g;
    }

    public int hashCode() {
        return (((((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + Float.floatToIntBits(this.e)) * 31) + p0.a.a(this.f)) * 31) + p0.a.a(this.g);
    }

    public String toString() {
        return "AudioTrackInfo(id=" + this.a + ", codec=" + this.b + ", decoder=" + this.c + ", lang=" + this.d + ", delay=" + this.e + ", bufferTime=" + this.f + ", bufferLength=" + this.g + ')';
    }

    public a(int i, String str, String str2, String str3, float f, long j, long j2) {
        k.f(str, "codec");
        k.f(str2, "decoder");
        k.f(str3, "lang");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = f;
        this.f = j;
        this.g = j2;
    }

    public final int a() {
        return this.a;
    }

    public final void b(long j) {
        this.g = j;
    }

    public final void c(long j) {
        this.f = j;
    }

    public final void d(String str) {
        k.f(str, "<set-?>");
        this.b = str;
    }

    public final void e(String str) {
        k.f(str, "<set-?>");
        this.c = str;
    }

    public final void f(float f) {
        this.e = f;
    }

    public final void g(int i) {
        this.a = i;
    }

    public final void h(String str) {
        k.f(str, "<set-?>");
        this.d = str;
    }

    public /* synthetic */ a(int i, String str, String str2, String str3, float f, long j, long j2, int i2, g gVar) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) == 0 ? str3 : "", (i2 & 16) != 0 ? 0.0f : f, (i2 & 32) != 0 ? 0L : j, (i2 & 64) == 0 ? j2 : 0L);
    }
}
