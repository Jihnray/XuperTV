package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TerminalAuthBean implements Serializable {
    private String authCode;
    private String authVersion;
    private int openNum;
    private String reserve1;

    public static /* synthetic */ TerminalAuthBean copy$default(TerminalAuthBean terminalAuthBean, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = terminalAuthBean.authVersion;
        }
        if ((i2 & 2) != 0) {
            str2 = terminalAuthBean.authCode;
        }
        if ((i2 & 4) != 0) {
            str3 = terminalAuthBean.reserve1;
        }
        if ((i2 & 8) != 0) {
            i = terminalAuthBean.openNum;
        }
        return terminalAuthBean.copy(str, str2, str3, i);
    }

    public final String component1() {
        return this.authVersion;
    }

    public final String component2() {
        return this.authCode;
    }

    public final String component3() {
        return this.reserve1;
    }

    public final int component4() {
        return this.openNum;
    }

    public final TerminalAuthBean copy(String str, String str2, String str3, int i) {
        k.f(str, "authVersion");
        k.f(str2, "authCode");
        k.f(str3, "reserve1");
        return new TerminalAuthBean(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TerminalAuthBean)) {
            return false;
        }
        TerminalAuthBean terminalAuthBean = (TerminalAuthBean) obj;
        return k.a(this.authVersion, terminalAuthBean.authVersion) && k.a(this.authCode, terminalAuthBean.authCode) && k.a(this.reserve1, terminalAuthBean.reserve1) && this.openNum == terminalAuthBean.openNum;
    }

    public int hashCode() {
        return (((((this.authVersion.hashCode() * 31) + this.authCode.hashCode()) * 31) + this.reserve1.hashCode()) * 31) + this.openNum;
    }

    public String toString() {
        return "TerminalAuthBean(authVersion=" + this.authVersion + ", authCode=" + this.authCode + ", reserve1=" + this.reserve1 + ", openNum=" + this.openNum + ')';
    }

    public TerminalAuthBean(String str, String str2, String str3, int i) {
        k.f(str, "authVersion");
        k.f(str2, "authCode");
        k.f(str3, "reserve1");
        this.authVersion = str;
        this.authCode = str2;
        this.reserve1 = str3;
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
}
