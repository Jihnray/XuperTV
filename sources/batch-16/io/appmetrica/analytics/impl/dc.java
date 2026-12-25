package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dc {
    public final Rg a;
    public final InterfaceC0111s9 b;
    public final C0044p4 c;
    public final Xe d;
    public final O4 e;
    public final C0204wc f = new C0204wc();
    public final td.f g = td.g.a(new cc(this));

    public final List<G8> a() {
        return this.e.a();
    }

    public final List<G8> b() {
        return ud.j.J(ud.j.b(this.e.c), ud.j.b((G8) this.g.getValue()));
    }

    public dc(M6 m6, Rg rg, InterfaceC0111s9 interfaceC0111s9, C0044p4 c0044p4, Xe xe) {
        this.a = rg;
        this.b = interfaceC0111s9;
        this.c = c0044p4;
        this.d = xe;
        this.e = new O4(m6, rg);
    }
}
