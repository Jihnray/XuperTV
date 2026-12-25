package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g0 {
    public static final String c(wd.d<?> dVar) {
        Object objA;
        if (dVar instanceof kotlinx.coroutines.internal.d) {
            return dVar.toString();
        }
        try {
            td.m.a aVar = td.m.a;
            objA = td.m.a(dVar + '@' + b(dVar));
        } catch (Throwable th) {
            td.m.a aVar2 = td.m.a;
            objA = td.m.a(td.n.a(th));
        }
        if (td.m.b(objA) != null) {
            objA = dVar.getClass().getName() + '@' + b(dVar);
        }
        return (String) objA;
    }

    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }
}
