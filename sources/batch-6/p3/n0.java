package p3;

import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n0 implements j3.b<m0> {
    private final Provider<r3.a> a;
    private final Provider<r3.a> b;
    private final Provider<e> c;
    private final Provider<t0> d;
    private final Provider<String> e;

    public static n0 a(Provider<r3.a> provider, Provider<r3.a> provider2, Provider<e> provider3, Provider<t0> provider4, Provider<String> provider5) {
        return new n0(provider, provider2, provider3, provider4, provider5);
    }

    public static m0 c(r3.a aVar, r3.a aVar2, Object obj, Object obj2, i3.a<String> aVar3) {
        return new m0(aVar, aVar2, (e) obj, (t0) obj2, aVar3);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public m0 get() {
        return c((r3.a) this.a.get(), (r3.a) this.b.get(), this.c.get(), this.d.get(), j3.a.a(this.e));
    }

    public n0(Provider<r3.a> provider, Provider<r3.a> provider2, Provider<e> provider3, Provider<t0> provider4, Provider<String> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }
}
