package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LogoutBean implements Serializable {
    private String userId;
    private String userToken;

    public static /* synthetic */ LogoutBean copy$default(LogoutBean logoutBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = logoutBean.userId;
        }
        if ((i & 2) != 0) {
            str2 = logoutBean.userToken;
        }
        return logoutBean.copy(str, str2);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userToken;
    }

    public final LogoutBean copy(String str, String str2) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        return new LogoutBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogoutBean)) {
            return false;
        }
        LogoutBean logoutBean = (LogoutBean) obj;
        return k.a(this.userId, logoutBean.userId) && k.a(this.userToken, logoutBean.userToken);
    }

    public int hashCode() {
        return (this.userId.hashCode() * 31) + this.userToken.hashCode();
    }

    public String toString() {
        return "LogoutBean(userId=" + this.userId + ", userToken=" + this.userToken + ')';
    }

    public LogoutBean(String str, String str2) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        this.userId = str;
        this.userToken = str2;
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
