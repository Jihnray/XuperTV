package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class R9 {
    public abstract S9 b(FeatureInfo featureInfo);

    public final S9 a(FeatureInfo featureInfo) {
        if (featureInfo.name != null) {
            return b(featureInfo);
        }
        int i = featureInfo.reqGlEsVersion;
        if (i == 0) {
            return b(featureInfo);
        }
        return new S9("openGlFeature", i, (featureInfo.flags & 1) != 0);
    }
}
