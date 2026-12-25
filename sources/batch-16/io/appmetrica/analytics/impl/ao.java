package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ao extends B4 {
    public final F6 b;

    public final boolean a(Q5 q5, C0174v4 c0174v4) {
        C0044p4 c0044p4 = c0174v4.b.d.a;
        this.b.a(c0044p4.i);
        Lb lbM = C0026oa.I.m();
        if (Boolean.TRUE.equals(c0044p4.b)) {
            lbM.a(true);
        } else {
            if (Boolean.FALSE.equals(c0044p4.b)) {
                lbM.a(false);
            }
        }
        lbM.a(c0044p4.c);
        Boolean bool = c0044p4.n;
        C0026oa.I.c().b(bool != null ? bool.booleanValue() : true);
        return false;
    }

    public ao(y4 y4Var, F6 f6) {
        super(y4Var);
        this.b = f6;
    }
}
