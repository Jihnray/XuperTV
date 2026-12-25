package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Fj implements Ra {
    public final /* synthetic */ Uj a;

    public Fj(Uj uj) {
        this.a = uj;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        Tj tjA = ((fd) this.a).a();
        if (tjA != null) {
            sa.reportEvent(tjA.a, tjA.b);
        }
    }
}
