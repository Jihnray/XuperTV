package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GiftDaysData {
    private ArrayList<FreeProduct> freeProductList;
    private String productCode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GiftDaysData copy$default(GiftDaysData giftDaysData, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = giftDaysData.productCode;
        }
        if ((i & 2) != 0) {
            arrayList = giftDaysData.freeProductList;
        }
        return giftDaysData.copy(str, arrayList);
    }

    public final String component1() {
        return this.productCode;
    }

    public final ArrayList<FreeProduct> component2() {
        return this.freeProductList;
    }

    public final GiftDaysData copy(String str, ArrayList<FreeProduct> arrayList) {
        k.f(str, "productCode");
        k.f(arrayList, "freeProductList");
        return new GiftDaysData(str, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftDaysData)) {
            return false;
        }
        GiftDaysData giftDaysData = (GiftDaysData) obj;
        return k.a(this.productCode, giftDaysData.productCode) && k.a(this.freeProductList, giftDaysData.freeProductList);
    }

    public int hashCode() {
        return (this.productCode.hashCode() * 31) + this.freeProductList.hashCode();
    }

    public String toString() {
        return "GiftDaysData(productCode=" + this.productCode + ", freeProductList=" + this.freeProductList + ')';
    }

    public GiftDaysData(String str, ArrayList<FreeProduct> arrayList) {
        k.f(str, "productCode");
        k.f(arrayList, "freeProductList");
        this.productCode = str;
        this.freeProductList = arrayList;
    }

    public final ArrayList<FreeProduct> getFreeProductList() {
        return this.freeProductList;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final void setFreeProductList(ArrayList<FreeProduct> arrayList) {
        k.f(arrayList, "<set-?>");
        this.freeProductList = arrayList;
    }

    public final void setProductCode(String str) {
        k.f(str, "<set-?>");
        this.productCode = str;
    }
}
