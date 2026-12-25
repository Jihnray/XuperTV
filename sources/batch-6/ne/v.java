package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v {
    public static final <T> Object a(Object obj, wd.d<? super T> dVar) {
        if (!(obj instanceof r)) {
            return td.m.a(obj);
        }
        td.m.a aVar = td.m.a;
        return td.m.a(td.n.a(((r) obj).a));
    }

    public static /* synthetic */ Object d(Object obj, ee.l lVar, int i, Object obj2) {
        if ((i & 1) != 0) {
            lVar = null;
        }
        return b(obj, lVar);
    }

    public static final <T> Object b(Object obj, ee.l<? super Throwable, td.t> lVar) {
        Throwable thB = td.m.b(obj);
        if (thB == null) {
            if (lVar != null) {
                return new s(obj, lVar);
            }
            return obj;
        }
        return new r(thB, false, 2, null);
    }

    public static final <T> Object c(Object obj, j<?> jVar) {
        Throwable thB = td.m.b(obj);
        if (thB != null) {
            return new r(thB, false, 2, null);
        }
        return obj;
    }
}
