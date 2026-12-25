package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FeedBackContactResult {
    private List<FeedBackContactData> data;
    private String errorMessage;
    private String returnCode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedBackContactResult copy$default(FeedBackContactResult feedBackContactResult, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedBackContactResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = feedBackContactResult.errorMessage;
        }
        if ((i & 4) != 0) {
            list = feedBackContactResult.data;
        }
        return feedBackContactResult.copy(str, str2, list);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final List<FeedBackContactData> component3() {
        return this.data;
    }

    public final FeedBackContactResult copy(String str, String str2, List<FeedBackContactData> list) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        return new FeedBackContactResult(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBackContactResult)) {
            return false;
        }
        FeedBackContactResult feedBackContactResult = (FeedBackContactResult) obj;
        return k.a(this.returnCode, feedBackContactResult.returnCode) && k.a(this.errorMessage, feedBackContactResult.errorMessage) && k.a(this.data, feedBackContactResult.data);
    }

    public int hashCode() {
        int iHashCode = ((this.returnCode.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        List<FeedBackContactData> list = this.data;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "FeedBackContactResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public FeedBackContactResult(String str, String str2, List<FeedBackContactData> list) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = list;
    }

    public final List<FeedBackContactData> getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(List<FeedBackContactData> list) {
        this.data = list;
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
