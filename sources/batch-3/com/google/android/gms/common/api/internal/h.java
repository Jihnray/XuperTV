package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h implements a.InterfaceC0004a {
    final /* synthetic */ b a;

    h(b bVar) {
        this.a = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.a.InterfaceC0004a
    public final void a(boolean z) {
        b bVar = this.a;
        bVar.p.sendMessage(bVar.p.obtainMessage(1, Boolean.valueOf(z)));
    }
}
