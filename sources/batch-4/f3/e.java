package f3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e extends k {
    private final k.b a;
    private final f3.a b;

    static final class b extends k.a {
        private k.b a;
        private f3.a b;

        public k a() {
            return new e(this.a, this.b);
        }

        public k.a b(f3.a aVar) {
            this.b = aVar;
            return this;
        }

        public k.a c(k.b bVar) {
            this.a = bVar;
            return this;
        }

        b() {
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        k.b bVar = this.a;
        if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
            f3.a aVar = this.b;
            if (aVar == null) {
                if (kVar.b() == null) {
                    return true;
                }
            } else if (aVar.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    private e(k.b bVar, f3.a aVar) {
        this.a = bVar;
        this.b = aVar;
    }

    public f3.a b() {
        return this.b;
    }

    public k.b c() {
        return this.a;
    }

    public int hashCode() {
        k.b bVar = this.a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        f3.a aVar = this.b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}
