package o3;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c extends z {
    private final r3.a a;
    private final Map<e3.d, z.b> b;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.a.equals(zVar.e()) && this.b.equals(zVar.h());
    }

    @Override // o3.z
    r3.a e() {
        return this.a;
    }

    @Override // o3.z
    Map<e3.d, z.b> h() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }

    c(r3.a aVar, Map<e3.d, z.b> map) {
        if (aVar != null) {
            this.a = aVar;
            if (map != null) {
                this.b = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }
}
