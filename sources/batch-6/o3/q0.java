package o3;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q0 implements j3.b<p0> {
    private final Provider<Executor> a;
    private final Provider<p3.d> b;
    private final Provider<r0> c;
    private final Provider<q3.b> d;

    public static q0 a(Provider<Executor> provider, Provider<p3.d> provider2, Provider<r0> provider3, Provider<q3.b> provider4) {
        return new q0(provider, provider2, provider3, provider4);
    }

    public static p0 c(Executor executor, p3.d dVar, r0 r0Var, q3.b bVar) {
        return new p0(executor, dVar, r0Var, bVar);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public p0 get() {
        return c((Executor) this.a.get(), (p3.d) this.b.get(), (r0) this.c.get(), (q3.b) this.d.get());
    }

    public q0(Provider<Executor> provider, Provider<p3.d> provider2, Provider<r0> provider3, Provider<q3.b> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }
}
