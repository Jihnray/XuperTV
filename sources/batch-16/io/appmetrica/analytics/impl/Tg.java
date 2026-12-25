package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Tg implements e6 {
    public final Context a;
    public final b4 b;
    public final IHandlerExecutor c = C0026oa.k().w().d();

    public final void a(Q5 q5, Bundle bundle) {
        if (q5.m()) {
            return;
        }
        this.c.execute(new mh(this.a, q5, bundle, this.b));
    }

    public Tg(Context context, b4 b4Var) {
        this.a = context;
        this.b = b4Var;
    }

    public final void a(Q3 q3, Q5 q5, C0066q4 c0066q4) {
        this.b.a(q3, c0066q4).a(q5, c0066q4);
        this.b.a(q3.b, q3.c, q3.d);
    }
}
