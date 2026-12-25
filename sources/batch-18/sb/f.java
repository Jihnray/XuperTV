package sb;

import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    private final c a;
    private final ee.a<t> b;

    public f(c cVar, ee.a<t> aVar) {
        k.f(cVar, "navigator");
        k.f(aVar, "action");
        this.a = cVar;
        this.b = aVar;
    }

    public final ee.a<t> a() {
        return this.b;
    }

    public boolean equals(Object obj) {
        return obj instanceof f ? k.a(((f) obj).a, this.a) : super.equals(obj);
    }

    public int hashCode() {
        return this.a.hashCode() + 1;
    }
}
