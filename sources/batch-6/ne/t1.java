package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t1 {
    public static final t1 a = new t1();
    private static final ThreadLocal<r0> b = new ThreadLocal<>();

    private t1() {
    }

    public final r0 a() {
        ThreadLocal<r0> threadLocal = b;
        r0 r0Var = threadLocal.get();
        if (r0Var != null) {
            return r0Var;
        }
        r0 r0VarA = u0.a();
        threadLocal.set(r0VarA);
        return r0VarA;
    }

    public final void b() {
        b.set(null);
    }

    public final void c(r0 r0Var) {
        b.set(r0Var);
    }
}
