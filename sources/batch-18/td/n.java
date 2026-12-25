package td;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n {
    public static final Object a(Throwable th) {
        kotlin.jvm.internal.k.f(th, "exception");
        return new m.b(th);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof m.b) {
            throw ((m.b) obj).a;
        }
    }
}
