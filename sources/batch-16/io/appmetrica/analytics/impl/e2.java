package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e2 {
    public final hc a;
    public final ICommonExecutor b;
    public final long c;
    public boolean d = true;
    public final Runnable e = new Runnable() { // from class: io.appmetrica.analytics.impl.jq
        @Override // java.lang.Runnable
        public final void run() {
            e2.a(this.a);
        }
    };

    public static final void a(e2 e2Var) {
        ic icVar = e2Var.a.a;
        C0234xi c0234xi = ((J2) icVar).h;
        c0234xi.c.a(((I3) ((J2) icVar).b).a);
    }

    public e2(hc hcVar, IHandlerExecutor iHandlerExecutor, long j) {
        this.a = hcVar;
        this.b = iHandlerExecutor;
        this.c = j;
    }
}
