package io.appmetrica.analytics.modulesapi.internal.client;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleRegistry;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueContext;
import io.appmetrica.analytics.modulesapi.internal.common.InternalClientModuleFacade;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface ClientContext {
    ActivityLifecycleRegistry getActivityLifecycleRegistry();

    ModuleClientActivator getClientActivator();

    ModuleClientExecutorProvider getClientExecutorProvider();

    ClientStorageProvider getClientStorageProvider();

    Context getContext();

    InternalClientModuleFacade getInternalClientModuleFacade();

    ModuleAdRevenueContext getModuleAdRevenueContext();

    ProcessDetector getProcessDetector();
}
