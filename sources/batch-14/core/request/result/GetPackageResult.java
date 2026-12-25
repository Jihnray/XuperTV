package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetPackageResult {
    private List<PackageInfo> data;
    private String errorMessage;
    private String returnCode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetPackageResult copy$default(GetPackageResult getPackageResult, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getPackageResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getPackageResult.errorMessage;
        }
        if ((i & 4) != 0) {
            list = getPackageResult.data;
        }
        return getPackageResult.copy(str, str2, list);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final List<PackageInfo> component3() {
        return this.data;
    }

    public final GetPackageResult copy(String str, String str2, List<PackageInfo> list) {
        k.f(str, "returnCode");
        return new GetPackageResult(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetPackageResult)) {
            return false;
        }
        GetPackageResult getPackageResult = (GetPackageResult) obj;
        return k.a(this.returnCode, getPackageResult.returnCode) && k.a(this.errorMessage, getPackageResult.errorMessage) && k.a(this.data, getPackageResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<PackageInfo> list = this.data;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetPackageResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetPackageResult(String str, String str2, List<PackageInfo> list) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = list;
    }

    public final List<PackageInfo> getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(List<PackageInfo> list) {
        this.data = list;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
