package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mc implements h4 {
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final C0003nc a(Context context, e5 e5Var, Q3 q3, C0066q4 c0066q4) {
        Cg cg;
        C0027oc c0027oc = new C0027oc(q3.b, q3.a);
        Dg dg = new Dg(new C0094rc());
        synchronized (e5Var) {
            cg = (Cg) e5Var.a(c0027oc, c0066q4, dg, e5Var.a);
        }
        return new C0003nc(context, cg);
    }
}
