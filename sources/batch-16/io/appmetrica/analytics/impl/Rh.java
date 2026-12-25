package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Rh implements Provider {
    public final /* synthetic */ C0263z0 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ReporterConfig c;

    public Rh(C0263z0 c0263z0, Context context, ReporterConfig reporterConfig) {
        this.a = c0263z0;
        this.b = context;
        this.c = reporterConfig;
    }

    public final Object get() {
        C0263z0 c0263z0 = this.a;
        Context context = this.b;
        ReporterConfig reporterConfig = this.c;
        c0263z0.getClass();
        return C0241y0.a(context).f().c(reporterConfig);
    }
}
