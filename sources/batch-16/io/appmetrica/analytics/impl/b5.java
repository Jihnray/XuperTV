package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b5 {
    public final String a;

    public final PublicLogger a() {
        return LoggerStorage.getOrCreatePublicLogger(this.a);
    }

    public b5(String str) {
        this.a = str;
    }
}
