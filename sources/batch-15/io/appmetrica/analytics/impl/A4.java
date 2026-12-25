package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class A4 {
    public final Gb a;

    public A4() {
        this(oa.k().l());
    }

    public static F4 a(y4 y4Var) {
        return new F4(new D4(y4Var), y4Var);
    }

    public A4(Gb gb2) {
        this.a = gb2;
    }

    public final mn a(y4 y4Var, Bm bm) {
        mn mnVar = new mn(y4Var, new Jg(bm));
        Gb gb2 = this.a;
        synchronized (gb2) {
            gb2.c.add(mnVar);
        }
        return mnVar;
    }
}
