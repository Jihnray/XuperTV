package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k implements Runnable {
    final /* synthetic */ l a;

    k(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.a.a;
        mVar.b.b(mVar.b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
