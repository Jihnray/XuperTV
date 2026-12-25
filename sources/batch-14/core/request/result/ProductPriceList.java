package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ProductPriceList implements Serializable {
    private String chargeType;
    private Float price;
    private String productCode;
    private String productName;

    public static /* synthetic */ ProductPriceList copy$default(ProductPriceList productPriceList, String str, String str2, String str3, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productPriceList.productCode;
        }
        if ((i & 2) != 0) {
            str2 = productPriceList.productName;
        }
        if ((i & 4) != 0) {
            str3 = productPriceList.chargeType;
        }
        if ((i & 8) != 0) {
            f = productPriceList.price;
        }
        return productPriceList.copy(str, str2, str3, f);
    }

    public final String component1() {
        return this.productCode;
    }

    public final String component2() {
        return this.productName;
    }

    public final String component3() {
        return this.chargeType;
    }

    public final Float component4() {
        return this.price;
    }

    public final ProductPriceList copy(String str, String str2, String str3, Float f) {
        return new ProductPriceList(str, str2, str3, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPriceList)) {
            return false;
        }
        ProductPriceList productPriceList = (ProductPriceList) obj;
        return k.a(this.productCode, productPriceList.productCode) && k.a(this.productName, productPriceList.productName) && k.a(this.chargeType, productPriceList.chargeType) && k.a(this.price, productPriceList.price);
    }

    public int hashCode() {
        String str = this.productCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chargeType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.price;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "ProductPriceList(productCode=" + this.productCode + ", productName=" + this.productName + ", chargeType=" + this.chargeType + ", price=" + this.price + ')';
    }

    public final String getChargeType() {
        return this.chargeType;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final void setChargeType(String str) {
        this.chargeType = str;
    }

    public final void setPrice(Float f) {
        this.price = f;
    }

    public final void setProductCode(String str) {
        this.productCode = str;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public ProductPriceList(String str, String str2, String str3, Float f) {
        this.productCode = str;
        this.productName = str2;
        this.chargeType = str3;
        this.price = f;
    }
}
