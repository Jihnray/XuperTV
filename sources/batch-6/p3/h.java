package p3;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h implements j3.b<String> {
    private final Provider<Context> a;

    public static h a(Provider<Context> provider) {
        return new h(provider);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public String get() {
        return c((Context) this.a.get());
    }

    public h(Provider<Context> provider) {
        this.a = provider;
    }

    public static String c(Context context) {
        return (String) j3.d.c(f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}
