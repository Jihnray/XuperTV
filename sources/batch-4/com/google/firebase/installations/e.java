package com.google.firebase.installations;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e implements h {
    private final i a;
    private final v4.i<g> b;

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        this.b.d(exc);
        return true;
    }

    public e(i iVar, v4.i<g> iVar2) {
        this.a = iVar;
        this.b = iVar2;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(a6.d dVar) {
        if (dVar.k() && !this.a.f(dVar)) {
            this.b.c(g.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
            return true;
        }
        return false;
    }
}
