package p3;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u0 implements j3.b<t0> {
    private final Provider<Context> a;
    private final Provider<String> b;
    private final Provider<Integer> c;

    public static u0 a(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        return new u0(provider, provider2, provider3);
    }

    public static t0 c(Context context, String str, int i) {
        return new t0(context, str, i);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public t0 get() {
        return c((Context) this.a.get(), (String) this.b.get(), ((Integer) this.c.get()).intValue());
    }

    public u0(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
    }
}
