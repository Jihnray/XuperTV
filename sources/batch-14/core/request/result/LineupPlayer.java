package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LineupPlayer {
    private String icon;
    private String name;
    private String number;
    private int playerId;

    public static /* synthetic */ LineupPlayer copy$default(LineupPlayer lineupPlayer, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lineupPlayer.playerId;
        }
        if ((i2 & 2) != 0) {
            str = lineupPlayer.name;
        }
        if ((i2 & 4) != 0) {
            str2 = lineupPlayer.icon;
        }
        if ((i2 & 8) != 0) {
            str3 = lineupPlayer.number;
        }
        return lineupPlayer.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.playerId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.icon;
    }

    public final String component4() {
        return this.number;
    }

    public final LineupPlayer copy(int i, String str, String str2, String str3) {
        k.f(str, "name");
        k.f(str3, "number");
        return new LineupPlayer(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineupPlayer)) {
            return false;
        }
        LineupPlayer lineupPlayer = (LineupPlayer) obj;
        return this.playerId == lineupPlayer.playerId && k.a(this.name, lineupPlayer.name) && k.a(this.icon, lineupPlayer.icon) && k.a(this.number, lineupPlayer.number);
    }

    public int hashCode() {
        int iHashCode = ((this.playerId * 31) + this.name.hashCode()) * 31;
        String str = this.icon;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.number.hashCode();
    }

    public String toString() {
        return "LineupPlayer(playerId=" + this.playerId + ", name=" + this.name + ", icon=" + this.icon + ", number=" + this.number + ')';
    }

    public LineupPlayer(int i, String str, String str2, String str3) {
        k.f(str, "name");
        k.f(str3, "number");
        this.playerId = i;
        this.name = str;
        this.icon = str2;
        this.number = str3;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNumber() {
        return this.number;
    }

    public final int getPlayerId() {
        return this.playerId;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setNumber(String str) {
        k.f(str, "<set-?>");
        this.number = str;
    }

    public final void setPlayerId(int i) {
        this.playerId = i;
    }
}
