package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HeartBeatBean implements Serializable {
    private String userId;
    private String userToken;

    public static /* synthetic */ HeartBeatBean copy$default(HeartBeatBean heartBeatBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = heartBeatBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = heartBeatBean.userId;
        }
        return heartBeatBean.copy(str, str2);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final HeartBeatBean copy(String str, String str2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        return new HeartBeatBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeartBeatBean)) {
            return false;
        }
        HeartBeatBean heartBeatBean = (HeartBeatBean) obj;
        return k.a(this.userToken, heartBeatBean.userToken) && k.a(this.userId, heartBeatBean.userId);
    }

    public int hashCode() {
        return (this.userToken.hashCode() * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "HeartBeatBean(userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public HeartBeatBean(String str, String str2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        this.userToken = str;
        this.userId = str2;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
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
