package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 {
    public final boolean a;
    public final long b;

    public a0(boolean z, long j) {
        this.a = z;
        this.b = j;
    }

    public final long a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String toString() {
        return "ServiceCaptorConfig(enabled=" + this.a + ", delaySeconds=" + this.b + ')';
    }

    public a0() {
        this(new P().a, new P().b);
    }
}
