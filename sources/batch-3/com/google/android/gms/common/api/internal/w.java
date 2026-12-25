package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w extends t {
    public final z3.f c;

    public w(z3.f fVar, v4.i iVar) {
        super(4, iVar);
        this.c = fVar;
    }

    @Override // com.google.android.gms.common.api.internal.x
    public final /* bridge */ /* synthetic */ void d(e eVar, boolean z) {
    }

    @Override // z3.r
    public final boolean f(m mVar) {
        if (((z3.v) mVar.x().get(this.c)) == null) {
            return false;
        }
        throw null;
    }

    @Override // z3.r
    public final x3.d[] g(m mVar) {
        if (((z3.v) mVar.x().get(this.c)) == null) {
            return null;
        }
        throw null;
    }

    @Override // com.google.android.gms.common.api.internal.t
    public final void h(m mVar) {
        if (((z3.v) mVar.x().remove(this.c)) == null) {
            this.b.e(Boolean.FALSE);
        } else {
            mVar.v();
            throw null;
        }
    }
}
