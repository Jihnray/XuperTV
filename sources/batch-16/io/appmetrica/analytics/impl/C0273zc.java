package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0273zc extends J2 {
    public C0273zc(Context context, Cf cf, ReporterConfig reporterConfig, C0234xi c0234xi, N9 n9) {
        this(context, c0234xi, new Gh(cf, new CounterConfiguration(reporterConfig), new E8(new C0121sl(LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey), "Crash Environment")), reporterConfig.userProfileID), n9, c4.l().n(), new Sn(), new Fg(), new C0198w6(), new d0(), new Ke(n9));
    }

    public final String j() {
        return "[ManualReporter]";
    }

    public C0273zc(Context context, C0234xi c0234xi, Gh gh, N9 n9, C0109s6 c0109s6, Sn sn, Fg fg, C0198w6 c0198w6, d0 d0Var, Ke ke) {
        super(context, c0234xi, gh, n9, c0109s6, sn, fg, c0198w6, d0Var, ke);
        c4.l().getClass();
    }
}
