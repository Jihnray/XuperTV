package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetColumnContentsResultData implements Serializable {
    private List<ChildColumn> childColumnList;
    private String expireTimeStr;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetColumnContentsResultData copy$default(GetColumnContentsResultData getColumnContentsResultData, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getColumnContentsResultData.childColumnList;
        }
        if ((i & 2) != 0) {
            str = getColumnContentsResultData.expireTimeStr;
        }
        return getColumnContentsResultData.copy(list, str);
    }

    public final List<ChildColumn> component1() {
        return this.childColumnList;
    }

    public final String component2() {
        return this.expireTimeStr;
    }

    public final GetColumnContentsResultData copy(List<ChildColumn> list, String str) {
        return new GetColumnContentsResultData(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetColumnContentsResultData)) {
            return false;
        }
        GetColumnContentsResultData getColumnContentsResultData = (GetColumnContentsResultData) obj;
        return k.a(this.childColumnList, getColumnContentsResultData.childColumnList) && k.a(this.expireTimeStr, getColumnContentsResultData.expireTimeStr);
    }

    public int hashCode() {
        List<ChildColumn> list = this.childColumnList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.expireTimeStr;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GetColumnContentsResultData(childColumnList=" + this.childColumnList + ", expireTimeStr=" + this.expireTimeStr + ')';
    }

    public final List<ChildColumn> getChildColumnList() {
        return this.childColumnList;
    }

    public final String getExpireTimeStr() {
        return this.expireTimeStr;
    }

    public final void setChildColumnList(List<ChildColumn> list) {
        this.childColumnList = list;
    }

    public final void setExpireTimeStr(String str) {
        this.expireTimeStr = str;
    }

    public GetColumnContentsResultData(List<ChildColumn> list, String str) {
        this.childColumnList = list;
        this.expireTimeStr = str;
    }
}
