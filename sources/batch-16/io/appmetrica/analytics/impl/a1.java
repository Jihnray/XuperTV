package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkParametersListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a1 implements Runnable {
    public final /* synthetic */ DeferredDeeplinkParametersListener a;
    public final /* synthetic */ C0147u1 b;

    public a1(C0147u1 c0147u1, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.b = c0147u1;
        this.a = deferredDeeplinkParametersListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.getClass();
        C0241y0 c0241y0 = C0241y0.e;
        c0241y0.f().a(this.a);
    }
}
