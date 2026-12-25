package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Vh implements Runnable {
    public final /* synthetic */ ReporterConfig a;
    public final /* synthetic */ hi b;

    public Vh(hi hiVar, ReporterConfig reporterConfig) {
        this.b = hiVar;
        this.a = reporterConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        ReporterConfig reporterConfig = this.a;
        C0263z0 c0263z0 = hiVar.a;
        Context context = hiVar.d;
        c0263z0.getClass();
        C0241y0.a(context).f().a(reporterConfig);
    }
}
