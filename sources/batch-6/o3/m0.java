package o3;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m0 implements j3.b<l0> {
    private final Provider<Context> a;
    private final Provider<h3.e> b;
    private final Provider<p3.d> c;
    private final Provider<r0> d;
    private final Provider<Executor> e;
    private final Provider<q3.b> f;
    private final Provider<r3.a> g;
    private final Provider<r3.a> h;
    private final Provider<p3.c> i;

    public static m0 a(Provider<Context> provider, Provider<h3.e> provider2, Provider<p3.d> provider3, Provider<r0> provider4, Provider<Executor> provider5, Provider<q3.b> provider6, Provider<r3.a> provider7, Provider<r3.a> provider8, Provider<p3.c> provider9) {
        return new m0(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static l0 c(Context context, h3.e eVar, p3.d dVar, r0 r0Var, Executor executor, q3.b bVar, r3.a aVar, r3.a aVar2, p3.c cVar) {
        return new l0(context, eVar, dVar, r0Var, executor, bVar, aVar, aVar2, cVar);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public l0 get() {
        return c((Context) this.a.get(), (h3.e) this.b.get(), (p3.d) this.c.get(), (r0) this.d.get(), (Executor) this.e.get(), (q3.b) this.f.get(), (r3.a) this.g.get(), (r3.a) this.h.get(), (p3.c) this.i.get());
    }

    public m0(Provider<Context> provider, Provider<h3.e> provider2, Provider<p3.d> provider3, Provider<r0> provider4, Provider<Executor> provider5, Provider<q3.b> provider6, Provider<r3.a> provider7, Provider<r3.a> provider8, Provider<p3.c> provider9) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
        this.f = provider6;
        this.g = provider7;
        this.h = provider8;
        this.i = provider9;
    }
}
