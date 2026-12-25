package io.appmetrica.analytics.impl;

import android.app.Service;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0146u0 implements A1 {
    public final Service a;

    public final void a(int i) {
        this.a.stopSelf(i);
    }

    public C0146u0(Service service) {
        this.a = service;
    }
}
