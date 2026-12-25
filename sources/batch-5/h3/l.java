package h3;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l implements j3.b<k> {
    private final Provider<Context> a;
    private final Provider<i> b;

    public static l a(Provider<Context> provider, Provider<i> provider2) {
        return new l(provider, provider2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public k get() {
        return c((Context) this.a.get(), this.b.get());
    }

    public l(Provider<Context> provider, Provider<i> provider2) {
        this.a = provider;
        this.b = provider2;
    }
}
