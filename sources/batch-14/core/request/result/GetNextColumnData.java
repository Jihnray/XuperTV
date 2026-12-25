package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetNextColumnData {
    private ArrayList<HomeRecommend> recommendList;
    private final Integer totalSize;
    private String version;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetNextColumnData copy$default(GetNextColumnData getNextColumnData, ArrayList arrayList, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = getNextColumnData.recommendList;
        }
        if ((i & 2) != 0) {
            str = getNextColumnData.version;
        }
        if ((i & 4) != 0) {
            num = getNextColumnData.totalSize;
        }
        return getNextColumnData.copy(arrayList, str, num);
    }

    public final ArrayList<HomeRecommend> component1() {
        return this.recommendList;
    }

    public final String component2() {
        return this.version;
    }

    public final Integer component3() {
        return this.totalSize;
    }

    public final GetNextColumnData copy(ArrayList<HomeRecommend> arrayList, String str, Integer num) {
        k.f(str, "version");
        return new GetNextColumnData(arrayList, str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetNextColumnData)) {
            return false;
        }
        GetNextColumnData getNextColumnData = (GetNextColumnData) obj;
        return k.a(this.recommendList, getNextColumnData.recommendList) && k.a(this.version, getNextColumnData.version) && k.a(this.totalSize, getNextColumnData.totalSize);
    }

    public int hashCode() {
        ArrayList<HomeRecommend> arrayList = this.recommendList;
        int iHashCode = (((arrayList == null ? 0 : arrayList.hashCode()) * 31) + this.version.hashCode()) * 31;
        Integer num = this.totalSize;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "GetNextColumnData(recommendList=" + this.recommendList + ", version=" + this.version + ", totalSize=" + this.totalSize + ')';
    }

    public GetNextColumnData(ArrayList<HomeRecommend> arrayList, String str, Integer num) {
        k.f(str, "version");
        this.recommendList = arrayList;
        this.version = str;
        this.totalSize = num;
    }

    public final ArrayList<HomeRecommend> getRecommendList() {
        return this.recommendList;
    }

    public final Integer getTotalSize() {
        return this.totalSize;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setRecommendList(ArrayList<HomeRecommend> arrayList) {
        this.recommendList = arrayList;
    }

    public final void setVersion(String str) {
        k.f(str, "<set-?>");
        this.version = str;
    }
}
