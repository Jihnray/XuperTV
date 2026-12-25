package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BindEmailGiftDaysResult {
    private GiftDaysData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ BindEmailGiftDaysResult copy$default(BindEmailGiftDaysResult bindEmailGiftDaysResult, String str, String str2, GiftDaysData giftDaysData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bindEmailGiftDaysResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = bindEmailGiftDaysResult.errorMessage;
        }
        if ((i & 4) != 0) {
            giftDaysData = bindEmailGiftDaysResult.data;
        }
        return bindEmailGiftDaysResult.copy(str, str2, giftDaysData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GiftDaysData component3() {
        return this.data;
    }

    public final BindEmailGiftDaysResult copy(String str, String str2, GiftDaysData giftDaysData) {
        k.f(str, "returnCode");
        k.f(giftDaysData, "data");
        return new BindEmailGiftDaysResult(str, str2, giftDaysData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindEmailGiftDaysResult)) {
            return false;
        }
        BindEmailGiftDaysResult bindEmailGiftDaysResult = (BindEmailGiftDaysResult) obj;
        return k.a(this.returnCode, bindEmailGiftDaysResult.returnCode) && k.a(this.errorMessage, bindEmailGiftDaysResult.errorMessage) && k.a(this.data, bindEmailGiftDaysResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "BindEmailGiftDaysResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public BindEmailGiftDaysResult(String str, String str2, GiftDaysData giftDaysData) {
        k.f(str, "returnCode");
        k.f(giftDaysData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = giftDaysData;
    }

    public final GiftDaysData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GiftDaysData giftDaysData) {
        k.f(giftDaysData, "<set-?>");
        this.data = giftDaysData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
