package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.SimpleAdvertisingIdGetter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Ba extends SimpleAdvertisingIdGetter, InterfaceC0036lm {
    AdvertisingIdsHolder a();

    AdvertisingIdsHolder a(Hi hi);

    @Override // io.appmetrica.analytics.impl.InterfaceC0036lm
    /* synthetic */ void a(gm gmVar);

    void b(boolean z);

    void c(boolean z);

    AdvertisingIdsHolder getIdentifiers();

    void init();
}
