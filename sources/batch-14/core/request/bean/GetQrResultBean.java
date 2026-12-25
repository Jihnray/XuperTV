package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetQrResultBean {
    private String qrtoken;
    private String type;

    public static /* synthetic */ GetQrResultBean copy$default(GetQrResultBean getQrResultBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getQrResultBean.type;
        }
        if ((i & 2) != 0) {
            str2 = getQrResultBean.qrtoken;
        }
        return getQrResultBean.copy(str, str2);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.qrtoken;
    }

    public final GetQrResultBean copy(String str, String str2) {
        k.f(str, "type");
        k.f(str2, "qrtoken");
        return new GetQrResultBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetQrResultBean)) {
            return false;
        }
        GetQrResultBean getQrResultBean = (GetQrResultBean) obj;
        return k.a(this.type, getQrResultBean.type) && k.a(this.qrtoken, getQrResultBean.qrtoken);
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.qrtoken.hashCode();
    }

    public String toString() {
        return "GetQrResultBean(type=" + this.type + ", qrtoken=" + this.qrtoken + ')';
    }

    public GetQrResultBean(String str, String str2) {
        k.f(str, "type");
        k.f(str2, "qrtoken");
        this.type = str;
        this.qrtoken = str2;
    }

    public final String getQrtoken() {
        return this.qrtoken;
    }

    public final String getType() {
        return this.type;
    }

    public final void setQrtoken(String str) {
        k.f(str, "<set-?>");
        this.qrtoken = str;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
    }
}
