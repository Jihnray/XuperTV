package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AssetDataByLang {
    private String description;
    private String name;
    private String tags;
    private String viewpoint;

    public static /* synthetic */ AssetDataByLang copy$default(AssetDataByLang assetDataByLang, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = assetDataByLang.name;
        }
        if ((i & 2) != 0) {
            str2 = assetDataByLang.viewpoint;
        }
        if ((i & 4) != 0) {
            str3 = assetDataByLang.tags;
        }
        if ((i & 8) != 0) {
            str4 = assetDataByLang.description;
        }
        return assetDataByLang.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.viewpoint;
    }

    public final String component3() {
        return this.tags;
    }

    public final String component4() {
        return this.description;
    }

    public final AssetDataByLang copy(String str, String str2, String str3, String str4) {
        return new AssetDataByLang(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AssetDataByLang)) {
            return false;
        }
        AssetDataByLang assetDataByLang = (AssetDataByLang) obj;
        return k.a(this.name, assetDataByLang.name) && k.a(this.viewpoint, assetDataByLang.viewpoint) && k.a(this.tags, assetDataByLang.tags) && k.a(this.description, assetDataByLang.description);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.viewpoint;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tags;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "AssetDataByLang(name=" + this.name + ", viewpoint=" + this.viewpoint + ", tags=" + this.tags + ", description=" + this.description + ')';
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTags() {
        return this.tags;
    }

    public final String getViewpoint() {
        return this.viewpoint;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setTags(String str) {
        this.tags = str;
    }

    public final void setViewpoint(String str) {
        this.viewpoint = str;
    }

    public AssetDataByLang(String str, String str2, String str3, String str4) {
        this.name = str;
        this.viewpoint = str2;
        this.tags = str3;
        this.description = str4;
    }
}
