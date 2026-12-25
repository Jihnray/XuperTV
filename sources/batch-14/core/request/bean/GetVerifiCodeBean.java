package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetVerifiCodeBean {
    private String areaCode;
    private String phone;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetVerifiCodeBean copy$default(GetVerifiCodeBean getVerifiCodeBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getVerifiCodeBean.phone;
        }
        if ((i & 2) != 0) {
            str2 = getVerifiCodeBean.areaCode;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = getVerifiCodeBean.type;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = getVerifiCodeBean.userToken;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = getVerifiCodeBean.userId;
        }
        return getVerifiCodeBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.phone;
    }

    public final String component2() {
        return this.areaCode;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.userToken;
    }

    public final String component5() {
        return this.userId;
    }

    public final GetVerifiCodeBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "phone");
        k.f(str2, "areaCode");
        k.f(str3, "type");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        return new GetVerifiCodeBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetVerifiCodeBean)) {
            return false;
        }
        GetVerifiCodeBean getVerifiCodeBean = (GetVerifiCodeBean) obj;
        return k.a(this.phone, getVerifiCodeBean.phone) && k.a(this.areaCode, getVerifiCodeBean.areaCode) && k.a(this.type, getVerifiCodeBean.type) && k.a(this.userToken, getVerifiCodeBean.userToken) && k.a(this.userId, getVerifiCodeBean.userId);
    }

    public int hashCode() {
        return (((((((this.phone.hashCode() * 31) + this.areaCode.hashCode()) * 31) + this.type.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "GetVerifiCodeBean(phone=" + this.phone + ", areaCode=" + this.areaCode + ", type=" + this.type + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public GetVerifiCodeBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "phone");
        k.f(str2, "areaCode");
        k.f(str3, "type");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        this.phone = str;
        this.areaCode = str2;
        this.type = str3;
        this.userToken = str4;
        this.userId = str5;
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setAreaCode(String str) {
        k.f(str, "<set-?>");
        this.areaCode = str;
    }

    public final void setPhone(String str) {
        k.f(str, "<set-?>");
        this.phone = str;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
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
