package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FeedBackContactData {
    private String logo;
    private String name;
    private List<WorkInfoBean> workInfoList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedBackContactData copy$default(FeedBackContactData feedBackContactData, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedBackContactData.name;
        }
        if ((i & 2) != 0) {
            list = feedBackContactData.workInfoList;
        }
        if ((i & 4) != 0) {
            str2 = feedBackContactData.logo;
        }
        return feedBackContactData.copy(str, list, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final List<WorkInfoBean> component2() {
        return this.workInfoList;
    }

    public final String component3() {
        return this.logo;
    }

    public final FeedBackContactData copy(String str, List<WorkInfoBean> list, String str2) {
        k.f(str, "name");
        k.f(list, "workInfoList");
        return new FeedBackContactData(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBackContactData)) {
            return false;
        }
        FeedBackContactData feedBackContactData = (FeedBackContactData) obj;
        return k.a(this.name, feedBackContactData.name) && k.a(this.workInfoList, feedBackContactData.workInfoList) && k.a(this.logo, feedBackContactData.logo);
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.workInfoList.hashCode()) * 31;
        String str = this.logo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FeedBackContactData(name=" + this.name + ", workInfoList=" + this.workInfoList + ", logo=" + this.logo + ')';
    }

    public FeedBackContactData(String str, List<WorkInfoBean> list, String str2) {
        k.f(str, "name");
        k.f(list, "workInfoList");
        this.name = str;
        this.workInfoList = list;
        this.logo = str2;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final List<WorkInfoBean> getWorkInfoList() {
        return this.workInfoList;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setWorkInfoList(List<WorkInfoBean> list) {
        k.f(list, "<set-?>");
        this.workInfoList = list;
    }
}
