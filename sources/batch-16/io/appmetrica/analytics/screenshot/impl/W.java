package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class W {
    public final C0289e a;
    public final a0 b;
    public final C0300p c;

    public W(C0289e c0289e, a0 a0Var, C0300p c0300p) {
        this.a = c0289e;
        this.b = a0Var;
        this.c = c0300p;
    }

    public final C0289e a() {
        return this.a;
    }

    public final C0300p b() {
        return this.c;
    }

    public final a0 c() {
        return this.b;
    }

    public final String toString() {
        return "ScreenshotConfig(apiCaptorConfig=" + this.a + ", serviceCaptorConfig=" + this.b + ", contentObserverCaptorConfig=" + this.c + ')';
    }

    public W() {
        this(new C0289e(), new a0(), new C0300p());
    }
}
