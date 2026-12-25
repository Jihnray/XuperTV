package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bc implements h4 {
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final C0174v4 a(Context context, e5 e5Var, Q3 q3, C0066q4 c0066q4) {
        y4 y4Var;
        w4 w4Var = new w4(q3.b);
        z4 z4Var = new z4();
        synchronized (e5Var) {
            y4Var = (y4) e5Var.a(w4Var, c0066q4, z4Var, e5Var.b);
        }
        return new C0174v4(context, y4Var, c0066q4);
    }
}
