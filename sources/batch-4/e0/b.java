package e0;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends a {
    public b(a aVar) {
        k.f(aVar, "initialExtras");
        a().putAll(aVar.a());
    }

    public final <T> void b(a.b<T> bVar, T t) {
        k.f(bVar, "key");
        a().put(bVar, t);
    }
}
