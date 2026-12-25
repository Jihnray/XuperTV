package ec;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m {
    public static final m a;
    private static final String b;
    private static final ConcurrentHashMap<String, zb.a> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static zb.a f549d;

    private m() {
    }

    static {
        m mVar = new m();
        a = mVar;
        b = mVar.getClass().getSimpleName();
        c = new ConcurrentHashMap<>();
        f549d = new a();
    }

    public final void a(String str, zb.a aVar) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(aVar, "httpCallback");
        c.put(str, aVar);
    }

    public final zb.a b() {
        return f549d;
    }

    public final ConcurrentHashMap<String, zb.a> c() {
        return c;
    }

    public final void d(String str) {
        kotlin.jvm.internal.k.f(str, "session");
        c.remove(str);
    }
}
