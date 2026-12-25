package qb;

import java.util.WeakHashMap;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    private static long a = 0;
    private static int b = 30;
    private static final rb.e<String, d> c;
    private static final WeakHashMap<String, d> d;

    static {
        rb.e<String, d> eVar = new rb.e<>(b);
        eVar.a(a.e);
        c = eVar;
        d = new WeakHashMap<>();
    }

    public static final synchronized d b(d dVar) {
        rb.e<String, d> eVar;
        long j;
        k.f(dVar, "event");
        eVar = c;
        j = a;
        a = 1 + j;
        return eVar.put(String.valueOf(j), dVar);
    }
}
