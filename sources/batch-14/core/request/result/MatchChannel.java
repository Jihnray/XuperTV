package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchChannel implements Serializable {
    private String channelCode;
    private String channelName;
    private String country;
    private String epgName;
    private String teamNameA;
    private String teamNameB;

    public static /* synthetic */ MatchChannel copy$default(MatchChannel matchChannel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = matchChannel.channelCode;
        }
        if ((i & 2) != 0) {
            str2 = matchChannel.channelName;
        }
        if ((i & 4) != 0) {
            str3 = matchChannel.epgName;
        }
        if ((i & 8) != 0) {
            str4 = matchChannel.country;
        }
        return matchChannel.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.channelCode;
    }

    public final String component2() {
        return this.channelName;
    }

    public final String component3() {
        return this.epgName;
    }

    public final String component4() {
        return this.country;
    }

    public final MatchChannel copy(String str, String str2, String str3, String str4) {
        k.f(str, "channelCode");
        k.f(str2, "channelName");
        k.f(str4, "country");
        return new MatchChannel(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchChannel)) {
            return false;
        }
        MatchChannel matchChannel = (MatchChannel) obj;
        return k.a(this.channelCode, matchChannel.channelCode) && k.a(this.channelName, matchChannel.channelName) && k.a(this.epgName, matchChannel.epgName) && k.a(this.country, matchChannel.country);
    }

    public int hashCode() {
        int iHashCode = ((this.channelCode.hashCode() * 31) + this.channelName.hashCode()) * 31;
        String str = this.epgName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.country.hashCode();
    }

    public String toString() {
        return "MatchChannel(channelCode=" + this.channelCode + ", channelName=" + this.channelName + ", epgName=" + this.epgName + ", country=" + this.country + ')';
    }

    public MatchChannel(String str, String str2, String str3, String str4) {
        k.f(str, "channelCode");
        k.f(str2, "channelName");
        k.f(str4, "country");
        this.channelCode = str;
        this.channelName = str2;
        this.epgName = str3;
        this.country = str4;
        this.teamNameA = "";
        this.teamNameB = "";
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getEpgName() {
        return this.epgName;
    }

    public final String getTeamNameA() {
        return this.teamNameA;
    }

    public final String getTeamNameB() {
        return this.teamNameB;
    }

    public final void setChannelCode(String str) {
        k.f(str, "<set-?>");
        this.channelCode = str;
    }

    public final void setChannelName(String str) {
        k.f(str, "<set-?>");
        this.channelName = str;
    }

    public final void setCountry(String str) {
        k.f(str, "<set-?>");
        this.country = str;
    }

    public final void setEpgName(String str) {
        this.epgName = str;
    }

    public final void setTeamNameA(String str) {
        k.f(str, "<set-?>");
        this.teamNameA = str;
    }

    public final void setTeamNameB(String str) {
        k.f(str, "<set-?>");
        this.teamNameB = str;
    }
}
