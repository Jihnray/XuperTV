package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n6 {
    public final C0234xi a;
    public final Gh b;

    public final Gh a() {
        return this.b;
    }

    public n6(Cf cf, E8 e8, C0234xi c0234xi, AppMetricaConfig appMetricaConfig) {
        this.a = c0234xi;
        this.b = new Gh(cf, new CounterConfiguration(appMetricaConfig, CounterConfigurationReporterType.CRASH), e8, appMetricaConfig.userProfileID);
    }
}
