package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetFavoritesResultData implements Serializable {
    private List<FavoriteList> favoriteList;
    private int favoriteListTotalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetFavoritesResultData copy$default(GetFavoritesResultData getFavoritesResultData, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = getFavoritesResultData.favoriteList;
        }
        if ((i2 & 2) != 0) {
            i = getFavoritesResultData.favoriteListTotalSize;
        }
        return getFavoritesResultData.copy(list, i);
    }

    public final List<FavoriteList> component1() {
        return this.favoriteList;
    }

    public final int component2() {
        return this.favoriteListTotalSize;
    }

    public final GetFavoritesResultData copy(List<FavoriteList> list, int i) {
        return new GetFavoritesResultData(list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetFavoritesResultData)) {
            return false;
        }
        GetFavoritesResultData getFavoritesResultData = (GetFavoritesResultData) obj;
        return k.a(this.favoriteList, getFavoritesResultData.favoriteList) && this.favoriteListTotalSize == getFavoritesResultData.favoriteListTotalSize;
    }

    public int hashCode() {
        List<FavoriteList> list = this.favoriteList;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.favoriteListTotalSize;
    }

    public String toString() {
        return "GetFavoritesResultData(favoriteList=" + this.favoriteList + ", favoriteListTotalSize=" + this.favoriteListTotalSize + ')';
    }

    public final List<FavoriteList> getFavoriteList() {
        return this.favoriteList;
    }

    public final int getFavoriteListTotalSize() {
        return this.favoriteListTotalSize;
    }

    public final void setFavoriteList(List<FavoriteList> list) {
        this.favoriteList = list;
    }

    public final void setFavoriteListTotalSize(int i) {
        this.favoriteListTotalSize = i;
    }

    public GetFavoritesResultData(List<FavoriteList> list, int i) {
        this.favoriteList = list;
        this.favoriteListTotalSize = i;
    }
}
