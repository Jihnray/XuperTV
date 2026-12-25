package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class OrderInfo {
    private String amountLocal;
    private int authorizedDays;
    private String createTime;
    private String currencyLocal;
    private int id;
    private String mode;
    private String orderId;
    private String packagePlanName;
    private int packageType;
    private String payStatus;
    private int payType;
    private String paymentAmount;
    private String paymentCurrency;
    private String paymentTime;
    private String state;
    private String transactionId;

    public OrderInfo(int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, String str7, String str8, String str9, int i4, String str10, String str11, String str12) {
        k.f(str, "orderId");
        k.f(str2, "transactionId");
        k.f(str3, "packagePlanName");
        k.f(str4, "paymentAmount");
        k.f(str5, "paymentCurrency");
        k.f(str8, "paymentTime");
        k.f(str9, "createTime");
        k.f(str10, "state");
        k.f(str11, "payStatus");
        k.f(str12, "mode");
        this.id = i;
        this.orderId = str;
        this.transactionId = str2;
        this.packageType = i2;
        this.packagePlanName = str3;
        this.authorizedDays = i3;
        this.paymentAmount = str4;
        this.paymentCurrency = str5;
        this.amountLocal = str6;
        this.currencyLocal = str7;
        this.paymentTime = str8;
        this.createTime = str9;
        this.payType = i4;
        this.state = str10;
        this.payStatus = str11;
        this.mode = str12;
    }

    public final int component1() {
        return this.id;
    }

    public final String component10() {
        return this.currencyLocal;
    }

    public final String component11() {
        return this.paymentTime;
    }

    public final String component12() {
        return this.createTime;
    }

    public final int component13() {
        return this.payType;
    }

    public final String component14() {
        return this.state;
    }

    public final String component15() {
        return this.payStatus;
    }

    public final String component16() {
        return this.mode;
    }

    public final String component2() {
        return this.orderId;
    }

    public final String component3() {
        return this.transactionId;
    }

    public final int component4() {
        return this.packageType;
    }

    public final String component5() {
        return this.packagePlanName;
    }

    public final int component6() {
        return this.authorizedDays;
    }

    public final String component7() {
        return this.paymentAmount;
    }

    public final String component8() {
        return this.paymentCurrency;
    }

    public final String component9() {
        return this.amountLocal;
    }

    public final OrderInfo copy(int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, String str7, String str8, String str9, int i4, String str10, String str11, String str12) {
        k.f(str, "orderId");
        k.f(str2, "transactionId");
        k.f(str3, "packagePlanName");
        k.f(str4, "paymentAmount");
        k.f(str5, "paymentCurrency");
        k.f(str8, "paymentTime");
        k.f(str9, "createTime");
        k.f(str10, "state");
        k.f(str11, "payStatus");
        k.f(str12, "mode");
        return new OrderInfo(i, str, str2, i2, str3, i3, str4, str5, str6, str7, str8, str9, i4, str10, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderInfo)) {
            return false;
        }
        OrderInfo orderInfo = (OrderInfo) obj;
        return this.id == orderInfo.id && k.a(this.orderId, orderInfo.orderId) && k.a(this.transactionId, orderInfo.transactionId) && this.packageType == orderInfo.packageType && k.a(this.packagePlanName, orderInfo.packagePlanName) && this.authorizedDays == orderInfo.authorizedDays && k.a(this.paymentAmount, orderInfo.paymentAmount) && k.a(this.paymentCurrency, orderInfo.paymentCurrency) && k.a(this.amountLocal, orderInfo.amountLocal) && k.a(this.currencyLocal, orderInfo.currencyLocal) && k.a(this.paymentTime, orderInfo.paymentTime) && k.a(this.createTime, orderInfo.createTime) && this.payType == orderInfo.payType && k.a(this.state, orderInfo.state) && k.a(this.payStatus, orderInfo.payStatus) && k.a(this.mode, orderInfo.mode);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.id * 31) + this.orderId.hashCode()) * 31) + this.transactionId.hashCode()) * 31) + this.packageType) * 31) + this.packagePlanName.hashCode()) * 31) + this.authorizedDays) * 31) + this.paymentAmount.hashCode()) * 31) + this.paymentCurrency.hashCode()) * 31;
        String str = this.amountLocal;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currencyLocal;
        return ((((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.paymentTime.hashCode()) * 31) + this.createTime.hashCode()) * 31) + this.payType) * 31) + this.state.hashCode()) * 31) + this.payStatus.hashCode()) * 31) + this.mode.hashCode();
    }

    public String toString() {
        return "OrderInfo(id=" + this.id + ", orderId=" + this.orderId + ", transactionId=" + this.transactionId + ", packageType=" + this.packageType + ", packagePlanName=" + this.packagePlanName + ", authorizedDays=" + this.authorizedDays + ", paymentAmount=" + this.paymentAmount + ", paymentCurrency=" + this.paymentCurrency + ", amountLocal=" + this.amountLocal + ", currencyLocal=" + this.currencyLocal + ", paymentTime=" + this.paymentTime + ", createTime=" + this.createTime + ", payType=" + this.payType + ", state=" + this.state + ", payStatus=" + this.payStatus + ", mode=" + this.mode + ')';
    }

    public final String getAmountLocal() {
        return this.amountLocal;
    }

    public final int getAuthorizedDays() {
        return this.authorizedDays;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getCurrencyLocal() {
        return this.currencyLocal;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPackagePlanName() {
        return this.packagePlanName;
    }

    public final int getPackageType() {
        return this.packageType;
    }

    public final String getPayStatus() {
        return this.payStatus;
    }

    public final int getPayType() {
        return this.payType;
    }

    public final String getPaymentAmount() {
        return this.paymentAmount;
    }

    public final String getPaymentCurrency() {
        return this.paymentCurrency;
    }

    public final String getPaymentTime() {
        return this.paymentTime;
    }

    public final String getState() {
        return this.state;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public final void setAmountLocal(String str) {
        this.amountLocal = str;
    }

    public final void setAuthorizedDays(int i) {
        this.authorizedDays = i;
    }

    public final void setCreateTime(String str) {
        k.f(str, "<set-?>");
        this.createTime = str;
    }

    public final void setCurrencyLocal(String str) {
        this.currencyLocal = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setMode(String str) {
        k.f(str, "<set-?>");
        this.mode = str;
    }

    public final void setOrderId(String str) {
        k.f(str, "<set-?>");
        this.orderId = str;
    }

    public final void setPackagePlanName(String str) {
        k.f(str, "<set-?>");
        this.packagePlanName = str;
    }

    public final void setPackageType(int i) {
        this.packageType = i;
    }

    public final void setPayStatus(String str) {
        k.f(str, "<set-?>");
        this.payStatus = str;
    }

    public final void setPayType(int i) {
        this.payType = i;
    }

    public final void setPaymentAmount(String str) {
        k.f(str, "<set-?>");
        this.paymentAmount = str;
    }

    public final void setPaymentCurrency(String str) {
        k.f(str, "<set-?>");
        this.paymentCurrency = str;
    }

    public final void setPaymentTime(String str) {
        k.f(str, "<set-?>");
        this.paymentTime = str;
    }

    public final void setState(String str) {
        k.f(str, "<set-?>");
        this.state = str;
    }

    public final void setTransactionId(String str) {
        k.f(str, "<set-?>");
        this.transactionId = str;
    }
}
