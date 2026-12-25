package n3;

import javax.inject.Provider;
import o3.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g implements j3.b<z> {
    private final Provider<r3.a> a;

    public static g b(Provider<r3.a> provider) {
        return new g(provider);
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public z get() {
        return a((r3.a) this.a.get());
    }

    public g(Provider<r3.a> provider) {
        this.a = provider;
    }

    public static z a(r3.a aVar) {
        return (z) j3.d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }
}
