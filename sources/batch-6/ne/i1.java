package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class i1 extends t implements p0, y0 {
    public j1 d;

    @Override // ne.y0
    public boolean b() {
        return true;
    }

    @Override // ne.y0
    public n1 d() {
        return null;
    }

    public final j1 t() {
        j1 j1Var = this.d;
        if (j1Var != null) {
            return j1Var;
        }
        kotlin.jvm.internal.k.u("job");
        return null;
    }

    public String toString() {
        return g0.a(this) + '@' + g0.b(this) + "[job@" + g0.b(t()) + ']';
    }

    public final void u(j1 j1Var) {
        this.d = j1Var;
    }

    @Override // ne.p0
    public void dispose() {
        t().k0(this);
    }
}
