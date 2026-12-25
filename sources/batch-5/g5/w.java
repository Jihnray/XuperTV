package g5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w extends c0 {
    private final c0.a a;
    private final c0.c b;
    private final c0.b c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.a.equals(c0Var.a()) && this.b.equals(c0Var.d()) && this.c.equals(c0Var.c());
    }

    @Override // g5.c0
    public c0.a a() {
        return this.a;
    }

    @Override // g5.c0
    public c0.b c() {
        return this.c;
    }

    @Override // g5.c0
    public c0.c d() {
        return this.b;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }

    w(c0.a aVar, c0.c cVar, c0.b bVar) {
        if (aVar != null) {
            this.a = aVar;
            if (cVar != null) {
                this.b = cVar;
                if (bVar != null) {
                    this.c = bVar;
                    return;
                }
                throw new NullPointerException("Null deviceData");
            }
            throw new NullPointerException("Null osData");
        }
        throw new NullPointerException("Null appData");
    }
}
