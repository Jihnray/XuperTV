package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SubscribeListData {
    private int favoriteListTotalSize;
    private ArrayList<SubscribeData> subscribeList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscribeListData copy$default(SubscribeListData subscribeListData, int i, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = subscribeListData.favoriteListTotalSize;
        }
        if ((i2 & 2) != 0) {
            arrayList = subscribeListData.subscribeList;
        }
        return subscribeListData.copy(i, arrayList);
    }

    public final int component1() {
        return this.favoriteListTotalSize;
    }

    public final ArrayList<SubscribeData> component2() {
        return this.subscribeList;
    }

    public final SubscribeListData copy(int i, ArrayList<SubscribeData> arrayList) {
        return new SubscribeListData(i, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeListData)) {
            return false;
        }
        SubscribeListData subscribeListData = (SubscribeListData) obj;
        return this.favoriteListTotalSize == subscribeListData.favoriteListTotalSize && k.a(this.subscribeList, subscribeListData.subscribeList);
    }

    public int hashCode() {
        int i = this.favoriteListTotalSize * 31;
        ArrayList<SubscribeData> arrayList = this.subscribeList;
        return i + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public String toString() {
        return "SubscribeListData(favoriteListTotalSize=" + this.favoriteListTotalSize + ", subscribeList=" + this.subscribeList + ')';
    }

    public final int getFavoriteListTotalSize() {
        return this.favoriteListTotalSize;
    }

    public final ArrayList<SubscribeData> getSubscribeList() {
        return this.subscribeList;
    }

    public final void setFavoriteListTotalSize(int i) {
        this.favoriteListTotalSize = i;
    }

    public final void setSubscribeList(ArrayList<SubscribeData> arrayList) {
        this.subscribeList = arrayList;
    }

    public SubscribeListData(int i, ArrayList<SubscribeData> arrayList) {
        this.favoriteListTotalSize = i;
        this.subscribeList = arrayList;
    }
}
