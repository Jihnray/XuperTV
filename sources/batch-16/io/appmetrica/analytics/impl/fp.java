package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class fp implements ActivationBarrierCallback {
    public final /* synthetic */ J5 a;

    public /* synthetic */ fp(J5 j5) {
        this.a = j5;
    }

    public final void onWaitFinished() {
        J5.a(this.a);
    }
}
