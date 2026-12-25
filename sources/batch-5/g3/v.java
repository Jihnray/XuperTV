package g3;

import javax.inject.Provider;
import o3.l0;
import o3.p0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v implements j3.b<t> {
    private final Provider<r3.a> a;
    private final Provider<r3.a> b;
    private final Provider<n3.e> c;
    private final Provider<l0> d;
    private final Provider<p0> e;

    public static v a(Provider<r3.a> provider, Provider<r3.a> provider2, Provider<n3.e> provider3, Provider<l0> provider4, Provider<p0> provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(r3.a aVar, r3.a aVar2, n3.e eVar, l0 l0Var, p0 p0Var) {
        return new t(aVar, aVar2, eVar, l0Var, p0Var);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public t get() {
        return c((r3.a) this.a.get(), (r3.a) this.b.get(), (n3.e) this.c.get(), (l0) this.d.get(), (p0) this.e.get());
    }

    public v(Provider<r3.a> provider, Provider<r3.a> provider2, Provider<n3.e> provider3, Provider<l0> provider4, Provider<p0> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }
}
