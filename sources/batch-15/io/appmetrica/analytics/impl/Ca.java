package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Ca {
    f4 a();

    void a(AppMetricaConfig appMetricaConfig, Ua ua);

    Handler b();

    T1 c();

    lb d();

    ICommonExecutor getDefaultExecutor();
}
