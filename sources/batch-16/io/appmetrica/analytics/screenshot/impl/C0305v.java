package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0305v implements T {
    public final ClientContext a;
    public final U b;
    public volatile C0295k c;
    public final Z d;

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0297m c0297m) {
        this.c = c0297m != null ? c0297m.c : null;
        this.d.c = this.c;
    }

    public final String b() {
        return "ContentObserverScreenshotCaptor";
    }

    public C0305v(ClientContext clientContext, U u) {
        this.a = clientContext;
        this.b = u;
        this.d = new Z(clientContext, new C0302s(this));
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        this.a.getActivityLifecycleRegistry().registerListener(new C0304u(this), new ActivityEvent[]{ActivityEvent.RESUMED, ActivityEvent.PAUSED});
    }
}
