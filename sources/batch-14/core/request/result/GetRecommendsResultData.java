package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetRecommendsResultData implements Serializable {
    private List<RecommendList> recommendList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetRecommendsResultData copy$default(GetRecommendsResultData getRecommendsResultData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getRecommendsResultData.recommendList;
        }
        return getRecommendsResultData.copy(list);
    }

    public final List<RecommendList> component1() {
        return this.recommendList;
    }

    public final GetRecommendsResultData copy(List<RecommendList> list) {
        return new GetRecommendsResultData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetRecommendsResultData) && k.a(this.recommendList, ((GetRecommendsResultData) obj).recommendList);
    }

    public int hashCode() {
        List<RecommendList> list = this.recommendList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GetRecommendsResultData(recommendList=" + this.recommendList + ')';
    }

    public final List<RecommendList> getRecommendList() {
        return this.recommendList;
    }

    public final void setRecommendList(List<RecommendList> list) {
        this.recommendList = list;
    }

    public GetRecommendsResultData(List<RecommendList> list) {
        this.recommendList = list;
    }
}
