package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k0 {
    public final HashMap a = new HashMap();

    public final synchronized j0 a(R4 r4, PublicLogger publicLogger, Xe xe) {
        j0 j0Var;
        j0Var = (j0) this.a.get(r4.toString());
        if (j0Var == null) {
            i0 i0VarD = xe.d();
            j0Var = new j0(i0VarD.a, i0VarD.b, new C0121sl(publicLogger, "[App Environment]"));
            this.a.put(r4.toString(), j0Var);
        }
        return j0Var;
    }

    public final synchronized void a(i0 i0Var, Xe xe) {
        xe.a(i0Var).b();
    }
}
