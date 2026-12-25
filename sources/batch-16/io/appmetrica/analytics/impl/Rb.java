package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Rb extends kotlin.jvm.internal.l implements ee.l {
    public static final Rb a = new Rb();

    public Rb() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ((LocationControllerObserver) obj).startLocationTracking();
        return td.t.a;
    }
}
