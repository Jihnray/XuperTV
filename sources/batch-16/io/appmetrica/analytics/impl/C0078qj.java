package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0078qj implements Ra {
    public final /* synthetic */ String a;
    public final /* synthetic */ Throwable b;

    public C0078qj(String str, Throwable th) {
        this.a = str;
        this.b = th;
    }

    public final void a(Sa sa) {
        sa.reportError(this.a, this.b);
    }
}
