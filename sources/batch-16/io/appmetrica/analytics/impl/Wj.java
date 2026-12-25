package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Wj extends Y4 {
    public Wj(Context context, gm gmVar, R4 r4, C0044p4 c0044p4, ih ihVar, W4 w4, Q4 q4) {
        this(context, r4, new k0(), new TimePassedChecker(), new d5(context, r4, c0044p4, w4, gmVar, ihVar, C0026oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0026oa.k().l(), q4), c0044p4);
    }

    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.SELF_SDK;
    }

    public Wj(Context context, R4 r4, k0 k0Var, TimePassedChecker timePassedChecker, d5 d5Var, C0044p4 c0044p4) {
        super(context, r4, k0Var, timePassedChecker, d5Var, c0044p4);
    }
}
