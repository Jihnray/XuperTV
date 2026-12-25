package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FavIdData implements Serializable {
    private final List<FavIdDataItem> favoriteList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavIdData copy$default(FavIdData favIdData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = favIdData.favoriteList;
        }
        return favIdData.copy(list);
    }

    public final List<FavIdDataItem> component1() {
        return this.favoriteList;
    }

    public final FavIdData copy(List<FavIdDataItem> list) {
        return new FavIdData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FavIdData) && k.a(this.favoriteList, ((FavIdData) obj).favoriteList);
    }

    public int hashCode() {
        List<FavIdDataItem> list = this.favoriteList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "FavIdData(favoriteList=" + this.favoriteList + ')';
    }

    public final List<FavIdDataItem> getFavoriteList() {
        return this.favoriteList;
    }

    public FavIdData(List<FavIdDataItem> list) {
        this.favoriteList = list;
    }
}
