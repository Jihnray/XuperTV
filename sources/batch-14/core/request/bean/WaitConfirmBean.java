package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class WaitConfirmBean {
    private String qrtoken;

    public static /* synthetic */ WaitConfirmBean copy$default(WaitConfirmBean waitConfirmBean, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = waitConfirmBean.qrtoken;
        }
        return waitConfirmBean.copy(str);
    }

    public final String component1() {
        return this.qrtoken;
    }

    public final WaitConfirmBean copy(String str) {
        k.f(str, "qrtoken");
        return new WaitConfirmBean(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WaitConfirmBean) && k.a(this.qrtoken, ((WaitConfirmBean) obj).qrtoken);
    }

    public int hashCode() {
        return this.qrtoken.hashCode();
    }

    public String toString() {
        return "WaitConfirmBean(qrtoken=" + this.qrtoken + ')';
    }

    public WaitConfirmBean(String str) {
        k.f(str, "qrtoken");
        this.qrtoken = str;
    }

    public final String getQrtoken() {
        return this.qrtoken;
    }

    public final void setQrtoken(String str) {
        k.f(str, "<set-?>");
        this.qrtoken = str;
    }
}
