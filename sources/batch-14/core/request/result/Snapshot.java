package core.request.result;

import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Snapshot {
    private long moment;
    private int seq;

    public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = snapshot.seq;
        }
        if ((i2 & 2) != 0) {
            j = snapshot.moment;
        }
        return snapshot.copy(i, j);
    }

    public final int component1() {
        return this.seq;
    }

    public final long component2() {
        return this.moment;
    }

    public final Snapshot copy(int i, long j) {
        return new Snapshot(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Snapshot)) {
            return false;
        }
        Snapshot snapshot = (Snapshot) obj;
        return this.seq == snapshot.seq && this.moment == snapshot.moment;
    }

    public int hashCode() {
        return (this.seq * 31) + a.a(this.moment);
    }

    public String toString() {
        return "Snapshot(seq=" + this.seq + ", moment=" + this.moment + ')';
    }

    public final long getMoment() {
        return this.moment;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final void setMoment(long j) {
        this.moment = j;
    }

    public final void setSeq(int i) {
        this.seq = i;
    }

    public Snapshot(int i, long j) {
        this.seq = i;
        this.moment = j;
    }
}
