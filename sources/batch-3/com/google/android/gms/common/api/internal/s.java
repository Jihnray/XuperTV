package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s extends c {
    final /* synthetic */ c.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(c.a aVar, x3.d[] dVarArr, boolean z, int i) {
        super(dVarArr, z, i);
        this.d = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.c
    protected final void b(y3.a.b bVar, v4.i iVar) {
        this.d.a.accept(bVar, iVar);
    }
}
