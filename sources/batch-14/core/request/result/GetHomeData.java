package core.request.result;

import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetHomeData implements Serializable {
    private String freeVersion;
    private ArrayList<HomeRecommend> recommendList;
    private String version;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetHomeData copy$default(GetHomeData getHomeData, ArrayList arrayList, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = getHomeData.recommendList;
        }
        if ((i & 2) != 0) {
            str = getHomeData.version;
        }
        if ((i & 4) != 0) {
            str2 = getHomeData.freeVersion;
        }
        return getHomeData.copy(arrayList, str, str2);
    }

    public final ArrayList<HomeRecommend> component1() {
        return this.recommendList;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.freeVersion;
    }

    public final GetHomeData copy(ArrayList<HomeRecommend> arrayList, String str, String str2) {
        k.f(str, "version");
        k.f(str2, "freeVersion");
        return new GetHomeData(arrayList, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetHomeData)) {
            return false;
        }
        GetHomeData getHomeData = (GetHomeData) obj;
        return k.a(this.recommendList, getHomeData.recommendList) && k.a(this.version, getHomeData.version) && k.a(this.freeVersion, getHomeData.freeVersion);
    }

    public int hashCode() {
        ArrayList<HomeRecommend> arrayList = this.recommendList;
        return ((((arrayList == null ? 0 : arrayList.hashCode()) * 31) + this.version.hashCode()) * 31) + this.freeVersion.hashCode();
    }

    public String toString() {
        return "GetHomeData(recommendList=" + this.recommendList + ", version=" + this.version + ", freeVersion=" + this.freeVersion + ')';
    }

    public GetHomeData(ArrayList<HomeRecommend> arrayList, String str, String str2) {
        k.f(str, "version");
        k.f(str2, "freeVersion");
        this.recommendList = arrayList;
        this.version = str;
        this.freeVersion = str2;
    }

    public final String getFreeVersion() {
        return this.freeVersion;
    }

    public final ArrayList<HomeRecommend> getRecommendList() {
        return this.recommendList;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setFreeVersion(String str) {
        k.f(str, "<set-?>");
        this.freeVersion = str;
    }

    public final void setRecommendList(ArrayList<HomeRecommend> arrayList) {
        this.recommendList = arrayList;
    }

    public final void setVersion(String str) {
        k.f(str, "<set-?>");
        this.version = str;
    }
}
