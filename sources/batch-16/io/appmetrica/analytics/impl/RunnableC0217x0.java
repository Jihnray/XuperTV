package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RunnableC0217x0 implements Runnable {
    public final /* synthetic */ C0241y0 a;

    public RunnableC0217x0(C0241y0 c0241y0) {
        this.a = c0241y0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c4.l().c.a().executeDelayed(new RunnableC0194w1(this.a.a), TimeUnit.SECONDS.toMillis(5L));
    }
}
