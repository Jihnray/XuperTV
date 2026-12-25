package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class li implements Ta {
    @Override // io.appmetrica.analytics.impl.Ta
    public final Ta a() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final Ja b(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, l0 l0Var) {
        return new C0251yc();
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final void a(ReporterConfig reporterConfig) {
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final Sa b(ReporterConfig reporterConfig) {
        return new ii();
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final Ja a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, l0 l0Var) {
        return new C0251yc();
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final Va a(AppMetricaConfig appMetricaConfig) {
        return new ii();
    }
}
