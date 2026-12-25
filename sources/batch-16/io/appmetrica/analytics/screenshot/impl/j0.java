package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j0 {
    public final boolean a;
    public final k0 b;

    public j0(boolean z, k0 k0Var) {
        this.a = z;
        this.b = k0Var;
    }

    public final k0 a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String toString() {
        return "ServiceSideRemoteScreenshotConfig(enabled=" + this.a + ", config=" + this.b + ')';
    }

    public j0() {
        this(new J());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(J j) {
        boolean zB = j.b();
        W wA = j.a();
        this(zB, wA != null ? new k0(wA) : null);
    }
}
