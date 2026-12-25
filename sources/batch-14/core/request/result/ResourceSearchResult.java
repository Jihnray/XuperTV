package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ResourceSearchResult {
    private List<AssetList> resourceList;
    private int totalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResourceSearchResult copy$default(ResourceSearchResult resourceSearchResult, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = resourceSearchResult.totalSize;
        }
        if ((i2 & 2) != 0) {
            list = resourceSearchResult.resourceList;
        }
        return resourceSearchResult.copy(i, list);
    }

    public final int component1() {
        return this.totalSize;
    }

    public final List<AssetList> component2() {
        return this.resourceList;
    }

    public final ResourceSearchResult copy(int i, List<AssetList> list) {
        return new ResourceSearchResult(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceSearchResult)) {
            return false;
        }
        ResourceSearchResult resourceSearchResult = (ResourceSearchResult) obj;
        return this.totalSize == resourceSearchResult.totalSize && k.a(this.resourceList, resourceSearchResult.resourceList);
    }

    public int hashCode() {
        int i = this.totalSize * 31;
        List<AssetList> list = this.resourceList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ResourceSearchResult(totalSize=" + this.totalSize + ", resourceList=" + this.resourceList + ')';
    }

    public final List<AssetList> getResourceList() {
        return this.resourceList;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public final void setResourceList(List<AssetList> list) {
        this.resourceList = list;
    }

    public final void setTotalSize(int i) {
        this.totalSize = i;
    }

    public ResourceSearchResult(int i, List<AssetList> list) {
        this.totalSize = i;
        this.resourceList = list;
    }
}
