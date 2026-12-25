package core.request.result;

import android.text.TextUtils;
import cc.c;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Channel implements Serializable {
    private String alias;
    private String channelCode;
    private Integer channelNumber;
    private boolean isFav;
    private boolean isLock;
    private List<LiveAddress> liveAddressList;
    private List<MosaicChannelBean> mosaicChanneArray;
    private String mosaicChannelList;
    private String name;
    private List<PosterList> posterList;
    private String quality;
    private String restricted;
    private String showChannelName;
    private String showIconUrl;
    private String showPosterUrl;
    private String supportBusiness;
    private String supportVideoType;
    private String tags;

    public Channel(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, List<LiveAddress> list, boolean z, boolean z2, String str8, List<PosterList> list2, String str9) {
        k.f(str, "channelCode");
        k.f(str2, "name");
        k.f(str8, "tags");
        this.channelCode = str;
        this.name = str2;
        this.alias = str3;
        this.channelNumber = num;
        this.supportVideoType = str4;
        this.restricted = str5;
        this.supportBusiness = str6;
        this.quality = str7;
        this.liveAddressList = list;
        this.isFav = z;
        this.isLock = z2;
        this.tags = str8;
        this.posterList = list2;
        this.mosaicChannelList = str9;
        this.showIconUrl = "";
        this.showPosterUrl = "";
        this.showChannelName = "";
    }

    public final String component1() {
        return this.channelCode;
    }

    public final boolean component10() {
        return this.isFav;
    }

    public final boolean component11() {
        return this.isLock;
    }

    public final String component12() {
        return this.tags;
    }

    public final List<PosterList> component13() {
        return this.posterList;
    }

    public final String component14() {
        return this.mosaicChannelList;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.alias;
    }

    public final Integer component4() {
        return this.channelNumber;
    }

    public final String component5() {
        return this.supportVideoType;
    }

    public final String component6() {
        return this.restricted;
    }

    public final String component7() {
        return this.supportBusiness;
    }

    public final String component8() {
        return this.quality;
    }

    public final List<LiveAddress> component9() {
        return this.liveAddressList;
    }

    public final Channel copy(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, List<LiveAddress> list, boolean z, boolean z2, String str8, List<PosterList> list2, String str9) {
        k.f(str, "channelCode");
        k.f(str2, "name");
        k.f(str8, "tags");
        return new Channel(str, str2, str3, num, str4, str5, str6, str7, list, z, z2, str8, list2, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Channel)) {
            return false;
        }
        Channel channel = (Channel) obj;
        return k.a(this.channelCode, channel.channelCode) && k.a(this.name, channel.name) && k.a(this.alias, channel.alias) && k.a(this.channelNumber, channel.channelNumber) && k.a(this.supportVideoType, channel.supportVideoType) && k.a(this.restricted, channel.restricted) && k.a(this.supportBusiness, channel.supportBusiness) && k.a(this.quality, channel.quality) && k.a(this.liveAddressList, channel.liveAddressList) && this.isFav == channel.isFav && this.isLock == channel.isLock && k.a(this.tags, channel.tags) && k.a(this.posterList, channel.posterList) && k.a(this.mosaicChannelList, channel.mosaicChannelList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = ((this.channelCode.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.alias;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.channelNumber;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.supportVideoType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.restricted;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.supportBusiness;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.quality;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<LiveAddress> list = this.liveAddressList;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        boolean z = this.isFav;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode8 + r1) * 31;
        boolean z2 = this.isLock;
        int iHashCode9 = (((i + (z2 ? 1 : z2)) * 31) + this.tags.hashCode()) * 31;
        List<PosterList> list2 = this.posterList;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.mosaicChannelList;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "Channel(channelCode=" + this.channelCode + ", name=" + this.name + ", alias=" + this.alias + ", channelNumber=" + this.channelNumber + ", supportVideoType=" + this.supportVideoType + ", restricted=" + this.restricted + ", supportBusiness=" + this.supportBusiness + ", quality=" + this.quality + ", liveAddressList=" + this.liveAddressList + ", isFav=" + this.isFav + ", isLock=" + this.isLock + ", tags=" + this.tags + ", posterList=" + this.posterList + ", mosaicChannelList=" + this.mosaicChannelList + ')';
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final Integer getChannelNumber() {
        return this.channelNumber;
    }

    public final List<LiveAddress> getLiveAddressList() {
        return this.liveAddressList;
    }

    public final String getMosaicChannelList() {
        return this.mosaicChannelList;
    }

    public final List<MosaicChannelBean> getMosaicChannes() {
        if (!TextUtils.isEmpty(this.mosaicChannelList)) {
            try {
                if (this.mosaicChanneArray == null) {
                    this.mosaicChanneArray = (List) c.a().fromJson(this.mosaicChannelList, new TypeToken<List<MosaicChannelBean>>() { // from class: core.request.result.Channel$getMosaicChannes$type$1
                    }.getType());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.mosaicChanneArray;
    }

    public final String getName() {
        return this.name;
    }

    public final List<PosterList> getPosterList() {
        return this.posterList;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getRestricted() {
        return this.restricted;
    }

    public final String getShowChannelName() {
        return this.showChannelName;
    }

    public final String getShowIconUrl() {
        return this.showIconUrl;
    }

    public final String getShowPosterUrl() {
        return this.showPosterUrl;
    }

    public final String getSupportBusiness() {
        return this.supportBusiness;
    }

    public final String getSupportVideoType() {
        return this.supportVideoType;
    }

    public final String getTags() {
        return this.tags;
    }

    public final boolean isFav() {
        return this.isFav;
    }

    public final boolean isLock() {
        return this.isLock;
    }

    public final void setAlias(String str) {
        this.alias = str;
    }

    public final void setChannelCode(String str) {
        k.f(str, "<set-?>");
        this.channelCode = str;
    }

    public final void setChannelNumber(Integer num) {
        this.channelNumber = num;
    }

    public final void setFav(boolean z) {
        this.isFav = z;
    }

    public final void setLiveAddressList(List<LiveAddress> list) {
        this.liveAddressList = list;
    }

    public final void setLock(boolean z) {
        this.isLock = z;
    }

    public final void setMosaicChannelList(String str) {
        this.mosaicChannelList = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setPosterList(List<PosterList> list) {
        this.posterList = list;
    }

    public final void setQuality(String str) {
        this.quality = str;
    }

    public final void setRestricted(String str) {
        this.restricted = str;
    }

    public final void setShowChannelName(String str) {
        k.f(str, "<set-?>");
        this.showChannelName = str;
    }

    public final void setShowIconUrl(String str) {
        k.f(str, "<set-?>");
        this.showIconUrl = str;
    }

    public final void setShowPosterUrl(String str) {
        k.f(str, "<set-?>");
        this.showPosterUrl = str;
    }

    public final void setSupportBusiness(String str) {
        this.supportBusiness = str;
    }

    public final void setSupportVideoType(String str) {
        this.supportVideoType = str;
    }

    public final void setTags(String str) {
        k.f(str, "<set-?>");
        this.tags = str;
    }

    public /* synthetic */ Channel(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, List list, boolean z, boolean z2, String str8, List list2, String str9, int i, g gVar) {
        this(str, str2, str3, (i & 8) != 0 ? 0 : num, str4, str5, str6, str7, list, z, z2, str8, list2, str9);
    }
}
