package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class QrResultUserInfo {
    private int availableTime;
    private String userId;
    private String userIdentity;
    private String userToken;

    public static /* synthetic */ QrResultUserInfo copy$default(QrResultUserInfo qrResultUserInfo, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = qrResultUserInfo.userId;
        }
        if ((i2 & 2) != 0) {
            str2 = qrResultUserInfo.userIdentity;
        }
        if ((i2 & 4) != 0) {
            str3 = qrResultUserInfo.userToken;
        }
        if ((i2 & 8) != 0) {
            i = qrResultUserInfo.availableTime;
        }
        return qrResultUserInfo.copy(str, str2, str3, i);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userIdentity;
    }

    public final String component3() {
        return this.userToken;
    }

    public final int component4() {
        return this.availableTime;
    }

    public final QrResultUserInfo copy(String str, String str2, String str3, int i) {
        k.f(str, "userId");
        k.f(str2, "userIdentity");
        k.f(str3, "userToken");
        return new QrResultUserInfo(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QrResultUserInfo)) {
            return false;
        }
        QrResultUserInfo qrResultUserInfo = (QrResultUserInfo) obj;
        return k.a(this.userId, qrResultUserInfo.userId) && k.a(this.userIdentity, qrResultUserInfo.userIdentity) && k.a(this.userToken, qrResultUserInfo.userToken) && this.availableTime == qrResultUserInfo.availableTime;
    }

    public int hashCode() {
        return (((((this.userId.hashCode() * 31) + this.userIdentity.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.availableTime;
    }

    public String toString() {
        return "QrResultUserInfo(userId=" + this.userId + ", userIdentity=" + this.userIdentity + ", userToken=" + this.userToken + ", availableTime=" + this.availableTime + ')';
    }

    public QrResultUserInfo(String str, String str2, String str3, int i) {
        k.f(str, "userId");
        k.f(str2, "userIdentity");
        k.f(str3, "userToken");
        this.userId = str;
        this.userIdentity = str2;
        this.userToken = str3;
        this.availableTime = i;
    }

    public final int getAvailableTime() {
        return this.availableTime;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserIdentity() {
        return this.userIdentity;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setAvailableTime(int i) {
        this.availableTime = i;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserIdentity(String str) {
        k.f(str, "<set-?>");
        this.userIdentity = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }
}
