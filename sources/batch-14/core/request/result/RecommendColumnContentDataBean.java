package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RecommendColumnContentDataBean {
    private List<ChildColumn> columnList;
    private String firstLevelColumnName;
    private List<PosterList> parentPosterList;
    private Integer totalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendColumnContentDataBean copy$default(RecommendColumnContentDataBean recommendColumnContentDataBean, List list, List list2, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recommendColumnContentDataBean.columnList;
        }
        if ((i & 2) != 0) {
            list2 = recommendColumnContentDataBean.parentPosterList;
        }
        if ((i & 4) != 0) {
            num = recommendColumnContentDataBean.totalSize;
        }
        if ((i & 8) != 0) {
            str = recommendColumnContentDataBean.firstLevelColumnName;
        }
        return recommendColumnContentDataBean.copy(list, list2, num, str);
    }

    public final List<ChildColumn> component1() {
        return this.columnList;
    }

    public final List<PosterList> component2() {
        return this.parentPosterList;
    }

    public final Integer component3() {
        return this.totalSize;
    }

    public final String component4() {
        return this.firstLevelColumnName;
    }

    public final RecommendColumnContentDataBean copy(List<ChildColumn> list, List<PosterList> list2, Integer num, String str) {
        return new RecommendColumnContentDataBean(list, list2, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendColumnContentDataBean)) {
            return false;
        }
        RecommendColumnContentDataBean recommendColumnContentDataBean = (RecommendColumnContentDataBean) obj;
        return k.a(this.columnList, recommendColumnContentDataBean.columnList) && k.a(this.parentPosterList, recommendColumnContentDataBean.parentPosterList) && k.a(this.totalSize, recommendColumnContentDataBean.totalSize) && k.a(this.firstLevelColumnName, recommendColumnContentDataBean.firstLevelColumnName);
    }

    public int hashCode() {
        List<ChildColumn> list = this.columnList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PosterList> list2 = this.parentPosterList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.totalSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.firstLevelColumnName;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RecommendColumnContentDataBean(columnList=" + this.columnList + ", parentPosterList=" + this.parentPosterList + ", totalSize=" + this.totalSize + ", firstLevelColumnName=" + this.firstLevelColumnName + ')';
    }

    public final List<ChildColumn> getColumnList() {
        return this.columnList;
    }

    public final String getFirstLevelColumnName() {
        return this.firstLevelColumnName;
    }

    public final List<PosterList> getParentPosterList() {
        return this.parentPosterList;
    }

    public final Integer getTotalSize() {
        return this.totalSize;
    }

    public final void setColumnList(List<ChildColumn> list) {
        this.columnList = list;
    }

    public final void setFirstLevelColumnName(String str) {
        this.firstLevelColumnName = str;
    }

    public final void setParentPosterList(List<PosterList> list) {
        this.parentPosterList = list;
    }

    public final void setTotalSize(Integer num) {
        this.totalSize = num;
    }

    public RecommendColumnContentDataBean(List<ChildColumn> list, List<PosterList> list2, Integer num, String str) {
        this.columnList = list;
        this.parentPosterList = list2;
        this.totalSize = num;
        this.firstLevelColumnName = str;
    }
}
