package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SameSeasonSeriesBean {
    private final String contentId;
    private final int seasonNumber;

    public static /* synthetic */ SameSeasonSeriesBean copy$default(SameSeasonSeriesBean sameSeasonSeriesBean, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sameSeasonSeriesBean.contentId;
        }
        if ((i2 & 2) != 0) {
            i = sameSeasonSeriesBean.seasonNumber;
        }
        return sameSeasonSeriesBean.copy(str, i);
    }

    public final String component1() {
        return this.contentId;
    }

    public final int component2() {
        return this.seasonNumber;
    }

    public final SameSeasonSeriesBean copy(String str, int i) {
        k.f(str, "contentId");
        return new SameSeasonSeriesBean(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SameSeasonSeriesBean)) {
            return false;
        }
        SameSeasonSeriesBean sameSeasonSeriesBean = (SameSeasonSeriesBean) obj;
        return k.a(this.contentId, sameSeasonSeriesBean.contentId) && this.seasonNumber == sameSeasonSeriesBean.seasonNumber;
    }

    public int hashCode() {
        return (this.contentId.hashCode() * 31) + this.seasonNumber;
    }

    public String toString() {
        return "SameSeasonSeriesBean(contentId=" + this.contentId + ", seasonNumber=" + this.seasonNumber + ')';
    }

    public SameSeasonSeriesBean(String str, int i) {
        k.f(str, "contentId");
        this.contentId = str;
        this.seasonNumber = i;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final int getSeasonNumber() {
        return this.seasonNumber;
    }
}
