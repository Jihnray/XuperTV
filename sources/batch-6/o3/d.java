package o3;

import java.util.Set;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d extends z.b {
    private final long a;
    private final long b;
    private final Set<z.c> c;

    static final class b extends z.b.a {
        private Long a;
        private Long b;
        private Set<z.c> c;

        @Override // o3.z.b.a
        public z.b a() {
            Long l = this.a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " delta";
            }
            if (this.b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new d(this.a.longValue(), this.b.longValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o3.z.b.a
        public z.b.a c(Set<z.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.c = set;
            return this;
        }

        b() {
        }

        @Override // o3.z.b.a
        public z.b.a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // o3.z.b.a
        public z.b.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z.b)) {
            return false;
        }
        z.b bVar = (z.b) obj;
        return this.a == bVar.b() && this.b == bVar.d() && this.c.equals(bVar.c());
    }

    private d(long j, long j2, Set<z.c> set) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }

    @Override // o3.z.b
    long b() {
        return this.a;
    }

    @Override // o3.z.b
    Set<z.c> c() {
        return this.c;
    }

    @Override // o3.z.b
    long d() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return this.c.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + "}";
    }
}
