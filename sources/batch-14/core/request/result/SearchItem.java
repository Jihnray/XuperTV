package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SearchItem implements Serializable {
    private List<AssetList> itemList;
    private String programType;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchItem copy$default(SearchItem searchItem, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchItem.programType;
        }
        if ((i & 2) != 0) {
            list = searchItem.itemList;
        }
        return searchItem.copy(str, list);
    }

    public final String component1() {
        return this.programType;
    }

    public final List<AssetList> component2() {
        return this.itemList;
    }

    public final SearchItem copy(String str, List<AssetList> list) {
        return new SearchItem(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchItem)) {
            return false;
        }
        SearchItem searchItem = (SearchItem) obj;
        return k.a(this.programType, searchItem.programType) && k.a(this.itemList, searchItem.itemList);
    }

    public int hashCode() {
        String str = this.programType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AssetList> list = this.itemList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SearchItem(programType=" + this.programType + ", itemList=" + this.itemList + ')';
    }

    public final List<AssetList> getItemList() {
        return this.itemList;
    }

    public final String getProgramType() {
        return this.programType;
    }

    public final void setItemList(List<AssetList> list) {
        this.itemList = list;
    }

    public final void setProgramType(String str) {
        this.programType = str;
    }

    public SearchItem(String str, List<AssetList> list) {
        this.programType = str;
        this.itemList = list;
    }
}
