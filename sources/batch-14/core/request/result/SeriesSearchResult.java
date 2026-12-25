package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SeriesSearchResult {
    private List<AssetList> seriesList;
    private int totalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeriesSearchResult copy$default(SeriesSearchResult seriesSearchResult, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = seriesSearchResult.totalSize;
        }
        if ((i2 & 2) != 0) {
            list = seriesSearchResult.seriesList;
        }
        return seriesSearchResult.copy(i, list);
    }

    public final int component1() {
        return this.totalSize;
    }

    public final List<AssetList> component2() {
        return this.seriesList;
    }

    public final SeriesSearchResult copy(int i, List<AssetList> list) {
        return new SeriesSearchResult(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeriesSearchResult)) {
            return false;
        }
        SeriesSearchResult seriesSearchResult = (SeriesSearchResult) obj;
        return this.totalSize == seriesSearchResult.totalSize && k.a(this.seriesList, seriesSearchResult.seriesList);
    }

    public int hashCode() {
        int i = this.totalSize * 31;
        List<AssetList> list = this.seriesList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "SeriesSearchResult(totalSize=" + this.totalSize + ", seriesList=" + this.seriesList + ')';
    }

    public final List<AssetList> getSeriesList() {
        return this.seriesList;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public final void setSeriesList(List<AssetList> list) {
        this.seriesList = list;
    }

    public final void setTotalSize(int i) {
        this.totalSize = i;
    }

    public SeriesSearchResult(int i, List<AssetList> list) {
        this.totalSize = i;
        this.seriesList = list;
    }
}
