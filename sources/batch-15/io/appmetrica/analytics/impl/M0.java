package io.appmetrica.analytics.impl;

import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class M0 implements Runnable {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ u1 b;

    public M0(u1 u1Var, Intent intent) {
        this.b = u1Var;
        this.a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z7 z7Var = this.b.d().b;
        Intent intent = this.a;
        z7Var.getClass();
        if (intent != null) {
            z7Var.a(intent.getDataString(), false);
        }
    }
}
