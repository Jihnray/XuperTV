package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Qm {
    public final HashMap a;

    public static Rm a(Class cls) {
        return (Rm) Pm.a.a.get(cls);
    }

    public Qm() {
        HashMap map = new HashMap();
        this.a = map;
        Km km = new Km();
        Lm lm = new Lm();
        Mm mm = new Mm();
        Nm nm = new Nm();
        map.put(km.class, km);
        map.put(U1.class, lm);
        map.put(ef.class, mm);
        map.put(C0125t3.class, nm);
    }
}
