package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b0 {
    public static final void a(wd.g gVar, Throwable th) {
        try {
            z zVar = (z) gVar.a(z.a0);
            if (zVar != null) {
                zVar.r(gVar, th);
            } else {
                a0.a(gVar, th);
            }
        } catch (Throwable th2) {
            a0.a(gVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        td.a.a(runtimeException, th);
        return runtimeException;
    }
}
