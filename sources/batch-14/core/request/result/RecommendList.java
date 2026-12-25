package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RecommendList implements Serializable {
    private int changeSeconds;
    private List<ContentList> contentList;
    private String recommendCode;
    private String scheduleName;
    private String style;

    public RecommendList(String str, String str2, int i, List<ContentList> list, String str3) {
        this.recommendCode = str;
        this.scheduleName = str2;
        this.changeSeconds = i;
        this.contentList = list;
        this.style = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendList copy$default(RecommendList recommendList, String str, String str2, int i, List list, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recommendList.recommendCode;
        }
        if ((i2 & 2) != 0) {
            str2 = recommendList.scheduleName;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            i = recommendList.changeSeconds;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            list = recommendList.contentList;
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            str3 = recommendList.style;
        }
        return recommendList.copy(str, str4, i3, list2, str3);
    }

    public final String component1() {
        return this.recommendCode;
    }

    public final String component2() {
        return this.scheduleName;
    }

    public final int component3() {
        return this.changeSeconds;
    }

    public final List<ContentList> component4() {
        return this.contentList;
    }

    public final String component5() {
        return this.style;
    }

    public final RecommendList copy(String str, String str2, int i, List<ContentList> list, String str3) {
        return new RecommendList(str, str2, i, list, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendList)) {
            return false;
        }
        RecommendList recommendList = (RecommendList) obj;
        return k.a(this.recommendCode, recommendList.recommendCode) && k.a(this.scheduleName, recommendList.scheduleName) && this.changeSeconds == recommendList.changeSeconds && k.a(this.contentList, recommendList.contentList) && k.a(this.style, recommendList.style);
    }

    public int hashCode() {
        String str = this.recommendCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheduleName;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.changeSeconds) * 31;
        List<ContentList> list = this.contentList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.style;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RecommendList(recommendCode=" + this.recommendCode + ", scheduleName=" + this.scheduleName + ", changeSeconds=" + this.changeSeconds + ", contentList=" + this.contentList + ", style=" + this.style + ')';
    }

    public final int getChangeSeconds() {
        return this.changeSeconds;
    }

    public final List<ContentList> getContentList() {
        return this.contentList;
    }

    public final String getRecommendCode() {
        return this.recommendCode;
    }

    public final String getScheduleName() {
        return this.scheduleName;
    }

    public final String getStyle() {
        return this.style;
    }

    public final void setChangeSeconds(int i) {
        this.changeSeconds = i;
    }

    public final void setContentList(List<ContentList> list) {
        this.contentList = list;
    }

    public final void setRecommendCode(String str) {
        this.recommendCode = str;
    }

    public final void setScheduleName(String str) {
        this.scheduleName = str;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public /* synthetic */ RecommendList(String str, String str2, int i, List list, String str3, int i2, g gVar) {
        this(str, str2, i, list, (i2 & 16) != 0 ? null : str3);
    }
}
