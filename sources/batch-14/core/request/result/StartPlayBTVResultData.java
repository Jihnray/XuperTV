package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayBTVResultData implements Serializable {
    private List<StartPlayBTVResultLicenseList> totalPlayUrlList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StartPlayBTVResultData copy$default(StartPlayBTVResultData startPlayBTVResultData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = startPlayBTVResultData.totalPlayUrlList;
        }
        return startPlayBTVResultData.copy(list);
    }

    public final List<StartPlayBTVResultLicenseList> component1() {
        return this.totalPlayUrlList;
    }

    public final StartPlayBTVResultData copy(List<StartPlayBTVResultLicenseList> list) {
        return new StartPlayBTVResultData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StartPlayBTVResultData) && k.a(this.totalPlayUrlList, ((StartPlayBTVResultData) obj).totalPlayUrlList);
    }

    public int hashCode() {
        List<StartPlayBTVResultLicenseList> list = this.totalPlayUrlList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "StartPlayBTVResultData(totalPlayUrlList=" + this.totalPlayUrlList + ')';
    }

    public final List<StartPlayBTVResultLicenseList> getTotalPlayUrlList() {
        return this.totalPlayUrlList;
    }

    public final void setTotalPlayUrlList(List<StartPlayBTVResultLicenseList> list) {
        this.totalPlayUrlList = list;
    }

    public StartPlayBTVResultData(List<StartPlayBTVResultLicenseList> list) {
        this.totalPlayUrlList = list;
    }
}
