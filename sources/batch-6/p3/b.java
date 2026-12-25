package p3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends k {
    private final long a;
    private final g3.o b;
    private final g3.i c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a == kVar.c() && this.b.equals(kVar.d()) && this.c.equals(kVar.b());
    }

    @Override // p3.k
    public g3.i b() {
        return this.c;
    }

    @Override // p3.k
    public long c() {
        return this.a;
    }

    @Override // p3.k
    public g3.o d() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }

    b(long j, g3.o oVar, g3.i iVar) {
        this.a = j;
        if (oVar != null) {
            this.b = oVar;
            if (iVar != null) {
                this.c = iVar;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }
}
