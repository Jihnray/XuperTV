package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShelveMatch {
    private String isLocal;
    private String logo;
    private String matchAliasName;
    private String matchId;
    private String matchName;

    public static /* synthetic */ ShelveMatch copy$default(ShelveMatch shelveMatch, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shelveMatch.matchName;
        }
        if ((i & 2) != 0) {
            str2 = shelveMatch.matchId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = shelveMatch.logo;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = shelveMatch.matchAliasName;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = shelveMatch.isLocal;
        }
        return shelveMatch.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.matchName;
    }

    public final String component2() {
        return this.matchId;
    }

    public final String component3() {
        return this.logo;
    }

    public final String component4() {
        return this.matchAliasName;
    }

    public final String component5() {
        return this.isLocal;
    }

    public final ShelveMatch copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str2, "matchId");
        return new ShelveMatch(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelveMatch)) {
            return false;
        }
        ShelveMatch shelveMatch = (ShelveMatch) obj;
        return k.a(this.matchName, shelveMatch.matchName) && k.a(this.matchId, shelveMatch.matchId) && k.a(this.logo, shelveMatch.logo) && k.a(this.matchAliasName, shelveMatch.matchAliasName) && k.a(this.isLocal, shelveMatch.isLocal);
    }

    public int hashCode() {
        String str = this.matchName;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.matchId.hashCode()) * 31;
        String str2 = this.logo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.matchAliasName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.isLocal;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ShelveMatch(matchName=" + this.matchName + ", matchId=" + this.matchId + ", logo=" + this.logo + ", matchAliasName=" + this.matchAliasName + ", isLocal=" + this.isLocal + ')';
    }

    public ShelveMatch(String str, String str2, String str3, String str4, String str5) {
        k.f(str2, "matchId");
        this.matchName = str;
        this.matchId = str2;
        this.logo = str3;
        this.matchAliasName = str4;
        this.isLocal = str5;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getMatchAliasName() {
        return this.matchAliasName;
    }

    public final String getMatchId() {
        return this.matchId;
    }

    public final String getMatchName() {
        return this.matchName;
    }

    public final String isLocal() {
        return this.isLocal;
    }

    public final void setLocal(String str) {
        this.isLocal = str;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setMatchAliasName(String str) {
        this.matchAliasName = str;
    }

    public final void setMatchId(String str) {
        k.f(str, "<set-?>");
        this.matchId = str;
    }

    public final void setMatchName(String str) {
        this.matchName = str;
    }
}
