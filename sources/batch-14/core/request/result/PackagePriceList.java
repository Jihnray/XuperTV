package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PackagePriceList implements Serializable {
    private String packageCode;
    private String packageName;
    private Float price;

    public static /* synthetic */ PackagePriceList copy$default(PackagePriceList packagePriceList, String str, String str2, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = packagePriceList.packageCode;
        }
        if ((i & 2) != 0) {
            str2 = packagePriceList.packageName;
        }
        if ((i & 4) != 0) {
            f = packagePriceList.price;
        }
        return packagePriceList.copy(str, str2, f);
    }

    public final String component1() {
        return this.packageCode;
    }

    public final String component2() {
        return this.packageName;
    }

    public final Float component3() {
        return this.price;
    }

    public final PackagePriceList copy(String str, String str2, Float f) {
        return new PackagePriceList(str, str2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackagePriceList)) {
            return false;
        }
        PackagePriceList packagePriceList = (PackagePriceList) obj;
        return k.a(this.packageCode, packagePriceList.packageCode) && k.a(this.packageName, packagePriceList.packageName) && k.a(this.price, packagePriceList.price);
    }

    public int hashCode() {
        String str = this.packageCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.packageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.price;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "PackagePriceList(packageCode=" + this.packageCode + ", packageName=" + this.packageName + ", price=" + this.price + ')';
    }

    public final String getPackageCode() {
        return this.packageCode;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final void setPackageCode(String str) {
        this.packageCode = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPrice(Float f) {
        this.price = f;
    }

    public PackagePriceList(String str, String str2, Float f) {
        this.packageCode = str;
        this.packageName = str2;
        this.price = f;
    }
}
