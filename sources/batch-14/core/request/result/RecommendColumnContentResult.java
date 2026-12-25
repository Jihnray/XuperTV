package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RecommendColumnContentResult {
    private RecommendColumnContentDataBean data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ RecommendColumnContentResult copy$default(RecommendColumnContentResult recommendColumnContentResult, String str, String str2, RecommendColumnContentDataBean recommendColumnContentDataBean, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendColumnContentResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = recommendColumnContentResult.errorMessage;
        }
        if ((i & 4) != 0) {
            recommendColumnContentDataBean = recommendColumnContentResult.data;
        }
        return recommendColumnContentResult.copy(str, str2, recommendColumnContentDataBean);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final RecommendColumnContentDataBean component3() {
        return this.data;
    }

    public final RecommendColumnContentResult copy(String str, String str2, RecommendColumnContentDataBean recommendColumnContentDataBean) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        return new RecommendColumnContentResult(str, str2, recommendColumnContentDataBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendColumnContentResult)) {
            return false;
        }
        RecommendColumnContentResult recommendColumnContentResult = (RecommendColumnContentResult) obj;
        return k.a(this.returnCode, recommendColumnContentResult.returnCode) && k.a(this.errorMessage, recommendColumnContentResult.errorMessage) && k.a(this.data, recommendColumnContentResult.data);
    }

    public int hashCode() {
        int iHashCode = ((this.returnCode.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        RecommendColumnContentDataBean recommendColumnContentDataBean = this.data;
        return iHashCode + (recommendColumnContentDataBean == null ? 0 : recommendColumnContentDataBean.hashCode());
    }

    public String toString() {
        return "RecommendColumnContentResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public RecommendColumnContentResult(String str, String str2, RecommendColumnContentDataBean recommendColumnContentDataBean) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = recommendColumnContentDataBean;
    }

    public final RecommendColumnContentDataBean getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(RecommendColumnContentDataBean recommendColumnContentDataBean) {
        this.data = recommendColumnContentDataBean;
    }

    public final void setErrorMessage(String str) {
        k.f(str, "<set-?>");
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
