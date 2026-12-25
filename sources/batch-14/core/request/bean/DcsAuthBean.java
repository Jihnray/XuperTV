package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DcsAuthBean implements Serializable {
    private String authCode;
    private String authVersion;
    private int openNum;
    private String reserve1;
    private String sn;

    public static /* synthetic */ DcsAuthBean copy$default(DcsAuthBean dcsAuthBean, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dcsAuthBean.sn;
        }
        if ((i2 & 2) != 0) {
            str2 = dcsAuthBean.authVersion;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = dcsAuthBean.authCode;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = dcsAuthBean.reserve1;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            i = dcsAuthBean.openNum;
        }
        return dcsAuthBean.copy(str, str5, str6, str7, i);
    }

    public final String component1() {
        return this.sn;
    }

    public final String component2() {
        return this.authVersion;
    }

    public final String component3() {
        return this.authCode;
    }

    public final String component4() {
        return this.reserve1;
    }

    public final int component5() {
        return this.openNum;
    }

    public final DcsAuthBean copy(String str, String str2, String str3, String str4, int i) {
        k.f(str, "sn");
        k.f(str2, "authVersion");
        k.f(str3, "authCode");
        k.f(str4, "reserve1");
        return new DcsAuthBean(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcsAuthBean)) {
            return false;
        }
        DcsAuthBean dcsAuthBean = (DcsAuthBean) obj;
        return k.a(this.sn, dcsAuthBean.sn) && k.a(this.authVersion, dcsAuthBean.authVersion) && k.a(this.authCode, dcsAuthBean.authCode) && k.a(this.reserve1, dcsAuthBean.reserve1) && this.openNum == dcsAuthBean.openNum;
    }

    public int hashCode() {
        return (((((((this.sn.hashCode() * 31) + this.authVersion.hashCode()) * 31) + this.authCode.hashCode()) * 31) + this.reserve1.hashCode()) * 31) + this.openNum;
    }

    public String toString() {
        return "DcsAuthBean(sn=" + this.sn + ", authVersion=" + this.authVersion + ", authCode=" + this.authCode + ", reserve1=" + this.reserve1 + ", openNum=" + this.openNum + ')';
    }

    public DcsAuthBean(String str, String str2, String str3, String str4, int i) {
        k.f(str, "sn");
        k.f(str2, "authVersion");
        k.f(str3, "authCode");
        k.f(str4, "reserve1");
        this.sn = str;
        this.authVersion = str2;
        this.authCode = str3;
        this.reserve1 = str4;
        this.openNum = i;
    }

    public final String getAuthCode() {
        return this.authCode;
    }

    public final String getAuthVersion() {
        return this.authVersion;
    }

    public final int getOpenNum() {
        return this.openNum;
    }

    public final String getReserve1() {
        return this.reserve1;
    }

    public final String getSn() {
        return this.sn;
    }

    public final void setAuthCode(String str) {
        k.f(str, "<set-?>");
        this.authCode = str;
    }

    public final void setAuthVersion(String str) {
        k.f(str, "<set-?>");
        this.authVersion = str;
    }

    public final void setOpenNum(int i) {
        this.openNum = i;
    }

    public final void setReserve1(String str) {
        k.f(str, "<set-?>");
        this.reserve1 = str;
    }

    public final void setSn(String str) {
        k.f(str, "<set-?>");
        this.sn = str;
    }
}
