package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Sb extends kotlin.jvm.internal.l implements ee.l {
    public static final Sb a = new Sb();

    public Sb() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ((LocationControllerObserver) obj).stopLocationTracking();
        return td.t.a;
    }
}
