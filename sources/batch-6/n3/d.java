package n3;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import o3.r0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements j3.b<c> {
    private final Provider<Executor> a;
    private final Provider<h3.e> b;
    private final Provider<r0> c;
    private final Provider<p3.d> d;
    private final Provider<q3.b> e;

    public static d a(Provider<Executor> provider, Provider<h3.e> provider2, Provider<r0> provider3, Provider<p3.d> provider4, Provider<q3.b> provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, h3.e eVar, r0 r0Var, p3.d dVar, q3.b bVar) {
        return new c(executor, eVar, r0Var, dVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public c get() {
        return c((Executor) this.a.get(), (h3.e) this.b.get(), (r0) this.c.get(), (p3.d) this.d.get(), (q3.b) this.e.get());
    }

    public d(Provider<Executor> provider, Provider<h3.e> provider2, Provider<r0> provider3, Provider<p3.d> provider4, Provider<q3.b> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }
}
