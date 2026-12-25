package h3;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j implements j3.b<i> {
    private final Provider<Context> a;
    private final Provider<r3.a> b;
    private final Provider<r3.a> c;

    public static j a(Provider<Context> provider, Provider<r3.a> provider2, Provider<r3.a> provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, r3.a aVar, r3.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public i get() {
        return c((Context) this.a.get(), (r3.a) this.b.get(), (r3.a) this.c.get());
    }

    public j(Provider<Context> provider, Provider<r3.a> provider2, Provider<r3.a> provider3) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
    }
}
