package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Q9 extends R9 {
    @Override // io.appmetrica.analytics.impl.R9
    public final S9 b(FeatureInfo featureInfo) {
        return new S9(featureInfo.name, -1, (featureInfo.flags & 1) != 0);
    }
}
