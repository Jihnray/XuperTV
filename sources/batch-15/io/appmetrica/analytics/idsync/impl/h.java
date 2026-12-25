package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h {
    public final ServiceContext a;
    public final IHandlerExecutor c;
    public final p d;
    public volatile IdSyncConfig e;
    public volatile boolean f;
    public final long b = TimeUnit.MINUTES.toMillis(1L);
    public final f g = new f(this);

    public final synchronized void b(IdSyncConfig idSyncConfig) {
        if (!kotlin.jvm.internal.k.a(this.e, idSyncConfig)) {
            this.e = idSyncConfig;
            if (a(idSyncConfig) && !this.f) {
                this.a.getActivationBarrier().subscribe(idSyncConfig.getLaunchDelay(), this.c, new g(this));
                this.f = true;
            } else if (!a(idSyncConfig) && this.f) {
                this.f = false;
                IHandlerExecutor iHandlerExecutor = this.c;
                f fVar = this.g;
                if (fVar == null) {
                    kotlin.jvm.internal.k.u("syncRunnable");
                    fVar = null;
                }
                iHandlerExecutor.remove(fVar);
            }
        }
    }

    public h(ServiceContext serviceContext) {
        this.a = serviceContext;
        this.c = serviceContext.getExecutorProvider().getModuleExecutor();
        this.d = new p(serviceContext, new B(serviceContext.getServiceStorageProvider().modulePreferences("id-sync")));
    }

    public static boolean a(IdSyncConfig idSyncConfig) {
        idSyncConfig.getEnabled();
        if (idSyncConfig.getEnabled() && (!idSyncConfig.getRequests().isEmpty())) {
            return true;
        }
        return false;
    }
}
