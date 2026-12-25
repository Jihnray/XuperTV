package core.request.result;

import core.request.bean.SubTitleItemData;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayVODResultDataItem {
    private int episodeNumber;
    private String programContentId;
    private List<SubTitleItemData> subtitleList;
    private List<TotalMovieListItem> totalMovieList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StartPlayVODResultDataItem copy$default(StartPlayVODResultDataItem startPlayVODResultDataItem, int i, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = startPlayVODResultDataItem.episodeNumber;
        }
        if ((i2 & 2) != 0) {
            str = startPlayVODResultDataItem.programContentId;
        }
        if ((i2 & 4) != 0) {
            list = startPlayVODResultDataItem.totalMovieList;
        }
        if ((i2 & 8) != 0) {
            list2 = startPlayVODResultDataItem.subtitleList;
        }
        return startPlayVODResultDataItem.copy(i, str, list, list2);
    }

    public final int component1() {
        return this.episodeNumber;
    }

    public final String component2() {
        return this.programContentId;
    }

    public final List<TotalMovieListItem> component3() {
        return this.totalMovieList;
    }

    public final List<SubTitleItemData> component4() {
        return this.subtitleList;
    }

    public final StartPlayVODResultDataItem copy(int i, String str, List<TotalMovieListItem> list, List<SubTitleItemData> list2) {
        k.f(str, "programContentId");
        return new StartPlayVODResultDataItem(i, str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartPlayVODResultDataItem)) {
            return false;
        }
        StartPlayVODResultDataItem startPlayVODResultDataItem = (StartPlayVODResultDataItem) obj;
        return this.episodeNumber == startPlayVODResultDataItem.episodeNumber && k.a(this.programContentId, startPlayVODResultDataItem.programContentId) && k.a(this.totalMovieList, startPlayVODResultDataItem.totalMovieList) && k.a(this.subtitleList, startPlayVODResultDataItem.subtitleList);
    }

    public int hashCode() {
        int iHashCode = ((this.episodeNumber * 31) + this.programContentId.hashCode()) * 31;
        List<TotalMovieListItem> list = this.totalMovieList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<SubTitleItemData> list2 = this.subtitleList;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "StartPlayVODResultDataItem(episodeNumber=" + this.episodeNumber + ", programContentId=" + this.programContentId + ", totalMovieList=" + this.totalMovieList + ", subtitleList=" + this.subtitleList + ')';
    }

    public StartPlayVODResultDataItem(int i, String str, List<TotalMovieListItem> list, List<SubTitleItemData> list2) {
        k.f(str, "programContentId");
        this.episodeNumber = i;
        this.programContentId = str;
        this.totalMovieList = list;
        this.subtitleList = list2;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final String getProgramContentId() {
        return this.programContentId;
    }

    public final List<SubTitleItemData> getSubtitleList() {
        return this.subtitleList;
    }

    public final List<TotalMovieListItem> getTotalMovieList() {
        return this.totalMovieList;
    }

    public final void setEpisodeNumber(int i) {
        this.episodeNumber = i;
    }

    public final void setProgramContentId(String str) {
        k.f(str, "<set-?>");
        this.programContentId = str;
    }

    public final void setSubtitleList(List<SubTitleItemData> list) {
        this.subtitleList = list;
    }

    public final void setTotalMovieList(List<TotalMovieListItem> list) {
        this.totalMovieList = list;
    }
}
