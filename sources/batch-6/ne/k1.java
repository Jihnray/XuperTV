package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k1 {
    private static final kotlinx.coroutines.internal.w a = new kotlinx.coroutines.internal.w("COMPLETING_ALREADY");
    public static final kotlinx.coroutines.internal.w b = new kotlinx.coroutines.internal.w("COMPLETING_WAITING_CHILDREN");
    private static final kotlinx.coroutines.internal.w c = new kotlinx.coroutines.internal.w("COMPLETING_RETRY");
    private static final kotlinx.coroutines.internal.w d = new kotlinx.coroutines.internal.w("TOO_LATE_TO_CANCEL");
    private static final kotlinx.coroutines.internal.w e = new kotlinx.coroutines.internal.w("SEALED");
    private static final q0 f = new q0(false);
    private static final q0 g = new q0(true);

    public static final Object g(Object obj) {
        return obj instanceof y0 ? new z0((y0) obj) : obj;
    }

    public static final Object h(Object obj) {
        y0 y0Var;
        z0 z0Var = obj instanceof z0 ? (z0) obj : null;
        return (z0Var == null || (y0Var = z0Var.a) == null) ? obj : y0Var;
    }
}
