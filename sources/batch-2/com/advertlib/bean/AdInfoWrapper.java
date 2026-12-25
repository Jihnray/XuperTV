package com.advertlib.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AdInfoWrapper {
    private AdInfo adInfo;
    private String cachePath;

    public static /* synthetic */ AdInfoWrapper copy$default(AdInfoWrapper adInfoWrapper, AdInfo adInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            adInfo = adInfoWrapper.adInfo;
        }
        if ((i & 2) != 0) {
            str = adInfoWrapper.cachePath;
        }
        return adInfoWrapper.copy(adInfo, str);
    }

    public final AdInfo component1() {
        return this.adInfo;
    }

    public final String component2() {
        return this.cachePath;
    }

    public final AdInfoWrapper copy(AdInfo adInfo, String str) {
        k.f(str, "cachePath");
        return new AdInfoWrapper(adInfo, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdInfoWrapper)) {
            return false;
        }
        AdInfoWrapper adInfoWrapper = (AdInfoWrapper) obj;
        return k.a(this.adInfo, adInfoWrapper.adInfo) && k.a(this.cachePath, adInfoWrapper.cachePath);
    }

    public int hashCode() {
        AdInfo adInfo = this.adInfo;
        return ((adInfo == null ? 0 : adInfo.hashCode()) * 31) + this.cachePath.hashCode();
    }

    public String toString() {
        return "AdInfoWrapper(adInfo=" + this.adInfo + ", cachePath=" + this.cachePath + ')';
    }

    public AdInfoWrapper(AdInfo adInfo, String str) {
        k.f(str, "cachePath");
        this.adInfo = adInfo;
        this.cachePath = str;
    }

    public final AdInfo getAdInfo() {
        return this.adInfo;
    }

    public final String getCachePath() {
        return this.cachePath;
    }

    public final void setAdInfo(AdInfo adInfo) {
        this.adInfo = adInfo;
    }

    public final void setCachePath(String str) {
        k.f(str, "<set-?>");
        this.cachePath = str;
    }
}
