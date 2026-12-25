package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Dh implements InterfaceC0029h4 {
    public final Z4 a;

    @Override // io.appmetrica.analytics.impl.InterfaceC0029h4
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Bg a(Context context, e5 e5Var, Q3 q3, q4 q4Var) {
        Cg cg;
        R4 r4 = new R4(q3.b, q3.a);
        Dg dg = new Dg(this.a);
        synchronized (e5Var) {
            cg = (Cg) e5Var.a(r4, q4Var, dg, e5Var.a);
        }
        return new Bg(context, cg);
    }

    public Dh(Z4 z4) {
        this.a = z4;
    }
}
