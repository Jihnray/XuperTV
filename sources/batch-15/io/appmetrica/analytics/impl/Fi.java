package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Fi extends yh {
    public final Cf e;

    @Override // io.appmetrica.analytics.impl.yh
    public final void a(IAppMetricaService iAppMetricaService) {
        Bundle bundle = new Bundle();
        Cf cf = this.e;
        synchronized (cf) {
            bundle.putParcelable("PROCESS_CFG_OBJ", cf);
        }
        iAppMetricaService.resumeUserSession(bundle);
    }

    public Fi(p0 p0Var, al alVar, Cf cf) {
        super(p0Var, alVar);
        this.e = cf;
    }
}
