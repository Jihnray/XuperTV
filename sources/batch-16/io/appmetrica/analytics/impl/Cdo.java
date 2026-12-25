package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.network.UserAgent;
import io.appmetrica.analytics.networktasks.BuildConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.do, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Cdo {
    public final String a = UserAgent.getFor("io.appmetrica.analytics", BuildConfig.VERSION_NAME, BuildConfig.BUILD_NUMBER);

    public final String a() {
        return this.a;
    }
}
