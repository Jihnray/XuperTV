package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0288d implements T {
    public final ClientContext a;
    public final U b;
    public volatile C0294j c;
    public final td.f d = td.g.a(new C0285a(this));

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0297m c0297m) {
        this.c = c0297m != null ? c0297m.a : null;
    }

    public final String b() {
        return "AndroidApiScreenshotCaptor";
    }

    public static final Activity.ScreenCaptureCallback d(C0288d c0288d) {
        return (Activity.ScreenCaptureCallback) c0288d.d.getValue();
    }

    public C0288d(ClientContext clientContext, U u) {
        this.a = clientContext;
        this.b = u;
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        if (AndroidUtils.isApiAchieved(34)) {
            this.a.getActivityLifecycleRegistry().registerListener(new C0287c(this), new ActivityEvent[]{ActivityEvent.STARTED, ActivityEvent.STOPPED});
        }
    }
}
