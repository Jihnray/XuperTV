package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AllMatchBean {
    private String gameId;
    private String match;
    private int pageSize;
    private String portalCode;
    private String userId;
    private String userToken;

    public static /* synthetic */ AllMatchBean copy$default(AllMatchBean allMatchBean, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = allMatchBean.userToken;
        }
        if ((i2 & 2) != 0) {
            str2 = allMatchBean.userId;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = allMatchBean.portalCode;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = allMatchBean.match;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            str5 = allMatchBean.gameId;
        }
        String str9 = str5;
        if ((i2 & 32) != 0) {
            i = allMatchBean.pageSize;
        }
        return allMatchBean.copy(str, str6, str7, str8, str9, i);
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

    public final String component4() {
        return this.match;
    }

    public final String component5() {
        return this.gameId;
    }

    public final int component6() {
        return this.pageSize;
    }

    public final AllMatchBean copy(String str, String str2, String str3, String str4, String str5, int i) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "match");
        k.f(str5, "gameId");
        return new AllMatchBean(str, str2, str3, str4, str5, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AllMatchBean)) {
            return false;
        }
        AllMatchBean allMatchBean = (AllMatchBean) obj;
        return k.a(this.userToken, allMatchBean.userToken) && k.a(this.userId, allMatchBean.userId) && k.a(this.portalCode, allMatchBean.portalCode) && k.a(this.match, allMatchBean.match) && k.a(this.gameId, allMatchBean.gameId) && this.pageSize == allMatchBean.pageSize;
    }

    public int hashCode() {
        return (((((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.match.hashCode()) * 31) + this.gameId.hashCode()) * 31) + this.pageSize;
    }

    public String toString() {
        return "AllMatchBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", match=" + this.match + ", gameId=" + this.gameId + ", pageSize=" + this.pageSize + ')';
    }

    public AllMatchBean(String str, String str2, String str3, String str4, String str5, int i) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "match");
        k.f(str5, "gameId");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.match = str4;
        this.gameId = str5;
        this.pageSize = i;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getMatch() {
        return this.match;
    }

    public final int getPageSize() {
        return this.pageSize;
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

    public final void setGameId(String str) {
        k.f(str, "<set-?>");
        this.gameId = str;
    }

    public final void setMatch(String str) {
        k.f(str, "<set-?>");
        this.match = str;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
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
