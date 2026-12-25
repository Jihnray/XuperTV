package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetLiveDataResultData implements Serializable {
    private List<Channel> channelList;
    private Integer channelListTotalSize;
    private String dataVersion;
    private String expireTimeStr;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetLiveDataResultData copy$default(GetLiveDataResultData getLiveDataResultData, String str, String str2, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getLiveDataResultData.dataVersion;
        }
        if ((i & 2) != 0) {
            str2 = getLiveDataResultData.expireTimeStr;
        }
        if ((i & 4) != 0) {
            num = getLiveDataResultData.channelListTotalSize;
        }
        if ((i & 8) != 0) {
            list = getLiveDataResultData.channelList;
        }
        return getLiveDataResultData.copy(str, str2, num, list);
    }

    public final String component1() {
        return this.dataVersion;
    }

    public final String component2() {
        return this.expireTimeStr;
    }

    public final Integer component3() {
        return this.channelListTotalSize;
    }

    public final List<Channel> component4() {
        return this.channelList;
    }

    public final GetLiveDataResultData copy(String str, String str2, Integer num, List<Channel> list) {
        k.f(str2, "expireTimeStr");
        return new GetLiveDataResultData(str, str2, num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetLiveDataResultData)) {
            return false;
        }
        GetLiveDataResultData getLiveDataResultData = (GetLiveDataResultData) obj;
        return k.a(this.dataVersion, getLiveDataResultData.dataVersion) && k.a(this.expireTimeStr, getLiveDataResultData.expireTimeStr) && k.a(this.channelListTotalSize, getLiveDataResultData.channelListTotalSize) && k.a(this.channelList, getLiveDataResultData.channelList);
    }

    public int hashCode() {
        String str = this.dataVersion;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.expireTimeStr.hashCode()) * 31;
        Integer num = this.channelListTotalSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<Channel> list = this.channelList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetLiveDataResultData(dataVersion=" + this.dataVersion + ", expireTimeStr=" + this.expireTimeStr + ", channelListTotalSize=" + this.channelListTotalSize + ", channelList=" + this.channelList + ')';
    }

    public GetLiveDataResultData(String str, String str2, Integer num, List<Channel> list) {
        k.f(str2, "expireTimeStr");
        this.dataVersion = str;
        this.expireTimeStr = str2;
        this.channelListTotalSize = num;
        this.channelList = list;
    }

    public final List<Channel> getChannelList() {
        return this.channelList;
    }

    public final Integer getChannelListTotalSize() {
        return this.channelListTotalSize;
    }

    public final String getDataVersion() {
        return this.dataVersion;
    }

    public final String getExpireTimeStr() {
        return this.expireTimeStr;
    }

    public final void setChannelList(List<Channel> list) {
        this.channelList = list;
    }

    public final void setChannelListTotalSize(Integer num) {
        this.channelListTotalSize = num;
    }

    public final void setDataVersion(String str) {
        this.dataVersion = str;
    }

    public final void setExpireTimeStr(String str) {
        k.f(str, "<set-?>");
        this.expireTimeStr = str;
    }
}
