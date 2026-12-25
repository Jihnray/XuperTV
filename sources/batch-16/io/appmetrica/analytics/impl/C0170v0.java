package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0170v0 implements Ca {
    public final Handler a;
    public final IHandlerExecutor b;
    public final f4 c;

    public final void a(AppMetricaConfig appMetricaConfig, Ua ua) {
    }

    public final f4 a() {
        return this.c;
    }

    public final Handler b() {
        return this.a;
    }

    public final T1 c() {
        return new T1();
    }

    public final lb d() {
        return new lb();
    }

    public final ICommonExecutor getDefaultExecutor() {
        return this.b;
    }

    public C0170v0() {
        IHandlerExecutor iHandlerExecutorA = c4.l().g().a();
        this.b = iHandlerExecutorA;
        this.a = iHandlerExecutorA.getHandler();
        this.c = new f4();
    }
}
