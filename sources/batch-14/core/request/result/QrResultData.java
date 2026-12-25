package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class QrResultData {
    private String status;
    private QrResultUserInfo userInfo;

    public static /* synthetic */ QrResultData copy$default(QrResultData qrResultData, String str, QrResultUserInfo qrResultUserInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qrResultData.status;
        }
        if ((i & 2) != 0) {
            qrResultUserInfo = qrResultData.userInfo;
        }
        return qrResultData.copy(str, qrResultUserInfo);
    }

    public final String component1() {
        return this.status;
    }

    public final QrResultUserInfo component2() {
        return this.userInfo;
    }

    public final QrResultData copy(String str, QrResultUserInfo qrResultUserInfo) {
        k.f(str, "status");
        return new QrResultData(str, qrResultUserInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QrResultData)) {
            return false;
        }
        QrResultData qrResultData = (QrResultData) obj;
        return k.a(this.status, qrResultData.status) && k.a(this.userInfo, qrResultData.userInfo);
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        QrResultUserInfo qrResultUserInfo = this.userInfo;
        return iHashCode + (qrResultUserInfo == null ? 0 : qrResultUserInfo.hashCode());
    }

    public String toString() {
        return "QrResultData(status=" + this.status + ", userInfo=" + this.userInfo + ')';
    }

    public QrResultData(String str, QrResultUserInfo qrResultUserInfo) {
        k.f(str, "status");
        this.status = str;
        this.userInfo = qrResultUserInfo;
    }

    public final String getStatus() {
        return this.status;
    }

    public final QrResultUserInfo getUserInfo() {
        return this.userInfo;
    }

    public final void setStatus(String str) {
        k.f(str, "<set-?>");
        this.status = str;
    }

    public final void setUserInfo(QrResultUserInfo qrResultUserInfo) {
        this.userInfo = qrResultUserInfo;
    }
}
