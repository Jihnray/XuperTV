package core.request.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FootballMatchBean {
    private String date;
    private String gameId;
    private String match;
    private String portalCode;
    private String userId;
    private String userToken;

    public FootballMatchBean(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "match");
        k.f(str5, "date");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.match = str4;
        this.date = str5;
        this.gameId = str6;
    }

    public static /* synthetic */ FootballMatchBean copy$default(FootballMatchBean footballMatchBean, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = footballMatchBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = footballMatchBean.userId;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = footballMatchBean.portalCode;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = footballMatchBean.match;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = footballMatchBean.date;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = footballMatchBean.gameId;
        }
        return footballMatchBean.copy(str, str7, str8, str9, str10, str6);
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
        return this.date;
    }

    public final String component6() {
        return this.gameId;
    }

    public final FootballMatchBean copy(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "match");
        k.f(str5, "date");
        return new FootballMatchBean(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FootballMatchBean)) {
            return false;
        }
        FootballMatchBean footballMatchBean = (FootballMatchBean) obj;
        return k.a(this.userToken, footballMatchBean.userToken) && k.a(this.userId, footballMatchBean.userId) && k.a(this.portalCode, footballMatchBean.portalCode) && k.a(this.match, footballMatchBean.match) && k.a(this.date, footballMatchBean.date) && k.a(this.gameId, footballMatchBean.gameId);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.match.hashCode()) * 31) + this.date.hashCode()) * 31;
        String str = this.gameId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FootballMatchBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", match=" + this.match + ", date=" + this.date + ", gameId=" + this.gameId + ')';
    }

    public final String getDate() {
        return this.date;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getMatch() {
        return this.match;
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

    public final void setDate(String str) {
        k.f(str, "<set-?>");
        this.date = str;
    }

    public final void setGameId(String str) {
        this.gameId = str;
    }

    public final void setMatch(String str) {
        k.f(str, "<set-?>");
        this.match = str;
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

    public /* synthetic */ FootballMatchBean(String str, String str2, String str3, String str4, String str5, String str6, int i, g gVar) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : str6);
    }
}
