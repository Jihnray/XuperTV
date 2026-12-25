package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PropertiesInfoResult {
    private PropertiesInfoBean data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ PropertiesInfoResult copy$default(PropertiesInfoResult propertiesInfoResult, String str, String str2, PropertiesInfoBean propertiesInfoBean, int i, Object obj) {
        if ((i & 1) != 0) {
            str = propertiesInfoResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = propertiesInfoResult.errorMessage;
        }
        if ((i & 4) != 0) {
            propertiesInfoBean = propertiesInfoResult.data;
        }
        return propertiesInfoResult.copy(str, str2, propertiesInfoBean);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final PropertiesInfoBean component3() {
        return this.data;
    }

    public final PropertiesInfoResult copy(String str, String str2, PropertiesInfoBean propertiesInfoBean) {
        k.f(str, "returnCode");
        return new PropertiesInfoResult(str, str2, propertiesInfoBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertiesInfoResult)) {
            return false;
        }
        PropertiesInfoResult propertiesInfoResult = (PropertiesInfoResult) obj;
        return k.a(this.returnCode, propertiesInfoResult.returnCode) && k.a(this.errorMessage, propertiesInfoResult.errorMessage) && k.a(this.data, propertiesInfoResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PropertiesInfoBean propertiesInfoBean = this.data;
        return iHashCode2 + (propertiesInfoBean != null ? propertiesInfoBean.hashCode() : 0);
    }

    public String toString() {
        return "PropertiesInfoResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public PropertiesInfoResult(String str, String str2, PropertiesInfoBean propertiesInfoBean) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = propertiesInfoBean;
    }

    public final PropertiesInfoBean getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(PropertiesInfoBean propertiesInfoBean) {
        this.data = propertiesInfoBean;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
