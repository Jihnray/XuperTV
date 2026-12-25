package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gc extends Xn {
    public final AppMetricaConfig b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(Ua ua, AppMetricaConfig appMetricaConfig) {
        super(ua);
        String str = appMetricaConfig.apiKey;
        this.b = appMetricaConfig;
    }

    public final Va a() {
        return this.a.a().a(this.b);
    }
}
