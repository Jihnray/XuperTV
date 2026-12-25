package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetColumnRecommendsData implements Serializable {
    private List<AssetList> assetList;
    private List<Channel> channelList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetColumnRecommendsData copy$default(GetColumnRecommendsData getColumnRecommendsData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getColumnRecommendsData.channelList;
        }
        if ((i & 2) != 0) {
            list2 = getColumnRecommendsData.assetList;
        }
        return getColumnRecommendsData.copy(list, list2);
    }

    public final List<Channel> component1() {
        return this.channelList;
    }

    public final List<AssetList> component2() {
        return this.assetList;
    }

    public final GetColumnRecommendsData copy(List<Channel> list, List<AssetList> list2) {
        k.f(list, "channelList");
        k.f(list2, "assetList");
        return new GetColumnRecommendsData(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetColumnRecommendsData)) {
            return false;
        }
        GetColumnRecommendsData getColumnRecommendsData = (GetColumnRecommendsData) obj;
        return k.a(this.channelList, getColumnRecommendsData.channelList) && k.a(this.assetList, getColumnRecommendsData.assetList);
    }

    public int hashCode() {
        return (this.channelList.hashCode() * 31) + this.assetList.hashCode();
    }

    public String toString() {
        return "GetColumnRecommendsData(channelList=" + this.channelList + ", assetList=" + this.assetList + ')';
    }

    public GetColumnRecommendsData(List<Channel> list, List<AssetList> list2) {
        k.f(list, "channelList");
        k.f(list2, "assetList");
        this.channelList = list;
        this.assetList = list2;
    }

    public final List<AssetList> getAssetList() {
        return this.assetList;
    }

    public final List<Channel> getChannelList() {
        return this.channelList;
    }

    public final void setAssetList(List<AssetList> list) {
        k.f(list, "<set-?>");
        this.assetList = list;
    }

    public final void setChannelList(List<Channel> list) {
        k.f(list, "<set-?>");
        this.channelList = list;
    }
}
