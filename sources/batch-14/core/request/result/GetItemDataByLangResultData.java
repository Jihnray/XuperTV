package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetItemDataByLangResultData implements Serializable {
    private AssetDataByLang assetData;

    public static /* synthetic */ GetItemDataByLangResultData copy$default(GetItemDataByLangResultData getItemDataByLangResultData, AssetDataByLang assetDataByLang, int i, Object obj) {
        if ((i & 1) != 0) {
            assetDataByLang = getItemDataByLangResultData.assetData;
        }
        return getItemDataByLangResultData.copy(assetDataByLang);
    }

    public final AssetDataByLang component1() {
        return this.assetData;
    }

    public final GetItemDataByLangResultData copy(AssetDataByLang assetDataByLang) {
        return new GetItemDataByLangResultData(assetDataByLang);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetItemDataByLangResultData) && k.a(this.assetData, ((GetItemDataByLangResultData) obj).assetData);
    }

    public int hashCode() {
        AssetDataByLang assetDataByLang = this.assetData;
        if (assetDataByLang == null) {
            return 0;
        }
        return assetDataByLang.hashCode();
    }

    public String toString() {
        return "GetItemDataByLangResultData(assetData=" + this.assetData + ')';
    }

    public final AssetDataByLang getAssetData() {
        return this.assetData;
    }

    public final void setAssetData(AssetDataByLang assetDataByLang) {
        this.assetData = assetDataByLang;
    }

    public GetItemDataByLangResultData(AssetDataByLang assetDataByLang) {
        this.assetData = assetDataByLang;
    }
}
