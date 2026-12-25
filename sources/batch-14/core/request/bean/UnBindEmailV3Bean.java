package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UnBindEmailV3Bean {
    private String userId;
    private String userToken;

    public static /* synthetic */ UnBindEmailV3Bean copy$default(UnBindEmailV3Bean unBindEmailV3Bean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unBindEmailV3Bean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = unBindEmailV3Bean.userId;
        }
        return unBindEmailV3Bean.copy(str, str2);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final UnBindEmailV3Bean copy(String str, String str2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        return new UnBindEmailV3Bean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnBindEmailV3Bean)) {
            return false;
        }
        UnBindEmailV3Bean unBindEmailV3Bean = (UnBindEmailV3Bean) obj;
        return k.a(this.userToken, unBindEmailV3Bean.userToken) && k.a(this.userId, unBindEmailV3Bean.userId);
    }

    public int hashCode() {
        return (this.userToken.hashCode() * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "UnBindEmailV3Bean(userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public UnBindEmailV3Bean(String str, String str2) {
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
