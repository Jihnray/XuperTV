package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0296l {
    public final boolean a;
    public final C0297m b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.k.a(C0296l.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.screenshot.impl.config.client.model.ClientSideRemoteScreenshotConfig");
        }
        C0296l c0296l = (C0296l) obj;
        return this.a == c0296l.a && kotlin.jvm.internal.k.a(this.b, c0296l.b);
    }

    public final int hashCode() {
        int iA = qd.a.a(this.a) * 31;
        C0297m c0297m = this.b;
        return iA + (c0297m != null ? c0297m.hashCode() : 0);
    }

    public final String toString() {
        return "ClientSideRemoteScreenshotConfig(enabled=" + this.a + ", config=" + this.b + ')';
    }

    public C0296l(boolean z, C0297m c0297m) {
        this.a = z;
        this.b = c0297m;
    }
}
