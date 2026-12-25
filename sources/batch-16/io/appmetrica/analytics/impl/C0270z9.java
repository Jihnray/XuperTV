package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0270z9 implements ExecutorProvider {
    public final lk a;
    public final IHandlerExecutor b;

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getDefaultExecutor() {
        return this.a.a();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final InterruptionSafeThread getInterruptionThread(String str, String str2, Runnable runnable) {
        return new InterruptionSafeThread(runnable, (str + '-' + str2) + "-" + Ad.a.incrementAndGet());
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getModuleExecutor() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final Executor getReportRunnableExecutor() {
        return this.a.d();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getSupportIOExecutor() {
        lk lkVar = this.a;
        if (lkVar.f == null) {
            synchronized (lkVar) {
                if (lkVar.f == null) {
                    lkVar.a.getClass();
                    db dbVarA = A9.a("IAA-SIO");
                    lkVar.f = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return lkVar.f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final Executor getUiExecutor() {
        lk lkVar = this.a;
        if (lkVar.h == null) {
            synchronized (lkVar) {
                if (lkVar.h == null) {
                    lkVar.a.getClass();
                    lkVar.h = new jk(new Handler(Looper.getMainLooper()));
                }
            }
        }
        return lkVar.h;
    }

    public C0270z9() {
        lk lkVarW = C0026oa.k().w();
        this.a = lkVarW;
        this.b = lkVarW.b();
    }
}
