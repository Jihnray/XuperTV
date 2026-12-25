package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0297m {
    public final C0294j a;
    public final C0298n b;
    public final C0295k c;

    public C0297m(C0294j c0294j, C0298n c0298n, C0295k c0295k) {
        this.a = c0294j;
        this.b = c0298n;
        this.c = c0295k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.k.a(C0297m.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.screenshot.impl.config.client.model.ClientSideScreenshotConfig");
        }
        C0297m c0297m = (C0297m) obj;
        return kotlin.jvm.internal.k.a(this.a, c0297m.a) && kotlin.jvm.internal.k.a(this.b, c0297m.b) && kotlin.jvm.internal.k.a(this.c, c0297m.c);
    }

    public final int hashCode() {
        C0294j c0294j = this.a;
        int iHashCode = (c0294j != null ? c0294j.hashCode() : 0) * 31;
        C0298n c0298n = this.b;
        int iHashCode2 = (iHashCode + (c0298n != null ? c0298n.hashCode() : 0)) * 31;
        C0295k c0295k = this.c;
        return iHashCode2 + (c0295k != null ? c0295k.hashCode() : 0);
    }

    public final String toString() {
        return "ClientSideScreenshotConfig(apiCaptorConfig=" + this.a + ", serviceCaptorConfig=" + this.b + ", contentObserverCaptorConfig=" + this.c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0297m(F f) {
        C0309z c0309zA = f.a();
        C0294j c0294j = c0309zA != null ? new C0294j(c0309zA) : null;
        H hC = f.c();
        C0298n c0298n = hC != null ? new C0298n(hC) : null;
        B b = f.b();
        this(c0294j, c0298n, b != null ? new C0295k(b) : null);
    }
}
