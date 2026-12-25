package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k {
    private static final Object a = new w("CONDITION_FALSE");
    private static final Object b = new w("LIST_EMPTY");

    public static final Object a() {
        return a;
    }

    public static final l b(Object obj) {
        l lVar;
        t tVar = obj instanceof t ? (t) obj : null;
        return (tVar == null || (lVar = tVar.a) == null) ? (l) obj : lVar;
    }
}
