package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.IAppMetricaService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Qg extends yh {
    public final C0209wh e;

    public final void a(Throwable th) {
    }

    public final void a(IAppMetricaService iAppMetricaService) {
        C0209wh c0209wh = this.e;
        iAppMetricaService.reportData(c0209wh.c, c0209wh.a.d(c0209wh.e.c()));
    }

    public Qg(C0040p0 c0040p0, al alVar, C0209wh c0209wh) {
        super(c0040p0, alVar);
        this.e = c0209wh;
    }
}
