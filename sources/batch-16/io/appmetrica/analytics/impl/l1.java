package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l1 implements Runnable {
    public final /* synthetic */ ExternalAttribution a;
    public final /* synthetic */ C0147u1 b;

    public l1(C0147u1 c0147u1, ExternalAttribution externalAttribution) {
        this.b = c0147u1;
        this.a = externalAttribution;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.b).a(this.a);
    }
}
