package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayLiveResultData {
    private List<LiveAddress> liveAddressList;
    private String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StartPlayLiveResultData copy$default(StartPlayLiveResultData startPlayLiveResultData, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = startPlayLiveResultData.liveAddressList;
        }
        if ((i & 2) != 0) {
            str = startPlayLiveResultData.name;
        }
        return startPlayLiveResultData.copy(list, str);
    }

    public final List<LiveAddress> component1() {
        return this.liveAddressList;
    }

    public final String component2() {
        return this.name;
    }

    public final StartPlayLiveResultData copy(List<LiveAddress> list, String str) {
        k.f(str, "name");
        return new StartPlayLiveResultData(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartPlayLiveResultData)) {
            return false;
        }
        StartPlayLiveResultData startPlayLiveResultData = (StartPlayLiveResultData) obj;
        return k.a(this.liveAddressList, startPlayLiveResultData.liveAddressList) && k.a(this.name, startPlayLiveResultData.name);
    }

    public int hashCode() {
        List<LiveAddress> list = this.liveAddressList;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.name.hashCode();
    }

    public String toString() {
        return "StartPlayLiveResultData(liveAddressList=" + this.liveAddressList + ", name=" + this.name + ')';
    }

    public StartPlayLiveResultData(List<LiveAddress> list, String str) {
        k.f(str, "name");
        this.liveAddressList = list;
        this.name = str;
    }

    public final List<LiveAddress> getLiveAddressList() {
        return this.liveAddressList;
    }

    public final String getName() {
        return this.name;
    }

    public final void setLiveAddressList(List<LiveAddress> list) {
        this.liveAddressList = list;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }
}
