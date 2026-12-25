package la;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    private long b;
    private long c;
    private String a = "";
    private String d = "";

    public final String a() {
        return this.d;
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.b;
    }

    public final void d(String str) {
        k.f(str, "<set-?>");
        this.d = str;
    }

    public final void e(long j) {
        this.c = j;
    }

    public final void f(String str) {
        k.f(str, "<set-?>");
        this.a = str;
    }

    public final void g(long j) {
        this.b = j;
    }

    public String toString() {
        return "SRT(node=" + this.a + ", startTime=" + this.b + ", endTime=" + this.c + ", content='" + this.d + "')";
    }
}
