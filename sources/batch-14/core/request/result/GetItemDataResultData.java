package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetItemDataResultData implements Serializable {
    private AssetData assetData;

    public static /* synthetic */ GetItemDataResultData copy$default(GetItemDataResultData getItemDataResultData, AssetData assetData, int i, Object obj) {
        if ((i & 1) != 0) {
            assetData = getItemDataResultData.assetData;
        }
        return getItemDataResultData.copy(assetData);
    }

    public final AssetData component1() {
        return this.assetData;
    }

    public final GetItemDataResultData copy(AssetData assetData) {
        return new GetItemDataResultData(assetData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetItemDataResultData) && k.a(this.assetData, ((GetItemDataResultData) obj).assetData);
    }

    public int hashCode() {
        AssetData assetData = this.assetData;
        if (assetData == null) {
            return 0;
        }
        return assetData.hashCode();
    }

    public String toString() {
        return "GetItemDataResultData(assetData=" + this.assetData + ')';
    }

    public final AssetData getAssetData() {
        return this.assetData;
    }

    public final void setAssetData(AssetData assetData) {
        this.assetData = assetData;
    }

    public GetItemDataResultData(AssetData assetData) {
        this.assetData = assetData;
    }
}
