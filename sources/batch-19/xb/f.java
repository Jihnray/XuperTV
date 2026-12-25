package xb;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    private int a;
    private String b;
    private String c;
    private float d;
    private long e;
    private long f;

    public f() {
        this(0, null, null, 0.0f, 0L, 0L, 63, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && k.a(this.b, fVar.b) && k.a(this.c, fVar.c) && Float.compare(this.d, fVar.d) == 0 && this.e == fVar.e && this.f == fVar.f;
    }

    public int hashCode() {
        return (((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Float.floatToIntBits(this.d)) * 31) + p0.a.a(this.e)) * 31) + p0.a.a(this.f);
    }

    public String toString() {
        return "VideoTrackInfo(id=" + this.a + ", codec=" + this.b + ", decoder=" + this.c + ", frame_rate=" + this.d + ", buffer_time=" + this.e + ", buffer_length=" + this.f + ')';
    }

    public f(int i, String str, String str2, float f, long j, long j2) {
        k.f(str, "codec");
        k.f(str2, "decoder");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = f;
        this.e = j;
        this.f = j2;
    }

    public final String a() {
        return this.c;
    }

    public final void b(long j) {
        this.f = j;
    }

    public final void c(long j) {
        this.e = j;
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
        this.d = f;
    }

    public final void g(int i) {
        this.a = i;
    }

    public /* synthetic */ f(int i, String str, String str2, float f, long j, long j2, int i2, g gVar) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) == 0 ? str2 : "", (i2 & 8) != 0 ? 0.0f : f, (i2 & 16) != 0 ? 0L : j, (i2 & 32) == 0 ? j2 : 0L);
    }
}
