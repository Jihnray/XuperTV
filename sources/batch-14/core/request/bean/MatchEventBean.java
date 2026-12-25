package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchEventBean {
    private String gameId;
    private String portalCode;
    private String userId;
    private String userToken;

    public static /* synthetic */ MatchEventBean copy$default(MatchEventBean matchEventBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = matchEventBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = matchEventBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = matchEventBean.portalCode;
        }
        if ((i & 8) != 0) {
            str4 = matchEventBean.gameId;
        }
        return matchEventBean.copy(str, str2, str3, str4);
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
        return this.gameId;
    }

    public final MatchEventBean copy(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "gameId");
        return new MatchEventBean(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchEventBean)) {
            return false;
        }
        MatchEventBean matchEventBean = (MatchEventBean) obj;
        return k.a(this.userToken, matchEventBean.userToken) && k.a(this.userId, matchEventBean.userId) && k.a(this.portalCode, matchEventBean.portalCode) && k.a(this.gameId, matchEventBean.gameId);
    }

    public int hashCode() {
        return (((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.gameId.hashCode();
    }

    public String toString() {
        return "MatchEventBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", gameId=" + this.gameId + ')';
    }

    public MatchEventBean(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "gameId");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.gameId = str4;
    }

    public final String getGameId() {
        return this.gameId;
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
