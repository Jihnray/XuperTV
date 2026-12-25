package n3;

import android.content.Context;
import javax.inject.Provider;
import o3.r0;
import o3.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i implements j3.b<r0> {
    private final Provider<Context> a;
    private final Provider<p3.d> b;
    private final Provider<z> c;
    private final Provider<r3.a> d;

    public static i a(Provider<Context> provider, Provider<p3.d> provider2, Provider<z> provider3, Provider<r3.a> provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public r0 get() {
        return c((Context) this.a.get(), (p3.d) this.b.get(), (z) this.c.get(), (r3.a) this.d.get());
    }

    public i(Provider<Context> provider, Provider<p3.d> provider2, Provider<z> provider3, Provider<r3.a> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static r0 c(Context context, p3.d dVar, z zVar, r3.a aVar) {
        return (r0) j3.d.c(h.a(context, dVar, zVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }
}
