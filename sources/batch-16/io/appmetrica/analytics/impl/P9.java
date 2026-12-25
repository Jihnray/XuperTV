package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.pm.FeatureInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class P9 extends R9 {
    @Override // io.appmetrica.analytics.impl.R9
    @TargetApi(24)
    public final S9 b(FeatureInfo featureInfo) {
        return new S9(featureInfo.name, featureInfo.version, (featureInfo.flags & 1) != 0);
    }
}
