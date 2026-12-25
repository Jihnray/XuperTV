package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayLiveBean implements Serializable {
    private String channelCode;
    private Integer columnId;
    private String portalCode;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ StartPlayLiveBean copy$default(StartPlayLiveBean startPlayLiveBean, String str, String str2, String str3, String str4, Integer num, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = startPlayLiveBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = startPlayLiveBean.userId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = startPlayLiveBean.portalCode;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = startPlayLiveBean.type;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            num = startPlayLiveBean.columnId;
        }
        Integer num2 = num;
        if ((i & 32) != 0) {
            str5 = startPlayLiveBean.channelCode;
        }
        return startPlayLiveBean.copy(str, str6, str7, str8, num2, str5);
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
        return this.type;
    }

    public final Integer component5() {
        return this.columnId;
    }

    public final String component6() {
        return this.channelCode;
    }

    public final StartPlayLiveBean copy(String str, String str2, String str3, String str4, Integer num, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "type");
        k.f(str5, "channelCode");
        return new StartPlayLiveBean(str, str2, str3, str4, num, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartPlayLiveBean)) {
            return false;
        }
        StartPlayLiveBean startPlayLiveBean = (StartPlayLiveBean) obj;
        return k.a(this.userToken, startPlayLiveBean.userToken) && k.a(this.userId, startPlayLiveBean.userId) && k.a(this.portalCode, startPlayLiveBean.portalCode) && k.a(this.type, startPlayLiveBean.type) && k.a(this.columnId, startPlayLiveBean.columnId) && k.a(this.channelCode, startPlayLiveBean.channelCode);
    }

    public int hashCode() {
        int iHashCode = ((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.type.hashCode()) * 31;
        Integer num = this.columnId;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.channelCode.hashCode();
    }

    public String toString() {
        return "StartPlayLiveBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", type=" + this.type + ", columnId=" + this.columnId + ", channelCode=" + this.channelCode + ')';
    }

    public StartPlayLiveBean(String str, String str2, String str3, String str4, Integer num, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "type");
        k.f(str5, "channelCode");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.type = str4;
        this.columnId = num;
        this.channelCode = str5;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final Integer getColumnId() {
        return this.columnId;
    }

    public final String getPortalCode() {
        return this.portalCode;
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

    public final void setChannelCode(String str) {
        k.f(str, "<set-?>");
        this.channelCode = str;
    }

    public final void setColumnId(Integer num) {
        this.columnId = num;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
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
