package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m1 extends y {
    public abstract m1 k0();

    protected final String l0() {
        m1 m1VarK0;
        m1 m1VarC = o0.c();
        if (this == m1VarC) {
            return "Dispatchers.Main";
        }
        try {
            m1VarK0 = m1VarC.k0();
        } catch (UnsupportedOperationException unused) {
            m1VarK0 = null;
        }
        if (this != m1VarK0) {
            return null;
        }
        return "Dispatchers.Main.immediate";
    }

    @Override // ne.y
    public String toString() {
        String strL0 = l0();
        if (strL0 == null) {
            return g0.a(this) + '@' + g0.b(this);
        }
        return strL0;
    }
}
