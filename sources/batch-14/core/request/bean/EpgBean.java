package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class EpgBean {
    private String channelCode;
    private int columnId;
    private String portalCode;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ EpgBean copy$default(EpgBean epgBean, String str, String str2, int i, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = epgBean.portalCode;
        }
        if ((i2 & 2) != 0) {
            str2 = epgBean.channelCode;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            i = epgBean.columnId;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str3 = epgBean.type;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = epgBean.userToken;
        }
        String str8 = str4;
        if ((i2 & 32) != 0) {
            str5 = epgBean.userId;
        }
        return epgBean.copy(str, str6, i3, str7, str8, str5);
    }

    public final String component1() {
        return this.portalCode;
    }

    public final String component2() {
        return this.channelCode;
    }

    public final int component3() {
        return this.columnId;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.userToken;
    }

    public final String component6() {
        return this.userId;
    }

    public final EpgBean copy(String str, String str2, int i, String str3, String str4, String str5) {
        k.f(str, "portalCode");
        k.f(str2, "channelCode");
        k.f(str3, "type");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        return new EpgBean(str, str2, i, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpgBean)) {
            return false;
        }
        EpgBean epgBean = (EpgBean) obj;
        return k.a(this.portalCode, epgBean.portalCode) && k.a(this.channelCode, epgBean.channelCode) && this.columnId == epgBean.columnId && k.a(this.type, epgBean.type) && k.a(this.userToken, epgBean.userToken) && k.a(this.userId, epgBean.userId);
    }

    public int hashCode() {
        return (((((((((this.portalCode.hashCode() * 31) + this.channelCode.hashCode()) * 31) + this.columnId) * 31) + this.type.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "EpgBean(portalCode=" + this.portalCode + ", channelCode=" + this.channelCode + ", columnId=" + this.columnId + ", type=" + this.type + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public EpgBean(String str, String str2, int i, String str3, String str4, String str5) {
        k.f(str, "portalCode");
        k.f(str2, "channelCode");
        k.f(str3, "type");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        this.portalCode = str;
        this.channelCode = str2;
        this.columnId = i;
        this.type = str3;
        this.userToken = str4;
        this.userId = str5;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final int getColumnId() {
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

    public final void setColumnId(int i) {
        this.columnId = i;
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
