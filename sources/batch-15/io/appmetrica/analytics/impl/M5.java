package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class M5 extends BaseRequestConfig.DataSource {
    public final gm a;
    public final SdkEnvironmentProvider b;

    public M5(gm gmVar, SdkEnvironmentProvider sdkEnvironmentProvider, PlatformIdentifiers platformIdentifiers, Object obj) {
        super(new SdkIdentifiers(gmVar.c(), gmVar.a(), gmVar.b()), sdkEnvironmentProvider, platformIdentifiers, obj);
        this.a = gmVar;
        this.b = sdkEnvironmentProvider;
    }
}
