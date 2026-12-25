package io.appmetrica.analytics.screenshot.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g0 implements T {
    public final ClientContext a;
    public final U b;
    public final Handler c;
    public volatile boolean d;
    public volatile C0298n e;
    public final d0 f = new d0(this);

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0297m c0297m) {
        this.e = c0297m != null ? c0297m.b : null;
    }

    public final String b() {
        return "ServiceScreenshotCaptor";
    }

    public g0(ClientContext clientContext, U u) {
        this.a = clientContext;
        this.b = u;
        this.c = clientContext.getClientExecutorProvider().getDefaultExecutor().getHandler();
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        this.a.getActivityLifecycleRegistry().registerListener(new f0(this), new ActivityEvent[]{ActivityEvent.RESUMED, ActivityEvent.PAUSED});
    }
}
