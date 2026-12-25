package com.google.android.gms.common.api.internal;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f extends b0 {
    private final l.b f;
    private final b g;

    final l.b t() {
        return this.f;
    }

    private final void v() {
        if (this.f.isEmpty()) {
            return;
        }
        this.g.c(this);
    }

    @Override // com.google.android.gms.common.api.internal.b0
    protected final void m(x3.b bVar, int i) {
        this.g.F(bVar, i);
    }

    @Override // com.google.android.gms.common.api.internal.b0
    protected final void n() {
        this.g.a();
    }

    f(z3.e eVar, b bVar, x3.i iVar) {
        super(eVar, iVar);
        this.f = new l.b();
        this.g = bVar;
        this.a.a1("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, b bVar, z3.b bVar2) {
        z3.e eVarC = LifecycleCallback.c(activity);
        f fVar = (f) eVarC.e3("ConnectionlessLifecycleHelper", f.class);
        if (fVar == null) {
            fVar = new f(eVarC, bVar, x3.i.m());
        }
        a4.n.j(bVar2, "ApiKey cannot be null");
        fVar.f.add(bVar2);
        bVar.c(fVar);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.b0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.b0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.g.d(this);
    }
}
