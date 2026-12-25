package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractC0024f implements InterfaceC0028g4 {
    public final Context a;
    public final Cg b;

    @Override // io.appmetrica.analytics.impl.InterfaceC0028g4
    public final void a(Q5 q5, q4 q4Var) {
        b(q5, q4Var);
    }

    public final Cg b() {
        return this.b;
    }

    public abstract void b(Q5 q5, q4 q4Var);

    @Override // io.appmetrica.analytics.impl.InterfaceC0028g4
    public final void a() {
        this.b.b(this);
        oa.I.m().a(this);
    }

    public final Context c() {
        return this.a;
    }

    public AbstractC0024f(Context context, Cg cg) {
        this.a = context.getApplicationContext();
        this.b = cg;
        cg.a(this);
        oa.k().n().b(this);
    }
}
