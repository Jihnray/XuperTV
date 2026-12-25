package g3;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k implements j3.b<Executor> {

    private static final class a {
        private static final k a = new k();
    }

    public static k a() {
        return a.a;
    }

    public static Executor b() {
        return (Executor) j3.d.c(j.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public Executor get() {
        return b();
    }
}
