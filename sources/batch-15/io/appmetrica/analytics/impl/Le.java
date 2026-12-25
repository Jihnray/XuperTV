package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Le implements vc, ActivationBarrierCallback {
    public final s9 a;
    public final uc b;
    public final uc c;

    @Override // io.appmetrica.analytics.impl.vc
    public final G8 a() {
        return this.c;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        this.b.a();
        ((l5) this.a.a()).e();
    }

    public Le(s9 s9Var, Rg rg, p4 p4Var, Xe xe) {
        this.a = s9Var;
        uc ucVar = new uc(rg, p4Var, xe);
        this.b = ucVar;
        this.c = ucVar;
        if (!ucVar.b()) {
            oa.k().a().subscribe(TimeUnit.SECONDS.toMillis(J7.a.longValue()), oa.k().w().d(), this);
        }
    }
}
