package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FreeProduct {
    private int preAuthDays;
    private String productCode;
    private String productName;

    public static /* synthetic */ FreeProduct copy$default(FreeProduct freeProduct, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = freeProduct.productCode;
        }
        if ((i2 & 2) != 0) {
            i = freeProduct.preAuthDays;
        }
        if ((i2 & 4) != 0) {
            str2 = freeProduct.productName;
        }
        return freeProduct.copy(str, i, str2);
    }

    public final String component1() {
        return this.productCode;
    }

    public final int component2() {
        return this.preAuthDays;
    }

    public final String component3() {
        return this.productName;
    }

    public final FreeProduct copy(String str, int i, String str2) {
        k.f(str, "productCode");
        k.f(str2, "productName");
        return new FreeProduct(str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreeProduct)) {
            return false;
        }
        FreeProduct freeProduct = (FreeProduct) obj;
        return k.a(this.productCode, freeProduct.productCode) && this.preAuthDays == freeProduct.preAuthDays && k.a(this.productName, freeProduct.productName);
    }

    public int hashCode() {
        return (((this.productCode.hashCode() * 31) + this.preAuthDays) * 31) + this.productName.hashCode();
    }

    public String toString() {
        return "FreeProduct(productCode=" + this.productCode + ", preAuthDays=" + this.preAuthDays + ", productName=" + this.productName + ')';
    }

    public FreeProduct(String str, int i, String str2) {
        k.f(str, "productCode");
        k.f(str2, "productName");
        this.productCode = str;
        this.preAuthDays = i;
        this.productName = str2;
    }

    public final int getPreAuthDays() {
        return this.preAuthDays;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final void setPreAuthDays(int i) {
        this.preAuthDays = i;
    }

    public final void setProductCode(String str) {
        k.f(str, "<set-?>");
        this.productCode = str;
    }

    public final void setProductName(String str) {
        k.f(str, "<set-?>");
        this.productName = str;
    }
}
