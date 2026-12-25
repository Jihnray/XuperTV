package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q0 implements y0 {
    private final boolean a;

    @Override // ne.y0
    public n1 d() {
        return null;
    }

    @Override // ne.y0
    public boolean b() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(b() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }

    public q0(boolean z) {
        this.a = z;
    }
}
