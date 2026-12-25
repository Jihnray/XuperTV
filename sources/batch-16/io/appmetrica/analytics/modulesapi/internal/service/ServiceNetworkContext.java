package io.appmetrica.analytics.modulesapi.internal.service;

import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import io.appmetrica.analytics.coreapi.internal.io.SslSocketFactoryProvider;
import io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface ServiceNetworkContext {
    IExecutionPolicy getExecutionPolicy();

    SimpleNetworkApi getNetworkApi();

    SslSocketFactoryProvider getSslSocketFactoryProvider();

    String getUserAgent();
}
