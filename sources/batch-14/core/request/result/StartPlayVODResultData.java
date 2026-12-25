package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayVODResultData implements Serializable {
    private List<StartPlayVODResultDataItem> episodeList;
    private String name;
    private String seriesFlag;
    private int vodFreeCount;
    private String vodFreeFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StartPlayVODResultData copy$default(StartPlayVODResultData startPlayVODResultData, List list, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = startPlayVODResultData.episodeList;
        }
        if ((i2 & 2) != 0) {
            i = startPlayVODResultData.vodFreeCount;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = startPlayVODResultData.vodFreeFlag;
        }
        String str4 = str;
        if ((i2 & 8) != 0) {
            str2 = startPlayVODResultData.seriesFlag;
        }
        String str5 = str2;
        if ((i2 & 16) != 0) {
            str3 = startPlayVODResultData.name;
        }
        return startPlayVODResultData.copy(list, i3, str4, str5, str3);
    }

    public final List<StartPlayVODResultDataItem> component1() {
        return this.episodeList;
    }

    public final int component2() {
        return this.vodFreeCount;
    }

    public final String component3() {
        return this.vodFreeFlag;
    }

    public final String component4() {
        return this.seriesFlag;
    }

    public final String component5() {
        return this.name;
    }

    public final StartPlayVODResultData copy(List<StartPlayVODResultDataItem> list, int i, String str, String str2, String str3) {
        k.f(str, "vodFreeFlag");
        k.f(str2, "seriesFlag");
        k.f(str3, "name");
        return new StartPlayVODResultData(list, i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartPlayVODResultData)) {
            return false;
        }
        StartPlayVODResultData startPlayVODResultData = (StartPlayVODResultData) obj;
        return k.a(this.episodeList, startPlayVODResultData.episodeList) && this.vodFreeCount == startPlayVODResultData.vodFreeCount && k.a(this.vodFreeFlag, startPlayVODResultData.vodFreeFlag) && k.a(this.seriesFlag, startPlayVODResultData.seriesFlag) && k.a(this.name, startPlayVODResultData.name);
    }

    public int hashCode() {
        List<StartPlayVODResultDataItem> list = this.episodeList;
        return ((((((((list == null ? 0 : list.hashCode()) * 31) + this.vodFreeCount) * 31) + this.vodFreeFlag.hashCode()) * 31) + this.seriesFlag.hashCode()) * 31) + this.name.hashCode();
    }

    public String toString() {
        return "StartPlayVODResultData(episodeList=" + this.episodeList + ", vodFreeCount=" + this.vodFreeCount + ", vodFreeFlag=" + this.vodFreeFlag + ", seriesFlag=" + this.seriesFlag + ", name=" + this.name + ')';
    }

    public StartPlayVODResultData(List<StartPlayVODResultDataItem> list, int i, String str, String str2, String str3) {
        k.f(str, "vodFreeFlag");
        k.f(str2, "seriesFlag");
        k.f(str3, "name");
        this.episodeList = list;
        this.vodFreeCount = i;
        this.vodFreeFlag = str;
        this.seriesFlag = str2;
        this.name = str3;
    }

    public final List<StartPlayVODResultDataItem> getEpisodeList() {
        return this.episodeList;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSeriesFlag() {
        return this.seriesFlag;
    }

    public final int getVodFreeCount() {
        return this.vodFreeCount;
    }

    public final String getVodFreeFlag() {
        return this.vodFreeFlag;
    }

    public final void setEpisodeList(List<StartPlayVODResultDataItem> list) {
        this.episodeList = list;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setSeriesFlag(String str) {
        k.f(str, "<set-?>");
        this.seriesFlag = str;
    }

    public final void setVodFreeCount(int i) {
        this.vodFreeCount = i;
    }

    public final void setVodFreeFlag(String str) {
        k.f(str, "<set-?>");
        this.vodFreeFlag = str;
    }
}
