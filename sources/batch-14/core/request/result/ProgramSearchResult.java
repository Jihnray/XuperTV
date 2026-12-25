package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ProgramSearchResult {
    private List<AssetList> programList;
    private int totalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProgramSearchResult copy$default(ProgramSearchResult programSearchResult, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = programSearchResult.totalSize;
        }
        if ((i2 & 2) != 0) {
            list = programSearchResult.programList;
        }
        return programSearchResult.copy(i, list);
    }

    public final int component1() {
        return this.totalSize;
    }

    public final List<AssetList> component2() {
        return this.programList;
    }

    public final ProgramSearchResult copy(int i, List<AssetList> list) {
        return new ProgramSearchResult(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgramSearchResult)) {
            return false;
        }
        ProgramSearchResult programSearchResult = (ProgramSearchResult) obj;
        return this.totalSize == programSearchResult.totalSize && k.a(this.programList, programSearchResult.programList);
    }

    public int hashCode() {
        int i = this.totalSize * 31;
        List<AssetList> list = this.programList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ProgramSearchResult(totalSize=" + this.totalSize + ", programList=" + this.programList + ')';
    }

    public final List<AssetList> getProgramList() {
        return this.programList;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public final void setProgramList(List<AssetList> list) {
        this.programList = list;
    }

    public final void setTotalSize(int i) {
        this.totalSize = i;
    }

    public ProgramSearchResult(int i, List<AssetList> list) {
        this.totalSize = i;
        this.programList = list;
    }
}
