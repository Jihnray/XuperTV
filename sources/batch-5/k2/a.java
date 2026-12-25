package k2;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static final a a = new a();
    private static d b;
    private static c c;

    private a() {
    }

    public final b a() {
        d dVar = b;
        if (dVar == null) {
            throw new NullPointerException("请设置： ProductAdapterFactory");
        }
        k.c(dVar);
        return dVar.a();
    }

    public final c b() {
        return c;
    }

    public final void c(c moduleBridging) {
        k.f(moduleBridging, "moduleBridging");
        c = moduleBridging;
    }

    public final void d(d factory) {
        k.f(factory, "factory");
        b = factory;
    }
}
