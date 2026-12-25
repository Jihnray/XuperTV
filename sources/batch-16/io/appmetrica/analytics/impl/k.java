package io.appmetrica.analytics.impl;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ m b;

    public k(m mVar, Activity activity) {
        this.b = mVar;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a(this.a);
    }
}
