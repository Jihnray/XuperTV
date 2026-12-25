package com.google.android.gms.common.api.internal;

import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class o implements Runnable {
    final /* synthetic */ x3.b a;
    final /* synthetic */ p b;

    o(p pVar, x3.b bVar) {
        this.b = pVar;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.b;
        m mVar = (m) pVar.f.l.get(pVar.b);
        if (mVar == null) {
            return;
        }
        if (!this.a.l()) {
            mVar.H(this.a, null);
            return;
        }
        this.b.e = true;
        if (this.b.a.n()) {
            this.b.h();
            return;
        }
        try {
            p pVar2 = this.b;
            pVar2.a.d(null, pVar2.a.a());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            this.b.a.b("Failed to get service from broker.");
            mVar.H(new x3.b(10), null);
        }
    }
}
