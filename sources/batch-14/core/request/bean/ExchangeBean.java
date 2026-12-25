package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ExchangeBean implements Serializable {
    private String exchangeCode;
    private String portalCode;
    private String userId;
    private String userToken;

    public static /* synthetic */ ExchangeBean copy$default(ExchangeBean exchangeBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exchangeBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = exchangeBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = exchangeBean.exchangeCode;
        }
        if ((i & 8) != 0) {
            str4 = exchangeBean.portalCode;
        }
        return exchangeBean.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.exchangeCode;
    }

    public final String component4() {
        return this.portalCode;
    }

    public final ExchangeBean copy(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "exchangeCode");
        k.f(str4, "portalCode");
        return new ExchangeBean(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeBean)) {
            return false;
        }
        ExchangeBean exchangeBean = (ExchangeBean) obj;
        return k.a(this.userToken, exchangeBean.userToken) && k.a(this.userId, exchangeBean.userId) && k.a(this.exchangeCode, exchangeBean.exchangeCode) && k.a(this.portalCode, exchangeBean.portalCode);
    }

    public int hashCode() {
        return (((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.exchangeCode.hashCode()) * 31) + this.portalCode.hashCode();
    }

    public String toString() {
        return "ExchangeBean(userToken=" + this.userToken + ", userId=" + this.userId + ", exchangeCode=" + this.exchangeCode + ", portalCode=" + this.portalCode + ')';
    }

    public ExchangeBean(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "exchangeCode");
        k.f(str4, "portalCode");
        this.userToken = str;
        this.userId = str2;
        this.exchangeCode = str3;
        this.portalCode = str4;
    }

    public final String getExchangeCode() {
        return this.exchangeCode;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setExchangeCode(String str) {
        k.f(str, "<set-?>");
        this.exchangeCode = str;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }
}
