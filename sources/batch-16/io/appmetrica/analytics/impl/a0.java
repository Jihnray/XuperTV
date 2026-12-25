package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 extends SafeRunnable {
    public final /* synthetic */ b0 a;
    public final /* synthetic */ Context b;

    public a0(b0 b0Var, Context context) {
        this.a = b0Var;
        this.b = context;
    }

    public final void runSafety() {
        b0 b0Var = this.a;
        Context context = this.b;
        b0Var.getClass();
        b0Var.a(context, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
    }
}
