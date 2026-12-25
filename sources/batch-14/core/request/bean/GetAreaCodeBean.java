package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetAreaCodeBean {
    private String userId;
    private String userToken;

    public static /* synthetic */ GetAreaCodeBean copy$default(GetAreaCodeBean getAreaCodeBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getAreaCodeBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = getAreaCodeBean.userId;
        }
        return getAreaCodeBean.copy(str, str2);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final GetAreaCodeBean copy(String str, String str2) {
        return new GetAreaCodeBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAreaCodeBean)) {
            return false;
        }
        GetAreaCodeBean getAreaCodeBean = (GetAreaCodeBean) obj;
        return k.a(this.userToken, getAreaCodeBean.userToken) && k.a(this.userId, getAreaCodeBean.userId);
    }

    public int hashCode() {
        String str = this.userToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GetAreaCodeBean(userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserToken(String str) {
        this.userToken = str;
    }

    public GetAreaCodeBean(String str, String str2) {
        this.userToken = str;
        this.userId = str2;
    }
}
