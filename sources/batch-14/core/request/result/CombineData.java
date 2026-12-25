package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CombineData {
    private long endMoment;
    private String name;
    private long offset;
    private int seq;
    private List<Snapshot> snapshots;
    private long startMoment;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CombineData copy$default(CombineData combineData, int i, String str, long j, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = combineData.seq;
        }
        if ((i2 & 2) != 0) {
            str = combineData.name;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            j = combineData.offset;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            list = combineData.snapshots;
        }
        return combineData.copy(i, str2, j2, list);
    }

    public final int component1() {
        return this.seq;
    }

    public final String component2() {
        return this.name;
    }

    public final long component3() {
        return this.offset;
    }

    public final List<Snapshot> component4() {
        return this.snapshots;
    }

    public final CombineData copy(int i, String str, long j, List<Snapshot> list) {
        k.f(str, "name");
        return new CombineData(i, str, j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombineData)) {
            return false;
        }
        CombineData combineData = (CombineData) obj;
        return this.seq == combineData.seq && k.a(this.name, combineData.name) && this.offset == combineData.offset && k.a(this.snapshots, combineData.snapshots);
    }

    public int hashCode() {
        int iHashCode = ((((this.seq * 31) + this.name.hashCode()) * 31) + a.a(this.offset)) * 31;
        List<Snapshot> list = this.snapshots;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "CombineData(seq=" + this.seq + ", name=" + this.name + ", offset=" + this.offset + ", snapshots=" + this.snapshots + ')';
    }

    public CombineData(int i, String str, long j, List<Snapshot> list) {
        k.f(str, "name");
        this.seq = i;
        this.name = str;
        this.offset = j;
        this.snapshots = list;
    }

    public final long getEndMoment() {
        return this.endMoment;
    }

    public final String getName() {
        return this.name;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final List<Snapshot> getSnapshots() {
        return this.snapshots;
    }

    public final long getStartMoment() {
        return this.startMoment;
    }

    public final void setEndMoment(long j) {
        this.endMoment = j;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setOffset(long j) {
        this.offset = j;
    }

    public final void setSeq(int i) {
        this.seq = i;
    }

    public final void setSnapshots(List<Snapshot> list) {
        this.snapshots = list;
    }

    public final void setStartMoment(long j) {
        this.startMoment = j;
    }
}
