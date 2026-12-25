package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TeamEvent implements Serializable {
    private String eventName;
    private String eventTime;
    private String eventType;

    public static /* synthetic */ TeamEvent copy$default(TeamEvent teamEvent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = teamEvent.eventType;
        }
        if ((i & 2) != 0) {
            str2 = teamEvent.eventName;
        }
        if ((i & 4) != 0) {
            str3 = teamEvent.eventTime;
        }
        return teamEvent.copy(str, str2, str3);
    }

    public final String component1() {
        return this.eventType;
    }

    public final String component2() {
        return this.eventName;
    }

    public final String component3() {
        return this.eventTime;
    }

    public final TeamEvent copy(String str, String str2, String str3) {
        k.f(str2, "eventName");
        k.f(str3, "eventTime");
        return new TeamEvent(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeamEvent)) {
            return false;
        }
        TeamEvent teamEvent = (TeamEvent) obj;
        return k.a(this.eventType, teamEvent.eventType) && k.a(this.eventName, teamEvent.eventName) && k.a(this.eventTime, teamEvent.eventTime);
    }

    public int hashCode() {
        String str = this.eventType;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.eventTime.hashCode();
    }

    public String toString() {
        return "TeamEvent(eventType=" + this.eventType + ", eventName=" + this.eventName + ", eventTime=" + this.eventTime + ')';
    }

    public TeamEvent(String str, String str2, String str3) {
        k.f(str2, "eventName");
        k.f(str3, "eventTime");
        this.eventType = str;
        this.eventName = str2;
        this.eventTime = str3;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getEventTime() {
        return this.eventTime;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final void setEventName(String str) {
        k.f(str, "<set-?>");
        this.eventName = str;
    }

    public final void setEventTime(String str) {
        k.f(str, "<set-?>");
        this.eventTime = str;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }
}
