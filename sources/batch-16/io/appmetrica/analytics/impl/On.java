package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class On extends yh {
    public final int e;
    public final Bundle f;

    public final void a(IAppMetricaService iAppMetricaService) {
        iAppMetricaService.reportData(this.e, this.f);
    }

    public On(C0040p0 c0040p0, al alVar, int i, Bundle bundle) {
        super(c0040p0, alVar);
        this.e = i;
        this.f = bundle;
    }
}
