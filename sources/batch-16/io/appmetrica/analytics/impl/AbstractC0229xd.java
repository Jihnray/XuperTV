package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractC0229xd {
    public static C0248y9 a;

    public static final synchronized C0248y9 a(Context context) {
        C0248y9 c0248y9;
        c0248y9 = a;
        if (c0248y9 == null) {
            c0248y9 = new C0248y9(context, "uuid.dat");
            a = c0248y9;
        }
        return c0248y9;
    }
}
