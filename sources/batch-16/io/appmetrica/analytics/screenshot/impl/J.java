package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class J {
    public final boolean a;
    public final W b;

    public J(boolean z, W w) {
        this.a = z;
        this.b = w;
    }

    public final W a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String toString() {
        return "RemoteScreenshotConfig(enabled=" + this.a + ", config=" + this.b + ')';
    }

    public J() {
        this(new S().a, new W());
    }
}
