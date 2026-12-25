package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g2 {
    public static final boolean a(Throwable th) {
        return true;
    }

    public final Ga a(Context context, AppMetricaConfig appMetricaConfig, Ua ua) {
        return new Ch(new gc(ua, appMetricaConfig), new j6() { // from class: io.appmetrica.analytics.impl.kq
            @Override // io.appmetrica.analytics.impl.j6
            public final boolean a(Throwable th) {
                return g2.a(th);
            }
        }, appMetricaConfig.crashTransformer, new N9(context));
    }
}
