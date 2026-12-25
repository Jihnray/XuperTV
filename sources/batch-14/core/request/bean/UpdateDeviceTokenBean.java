package core.request.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UpdateDeviceTokenBean {
    private String createTime;
    private Integer id;
    private Integer state;
    private String updateTime;
    private String userId;
    private String userToken;

    public UpdateDeviceTokenBean(Integer num, String str, String str2, Integer num2, String str3, String str4) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        this.id = num;
        this.userId = str;
        this.userToken = str2;
        this.state = num2;
        this.createTime = str3;
        this.updateTime = str4;
    }

    public static /* synthetic */ UpdateDeviceTokenBean copy$default(UpdateDeviceTokenBean updateDeviceTokenBean, Integer num, String str, String str2, Integer num2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = updateDeviceTokenBean.id;
        }
        if ((i & 2) != 0) {
            str = updateDeviceTokenBean.userId;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = updateDeviceTokenBean.userToken;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            num2 = updateDeviceTokenBean.state;
        }
        Integer num3 = num2;
        if ((i & 16) != 0) {
            str3 = updateDeviceTokenBean.createTime;
        }
        String str7 = str3;
        if ((i & 32) != 0) {
            str4 = updateDeviceTokenBean.updateTime;
        }
        return updateDeviceTokenBean.copy(num, str5, str6, num3, str7, str4);
    }

    public final Integer component1() {
        return this.id;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.userToken;
    }

    public final Integer component4() {
        return this.state;
    }

    public final String component5() {
        return this.createTime;
    }

    public final String component6() {
        return this.updateTime;
    }

    public final UpdateDeviceTokenBean copy(Integer num, String str, String str2, Integer num2, String str3, String str4) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        return new UpdateDeviceTokenBean(num, str, str2, num2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateDeviceTokenBean)) {
            return false;
        }
        UpdateDeviceTokenBean updateDeviceTokenBean = (UpdateDeviceTokenBean) obj;
        return k.a(this.id, updateDeviceTokenBean.id) && k.a(this.userId, updateDeviceTokenBean.userId) && k.a(this.userToken, updateDeviceTokenBean.userToken) && k.a(this.state, updateDeviceTokenBean.state) && k.a(this.createTime, updateDeviceTokenBean.createTime) && k.a(this.updateTime, updateDeviceTokenBean.updateTime);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (((((num == null ? 0 : num.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.userToken.hashCode()) * 31;
        Integer num2 = this.state;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.createTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.updateTime;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UpdateDeviceTokenBean(id=" + this.id + ", userId=" + this.userId + ", userToken=" + this.userToken + ", state=" + this.state + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ')';
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getState() {
        return this.state;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setCreateTime(String str) {
        this.createTime = str;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final void setState(Integer num) {
        this.state = num;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }

    public /* synthetic */ UpdateDeviceTokenBean(Integer num, String str, String str2, Integer num2, String str3, String str4, int i, g gVar) {
        this((i & 1) != 0 ? null : num, str, str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }
}
