package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeRecommend implements Serializable {
    private List<HomeRecommend> aggregationList;
    private String alias;
    private List<AssetList> assetList;
    private List<Channel> channelList;
    private String code;
    private Integer columnId;
    private String free;
    private String name;
    private List<PosterList> posterList;
    private String style;
    private String type;

    public final String component1() {
        return this.name;
    }

    public final List<AssetList> component10() {
        return this.assetList;
    }

    public final List<HomeRecommend> component11() {
        return this.aggregationList;
    }

    public final String component2() {
        return this.alias;
    }

    public final Integer component3() {
        return this.columnId;
    }

    public final String component4() {
        return this.code;
    }

    public final String component5() {
        return this.type;
    }

    public final String component6() {
        return this.free;
    }

    public final String component7() {
        return this.style;
    }

    public final List<PosterList> component8() {
        return this.posterList;
    }

    public final List<Channel> component9() {
        return this.channelList;
    }

    public final HomeRecommend copy(String str, String str2, Integer num, String str3, String str4, String str5, String str6, List<PosterList> list, List<Channel> list2, List<AssetList> list3, List<HomeRecommend> list4) {
        return new HomeRecommend(str, str2, num, str3, str4, str5, str6, list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeRecommend)) {
            return false;
        }
        HomeRecommend homeRecommend = (HomeRecommend) obj;
        return k.a(this.name, homeRecommend.name) && k.a(this.alias, homeRecommend.alias) && k.a(this.columnId, homeRecommend.columnId) && k.a(this.code, homeRecommend.code) && k.a(this.type, homeRecommend.type) && k.a(this.free, homeRecommend.free) && k.a(this.style, homeRecommend.style) && k.a(this.posterList, homeRecommend.posterList) && k.a(this.channelList, homeRecommend.channelList) && k.a(this.assetList, homeRecommend.assetList) && k.a(this.aggregationList, homeRecommend.aggregationList);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.alias;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.columnId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.code;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.free;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.style;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<PosterList> list = this.posterList;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<Channel> list2 = this.channelList;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AssetList> list3 = this.assetList;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<HomeRecommend> list4 = this.aggregationList;
        return iHashCode10 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "HomeRecommend(name=" + this.name + ", alias=" + this.alias + ", columnId=" + this.columnId + ", code=" + this.code + ", type=" + this.type + ", free=" + this.free + ", style=" + this.style + ", posterList=" + this.posterList + ", channelList=" + this.channelList + ", assetList=" + this.assetList + ", aggregationList=" + this.aggregationList + ')';
    }

    public final List<HomeRecommend> getAggregationList() {
        return this.aggregationList;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final List<AssetList> getAssetList() {
        return this.assetList;
    }

    public final List<Channel> getChannelList() {
        return this.channelList;
    }

    public final String getCode() {
        return this.code;
    }

    public final Integer getColumnId() {
        return this.columnId;
    }

    public final String getFree() {
        return this.free;
    }

    public final String getName() {
        return this.name;
    }

    public final List<PosterList> getPosterList() {
        return this.posterList;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getType() {
        return this.type;
    }

    public final void setAggregationList(List<HomeRecommend> list) {
        this.aggregationList = list;
    }

    public final void setAlias(String str) {
        this.alias = str;
    }

    public final void setAssetList(List<AssetList> list) {
        this.assetList = list;
    }

    public final void setChannelList(List<Channel> list) {
        this.channelList = list;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setColumnId(Integer num) {
        this.columnId = num;
    }

    public final void setFree(String str) {
        this.free = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPosterList(List<PosterList> list) {
        this.posterList = list;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public HomeRecommend(String str, String str2, Integer num, String str3, String str4, String str5, String str6, List<PosterList> list, List<Channel> list2, List<AssetList> list3, List<HomeRecommend> list4) {
        this.name = str;
        this.alias = str2;
        this.columnId = num;
        this.code = str3;
        this.type = str4;
        this.free = str5;
        this.style = str6;
        this.posterList = list;
        this.channelList = list2;
        this.assetList = list3;
        this.aggregationList = list4;
    }
}
