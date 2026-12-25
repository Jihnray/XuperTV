package io.appmetrica.analytics.impl;

import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class O0 implements Runnable {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ C0147u1 b;

    public O0(C0147u1 c0147u1, Intent intent) {
        this.b = c0147u1;
        this.a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0269z7 c0269z7 = this.b.d().b;
        Intent intent = this.a;
        c0269z7.getClass();
        if (intent != null) {
            c0269z7.a(intent.getDataString(), false);
        }
    }
}
