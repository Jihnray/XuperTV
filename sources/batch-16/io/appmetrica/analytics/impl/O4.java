package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class O4 {
    public final C0245y5 a;
    public final Fc b;
    public final Fc c;

    public final List<G8> a() {
        return ud.j.h(new G8[]{this.a, this.b});
    }

    public final List<G8> b() {
        return ud.j.b(this.c);
    }

    public O4(M6 m6, Rg rg) {
        C0159ue c0159ue = new C0159ue(m6);
        this.a = new C0245y5(m6);
        this.b = new Fc(c0159ue, new N4(rg));
        this.c = new Fc(c0159ue, M4.a);
    }
}
