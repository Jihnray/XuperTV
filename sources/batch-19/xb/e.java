package xb;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    private int a;
    private String b;
    private String c;
    private float d;

    public e() {
        this(0, null, null, 0.0f, 15, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && k.a(this.b, eVar.b) && k.a(this.c, eVar.c) && Float.compare(this.d, eVar.d) == 0;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Float.floatToIntBits(this.d);
    }

    public String toString() {
        return "SubTitleTrackInfo(id=" + this.a + ", codec=" + this.b + ", lang=" + this.c + ", delay=" + this.d + ')';
    }

    public e(int i, String str, String str2, float f) {
        k.f(str, "codec");
        k.f(str2, "lang");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = f;
    }

    public final void a(String str) {
        k.f(str, "<set-?>");
        this.b = str;
    }

    public final void b(int i) {
        this.a = i;
    }

    public final void c(String str) {
        k.f(str, "<set-?>");
        this.c = str;
    }

    public /* synthetic */ e(int i, String str, String str2, float f, int i2, g gVar) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 0.0f : f);
    }
}
