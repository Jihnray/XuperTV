package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ExchangeOrderInfo {
    private String createTime;
    private String exchangeCode;
    private int id;
    private String productName;
    private String updateTime;
    private String userId;
    private String usingTime;

    public static /* synthetic */ ExchangeOrderInfo copy$default(ExchangeOrderInfo exchangeOrderInfo, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = exchangeOrderInfo.id;
        }
        if ((i2 & 2) != 0) {
            str = exchangeOrderInfo.exchangeCode;
        }
        String str7 = str;
        if ((i2 & 4) != 0) {
            str2 = exchangeOrderInfo.productName;
        }
        String str8 = str2;
        if ((i2 & 8) != 0) {
            str3 = exchangeOrderInfo.userId;
        }
        String str9 = str3;
        if ((i2 & 16) != 0) {
            str4 = exchangeOrderInfo.usingTime;
        }
        String str10 = str4;
        if ((i2 & 32) != 0) {
            str5 = exchangeOrderInfo.createTime;
        }
        String str11 = str5;
        if ((i2 & 64) != 0) {
            str6 = exchangeOrderInfo.updateTime;
        }
        return exchangeOrderInfo.copy(i, str7, str8, str9, str10, str11, str6);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.exchangeCode;
    }

    public final String component3() {
        return this.productName;
    }

    public final String component4() {
        return this.userId;
    }

    public final String component5() {
        return this.usingTime;
    }

    public final String component6() {
        return this.createTime;
    }

    public final String component7() {
        return this.updateTime;
    }

    public final ExchangeOrderInfo copy(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "exchangeCode");
        k.f(str2, "productName");
        k.f(str3, "userId");
        k.f(str4, "usingTime");
        k.f(str5, "createTime");
        k.f(str6, "updateTime");
        return new ExchangeOrderInfo(i, str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeOrderInfo)) {
            return false;
        }
        ExchangeOrderInfo exchangeOrderInfo = (ExchangeOrderInfo) obj;
        return this.id == exchangeOrderInfo.id && k.a(this.exchangeCode, exchangeOrderInfo.exchangeCode) && k.a(this.productName, exchangeOrderInfo.productName) && k.a(this.userId, exchangeOrderInfo.userId) && k.a(this.usingTime, exchangeOrderInfo.usingTime) && k.a(this.createTime, exchangeOrderInfo.createTime) && k.a(this.updateTime, exchangeOrderInfo.updateTime);
    }

    public int hashCode() {
        return (((((((((((this.id * 31) + this.exchangeCode.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.usingTime.hashCode()) * 31) + this.createTime.hashCode()) * 31) + this.updateTime.hashCode();
    }

    public String toString() {
        return "ExchangeOrderInfo(id=" + this.id + ", exchangeCode=" + this.exchangeCode + ", productName=" + this.productName + ", userId=" + this.userId + ", usingTime=" + this.usingTime + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ')';
    }

    public ExchangeOrderInfo(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "exchangeCode");
        k.f(str2, "productName");
        k.f(str3, "userId");
        k.f(str4, "usingTime");
        k.f(str5, "createTime");
        k.f(str6, "updateTime");
        this.id = i;
        this.exchangeCode = str;
        this.productName = str2;
        this.userId = str3;
        this.usingTime = str4;
        this.createTime = str5;
        this.updateTime = str6;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getExchangeCode() {
        return this.exchangeCode;
    }

    public final int getId() {
        return this.id;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUsingTime() {
        return this.usingTime;
    }

    public final void setCreateTime(String str) {
        k.f(str, "<set-?>");
        this.createTime = str;
    }

    public final void setExchangeCode(String str) {
        k.f(str, "<set-?>");
        this.exchangeCode = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setProductName(String str) {
        k.f(str, "<set-?>");
        this.productName = str;
    }

    public final void setUpdateTime(String str) {
        k.f(str, "<set-?>");
        this.updateTime = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUsingTime(String str) {
        k.f(str, "<set-?>");
        this.usingTime = str;
    }
}
