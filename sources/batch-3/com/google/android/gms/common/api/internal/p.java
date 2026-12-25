package com.google.android.gms.common.api.internal;

import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p implements a4.c.c, z3.y {
    private final y3.a.f a;
    private final z3.b b;
    private a4.i c = null;
    private Set d = null;
    private boolean e = false;
    final /* synthetic */ b f;

    public p(b bVar, y3.a.f fVar, z3.b bVar2) {
        this.f = bVar;
        this.a = fVar;
        this.b = bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        a4.i iVar;
        if (!this.e || (iVar = this.c) == null) {
            return;
        }
        this.a.d(iVar, this.d);
    }

    @Override // z3.y
    public final void a(x3.b bVar) {
        m mVar = (m) this.f.l.get(this.b);
        if (mVar != null) {
            mVar.I(bVar);
        }
    }

    @Override // z3.y
    public final void b(a4.i iVar, Set set) {
        if (iVar == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            a(new x3.b(4));
        } else {
            this.c = iVar;
            this.d = set;
            h();
        }
    }

    public final void c(x3.b bVar) {
        this.f.p.post(new o(this, bVar));
    }
}
