package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zm extends AbstractC0150u4 {
    public final Mn g;

    public Zm(String str, String str2, Mn mn, to toVar, K2 k2) {
        super(0, str, str2, toVar, k2);
        this.g = mn;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0150u4
    public final void a(go goVar) {
        String str = (String) this.g.a((String) this.f);
        goVar.d.a = str == null ? new byte[0] : str.getBytes();
    }

    public final Mn h() {
        return this.g;
    }
}
