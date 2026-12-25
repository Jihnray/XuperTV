package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class B0 implements xc {
    public final /* synthetic */ C0 a;
    public final /* synthetic */ AppMetricaConfig b;
    public final /* synthetic */ PublicLogger c;

    public B0(C0 c0, AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        this.a = c0;
        this.b = appMetricaConfig;
        this.c = publicLogger;
    }

    @Override // io.appmetrica.analytics.impl.xc
    public final ic a() {
        C0 c0 = this.a;
        ki kiVar = c0.g;
        AppMetricaConfig appMetricaConfig = this.b;
        PublicLogger publicLogger = this.c;
        E7 e7 = c0.i;
        return kiVar.c(appMetricaConfig, publicLogger, new l0(e7.j, e7.h));
    }
}
