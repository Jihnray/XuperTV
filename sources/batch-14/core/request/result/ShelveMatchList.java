package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShelveMatchList {
    private List<ShelveMatch> matchList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShelveMatchList copy$default(ShelveMatchList shelveMatchList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = shelveMatchList.matchList;
        }
        return shelveMatchList.copy(list);
    }

    public final List<ShelveMatch> component1() {
        return this.matchList;
    }

    public final ShelveMatchList copy(List<ShelveMatch> list) {
        return new ShelveMatchList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShelveMatchList) && k.a(this.matchList, ((ShelveMatchList) obj).matchList);
    }

    public int hashCode() {
        List<ShelveMatch> list = this.matchList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "ShelveMatchList(matchList=" + this.matchList + ')';
    }

    public final List<ShelveMatch> getMatchList() {
        return this.matchList;
    }

    public final void setMatchList(List<ShelveMatch> list) {
        this.matchList = list;
    }

    public ShelveMatchList(List<ShelveMatch> list) {
        this.matchList = list;
    }
}
