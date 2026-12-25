package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f4 {
    public final SystemTimeProvider a;

    public f4() {
        this(new SystemTimeProvider());
    }

    public f4(SystemTimeProvider systemTimeProvider) {
        this.a = systemTimeProvider;
    }

    public final void a() {
        this.a.elapsedRealtime();
    }
}
