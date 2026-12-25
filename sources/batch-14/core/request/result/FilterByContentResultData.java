package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilterByContentResultData implements Serializable {
    private List<AssetList> assetList;
    private Integer totalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterByContentResultData copy$default(FilterByContentResultData filterByContentResultData, List list, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            list = filterByContentResultData.assetList;
        }
        if ((i & 2) != 0) {
            num = filterByContentResultData.totalSize;
        }
        return filterByContentResultData.copy(list, num);
    }

    public final List<AssetList> component1() {
        return this.assetList;
    }

    public final Integer component2() {
        return this.totalSize;
    }

    public final FilterByContentResultData copy(List<AssetList> list, Integer num) {
        return new FilterByContentResultData(list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterByContentResultData)) {
            return false;
        }
        FilterByContentResultData filterByContentResultData = (FilterByContentResultData) obj;
        return k.a(this.assetList, filterByContentResultData.assetList) && k.a(this.totalSize, filterByContentResultData.totalSize);
    }

    public int hashCode() {
        List<AssetList> list = this.assetList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.totalSize;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "FilterByContentResultData(assetList=" + this.assetList + ", totalSize=" + this.totalSize + ')';
    }

    public final List<AssetList> getAssetList() {
        return this.assetList;
    }

    public final Integer getTotalSize() {
        return this.totalSize;
    }

    public final void setAssetList(List<AssetList> list) {
        this.assetList = list;
    }

    public final void setTotalSize(Integer num) {
        this.totalSize = num;
    }

    public FilterByContentResultData(List<AssetList> list, Integer num) {
        this.assetList = list;
        this.totalSize = num;
    }
}
