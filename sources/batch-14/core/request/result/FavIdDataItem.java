package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FavIdDataItem {
    private String contentId;
    private int favoriteId;

    public static /* synthetic */ FavIdDataItem copy$default(FavIdDataItem favIdDataItem, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = favIdDataItem.contentId;
        }
        if ((i2 & 2) != 0) {
            i = favIdDataItem.favoriteId;
        }
        return favIdDataItem.copy(str, i);
    }

    public final String component1() {
        return this.contentId;
    }

    public final int component2() {
        return this.favoriteId;
    }

    public final FavIdDataItem copy(String str, int i) {
        return new FavIdDataItem(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FavIdDataItem)) {
            return false;
        }
        FavIdDataItem favIdDataItem = (FavIdDataItem) obj;
        return k.a(this.contentId, favIdDataItem.contentId) && this.favoriteId == favIdDataItem.favoriteId;
    }

    public int hashCode() {
        String str = this.contentId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.favoriteId;
    }

    public String toString() {
        return "FavIdDataItem(contentId=" + this.contentId + ", favoriteId=" + this.favoriteId + ')';
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final int getFavoriteId() {
        return this.favoriteId;
    }

    public final void setContentId(String str) {
        this.contentId = str;
    }

    public final void setFavoriteId(int i) {
        this.favoriteId = i;
    }

    public FavIdDataItem(String str, int i) {
        this.contentId = str;
        this.favoriteId = i;
    }
}
