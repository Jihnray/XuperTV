package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mj implements h4 {
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final ij a(Context context, e5 e5Var, Q3 q3, C0066q4 c0066q4) {
        Cg cg;
        R4 r4 = new R4(q3.b, q3.a);
        synchronized (e5Var) {
            cg = (Cg) e5Var.a.get(r4.toString());
        }
        return new ij(cg);
    }
}
