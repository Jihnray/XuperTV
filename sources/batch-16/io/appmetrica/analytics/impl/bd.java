package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bd implements ModuleServiceLifecycleController {
    public final K1 a;

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController
    public final void registerObserver(final ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        this.a.b(new J1() { // from class: io.appmetrica.analytics.impl.eq
            public final void a(Intent intent) {
                bd.a(moduleServiceLifecycleObserver, intent);
            }
        });
        this.a.a(new J1() { // from class: io.appmetrica.analytics.impl.fq
            public final void a(Intent intent) {
                bd.b(moduleServiceLifecycleObserver, intent);
            }
        });
    }

    public bd(K1 k1) {
        this.a = k1;
    }

    public static final void a(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onFirstClientConnected();
    }

    public static final void b(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onAllClientsDisconnected();
    }
}
