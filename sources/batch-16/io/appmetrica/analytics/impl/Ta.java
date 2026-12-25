package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Ta extends Ua {
    Ja a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, l0 l0Var);

    /* synthetic */ Ta a();

    Va a(AppMetricaConfig appMetricaConfig);

    void a(ReporterConfig reporterConfig);

    Ja b(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, l0 l0Var);

    Sa b(ReporterConfig reporterConfig);
}
