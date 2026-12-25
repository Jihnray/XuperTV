package com.google.firebase.installations;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class f implements h {
    final v4.i<String> a;

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        return false;
    }

    public f(v4.i<String> iVar) {
        this.a = iVar;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(a6.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.a.e(dVar.d());
        return true;
    }
}
