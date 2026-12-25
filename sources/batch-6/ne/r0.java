package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class r0 extends y {
    private long c;
    private boolean d;
    private kotlinx.coroutines.internal.a<m0<?>> e;

    private final long l0(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public void shutdown() {
    }

    public static /* synthetic */ void p0(r0 r0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        r0Var.o0(z);
    }

    public final void k0(boolean z) {
        long jL0 = this.c - l0(z);
        this.c = jL0;
        if (jL0 <= 0 && this.d) {
            shutdown();
        }
    }

    public final void m0(m0<?> m0Var) {
        kotlinx.coroutines.internal.a<m0<?>> aVar = this.e;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a<>();
            this.e = aVar;
        }
        aVar.a(m0Var);
    }

    protected long n0() {
        kotlinx.coroutines.internal.a<m0<?>> aVar = this.e;
        return (aVar == null || aVar.c()) ? Long.MAX_VALUE : 0L;
    }

    public final void o0(boolean z) {
        this.c += l0(z);
        if (z) {
            return;
        }
        this.d = true;
    }

    public final boolean q0() {
        return this.c >= l0(true);
    }

    public final boolean r0() {
        kotlinx.coroutines.internal.a<m0<?>> aVar = this.e;
        if (aVar != null) {
            return aVar.c();
        }
        return true;
    }

    public final boolean s0() {
        m0 m0Var;
        kotlinx.coroutines.internal.a<m0<?>> aVar = this.e;
        if (aVar == null || (m0Var = (m0) aVar.d()) == null) {
            return false;
        }
        m0Var.run();
        return true;
    }
}
