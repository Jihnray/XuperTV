package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SnTokenData {
    private String isNew;
    private String sn;
    private String snToken;
    private String userId;

    public static /* synthetic */ SnTokenData copy$default(SnTokenData snTokenData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = snTokenData.snToken;
        }
        if ((i & 2) != 0) {
            str2 = snTokenData.isNew;
        }
        if ((i & 4) != 0) {
            str3 = snTokenData.userId;
        }
        if ((i & 8) != 0) {
            str4 = snTokenData.sn;
        }
        return snTokenData.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.snToken;
    }

    public final String component2() {
        return this.isNew;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.sn;
    }

    public final SnTokenData copy(String str, String str2, String str3, String str4) {
        k.f(str2, "isNew");
        return new SnTokenData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SnTokenData)) {
            return false;
        }
        SnTokenData snTokenData = (SnTokenData) obj;
        return k.a(this.snToken, snTokenData.snToken) && k.a(this.isNew, snTokenData.isNew) && k.a(this.userId, snTokenData.userId) && k.a(this.sn, snTokenData.sn);
    }

    public int hashCode() {
        String str = this.snToken;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.isNew.hashCode()) * 31;
        String str2 = this.userId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sn;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "SnTokenData(snToken=" + this.snToken + ", isNew=" + this.isNew + ", userId=" + this.userId + ", sn=" + this.sn + ')';
    }

    public SnTokenData(String str, String str2, String str3, String str4) {
        k.f(str2, "isNew");
        this.snToken = str;
        this.isNew = str2;
        this.userId = str3;
        this.sn = str4;
    }

    public final String getSn() {
        return this.sn;
    }

    public final String getSnToken() {
        return this.snToken;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String isNew() {
        return this.isNew;
    }

    public final void setNew(String str) {
        k.f(str, "<set-?>");
        this.isNew = str;
    }

    public final void setSn(String str) {
        this.sn = str;
    }

    public final void setSnToken(String str) {
        this.snToken = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }
}
