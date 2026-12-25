package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k0 {
    public final h0 a;
    public final l0 b;
    public final i0 c;

    public k0(h0 h0Var, l0 l0Var, i0 i0Var) {
        this.a = h0Var;
        this.b = l0Var;
        this.c = i0Var;
    }

    public final h0 a() {
        return this.a;
    }

    public final i0 b() {
        return this.c;
    }

    public final l0 c() {
        return this.b;
    }

    public final String toString() {
        return "ServiceSideScreenshotConfig(apiCaptorConfig=" + this.a + ", serviceCaptorConfig=" + this.b + ", contentObserverCaptorConfig=" + this.c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k0(W w) {
        C0289e c0289eA = w.a();
        h0 h0Var = c0289eA != null ? new h0(c0289eA) : null;
        a0 a0VarC = w.c();
        l0 l0Var = a0VarC != null ? new l0(a0VarC) : null;
        C0300p c0300pB = w.b();
        this(h0Var, l0Var, c0300pB != null ? new i0(c0300pB) : null);
    }
}
