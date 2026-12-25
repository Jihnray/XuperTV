package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SearchByContentResultData implements Serializable {
    private List<AssetList> assetList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchByContentResultData copy$default(SearchByContentResultData searchByContentResultData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = searchByContentResultData.assetList;
        }
        return searchByContentResultData.copy(list);
    }

    public final List<AssetList> component1() {
        return this.assetList;
    }

    public final SearchByContentResultData copy(List<AssetList> list) {
        return new SearchByContentResultData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchByContentResultData) && k.a(this.assetList, ((SearchByContentResultData) obj).assetList);
    }

    public int hashCode() {
        List<AssetList> list = this.assetList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "SearchByContentResultData(assetList=" + this.assetList + ')';
    }

    public final List<AssetList> getAssetList() {
        return this.assetList;
    }

    public final void setAssetList(List<AssetList> list) {
        this.assetList = list;
    }

    public SearchByContentResultData(List<AssetList> list) {
        this.assetList = list;
    }
}
