package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetShelveData implements Serializable {
    private List<AssetList> assetList;
    private int assetListTotalSize;
    private List<Channel> channelList;
    private int channelListTotalSize;
    private int favoriteId;
    private int freshTime;
    private String hasFavorite;
    private SlbInfo slbInfo;
    private String version;

    public final String component1() {
        return this.version;
    }

    public final int component2() {
        return this.channelListTotalSize;
    }

    public final int component3() {
        return this.assetListTotalSize;
    }

    public final List<Channel> component4() {
        return this.channelList;
    }

    public final List<AssetList> component5() {
        return this.assetList;
    }

    public final String component6() {
        return this.hasFavorite;
    }

    public final int component7() {
        return this.favoriteId;
    }

    public final int component8() {
        return this.freshTime;
    }

    public final SlbInfo component9() {
        return this.slbInfo;
    }

    public final GetShelveData copy(String str, int i, int i2, List<Channel> list, List<AssetList> list2, String str2, int i3, int i4, SlbInfo slbInfo) {
        return new GetShelveData(str, i, i2, list, list2, str2, i3, i4, slbInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetShelveData)) {
            return false;
        }
        GetShelveData getShelveData = (GetShelveData) obj;
        return k.a(this.version, getShelveData.version) && this.channelListTotalSize == getShelveData.channelListTotalSize && this.assetListTotalSize == getShelveData.assetListTotalSize && k.a(this.channelList, getShelveData.channelList) && k.a(this.assetList, getShelveData.assetList) && k.a(this.hasFavorite, getShelveData.hasFavorite) && this.favoriteId == getShelveData.favoriteId && this.freshTime == getShelveData.freshTime && k.a(this.slbInfo, getShelveData.slbInfo);
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.channelListTotalSize) * 31) + this.assetListTotalSize) * 31;
        List<Channel> list = this.channelList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<AssetList> list2 = this.assetList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.hasFavorite;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.favoriteId) * 31) + this.freshTime) * 31;
        SlbInfo slbInfo = this.slbInfo;
        return iHashCode4 + (slbInfo != null ? slbInfo.hashCode() : 0);
    }

    public String toString() {
        return "GetShelveData(version=" + this.version + ", channelListTotalSize=" + this.channelListTotalSize + ", assetListTotalSize=" + this.assetListTotalSize + ", channelList=" + this.channelList + ", assetList=" + this.assetList + ", hasFavorite=" + this.hasFavorite + ", favoriteId=" + this.favoriteId + ", freshTime=" + this.freshTime + ", slbInfo=" + this.slbInfo + ')';
    }

    public final List<AssetList> getAssetList() {
        return this.assetList;
    }

    public final int getAssetListTotalSize() {
        return this.assetListTotalSize;
    }

    public final List<Channel> getChannelList() {
        return this.channelList;
    }

    public final int getChannelListTotalSize() {
        return this.channelListTotalSize;
    }

    public final int getFavoriteId() {
        return this.favoriteId;
    }

    public final int getFreshTime() {
        return this.freshTime;
    }

    public final String getHasFavorite() {
        return this.hasFavorite;
    }

    public final SlbInfo getSlbInfo() {
        return this.slbInfo;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setAssetList(List<AssetList> list) {
        this.assetList = list;
    }

    public final void setAssetListTotalSize(int i) {
        this.assetListTotalSize = i;
    }

    public final void setChannelList(List<Channel> list) {
        this.channelList = list;
    }

    public final void setChannelListTotalSize(int i) {
        this.channelListTotalSize = i;
    }

    public final void setFavoriteId(int i) {
        this.favoriteId = i;
    }

    public final void setFreshTime(int i) {
        this.freshTime = i;
    }

    public final void setHasFavorite(String str) {
        this.hasFavorite = str;
    }

    public final void setSlbInfo(SlbInfo slbInfo) {
        this.slbInfo = slbInfo;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public GetShelveData(String str, int i, int i2, List<Channel> list, List<AssetList> list2, String str2, int i3, int i4, SlbInfo slbInfo) {
        this.version = str;
        this.channelListTotalSize = i;
        this.assetListTotalSize = i2;
        this.channelList = list;
        this.assetList = list2;
        this.hasFavorite = str2;
        this.favoriteId = i3;
        this.freshTime = i4;
        this.slbInfo = slbInfo;
    }
}
