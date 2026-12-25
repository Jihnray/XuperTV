package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class QualityBean {
    private final String displayQuality;
    private final boolean isShowHdAndCastTag;
    private final String qualityValue;

    public QualityBean(String str, String str2, boolean z) {
        k.f(str, "displayQuality");
        k.f(str2, "qualityValue");
        this.displayQuality = str;
        this.qualityValue = str2;
        this.isShowHdAndCastTag = z;
    }

    public final String getDisplayQuality() {
        return this.displayQuality;
    }

    public final int getQualityInt() {
        String str = this.displayQuality;
        int iHashCode = str.hashCode();
        if (iHashCode == 1604516) {
            str.equals("480P");
            return 1;
        }
        if (iHashCode != 1688123) {
            return (iHashCode == 46737881 && str.equals("1080P")) ? 3 : 1;
        }
        return !str.equals("720P") ? 1 : 2;
    }

    public final String getQualityValue() {
        return this.qualityValue;
    }

    public final boolean isShowHdAndCastTag() {
        return this.isShowHdAndCastTag;
    }
}
