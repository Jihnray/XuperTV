package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShelveMatchBean {
    private String portalCode;
    private String userId;
    private String userToken;

    public static /* synthetic */ ShelveMatchBean copy$default(ShelveMatchBean shelveMatchBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shelveMatchBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = shelveMatchBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = shelveMatchBean.portalCode;
        }
        return shelveMatchBean.copy(str, str2, str3);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.portalCode;
    }

    public final ShelveMatchBean copy(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        return new ShelveMatchBean(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelveMatchBean)) {
            return false;
        }
        ShelveMatchBean shelveMatchBean = (ShelveMatchBean) obj;
        return k.a(this.userToken, shelveMatchBean.userToken) && k.a(this.userId, shelveMatchBean.userId) && k.a(this.portalCode, shelveMatchBean.portalCode);
    }

    public int hashCode() {
        return (((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode();
    }

    public String toString() {
        return "ShelveMatchBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ')';
    }

    public ShelveMatchBean(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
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
