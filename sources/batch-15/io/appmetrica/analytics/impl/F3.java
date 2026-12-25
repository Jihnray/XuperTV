package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class F3 extends SimpleThreadSafeToggle {
    public final af a;

    public F3(af afVar) {
        super(afVar.e(), "[ClientApiTrackingStatusToggle]");
        this.a = afVar;
    }

    public final void a(boolean z) {
        updateState(z);
        this.a.f(z);
    }
}
