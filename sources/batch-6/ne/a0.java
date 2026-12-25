package ne;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a0 {
    private static final List<z> a = le.j.h(le.h.c(ServiceLoader.load(z.class, z.class.getClassLoader()).iterator()));

    public static final void a(wd.g gVar, Throwable th) {
        Iterator<z> it = a.iterator();
        while (it.hasNext()) {
            try {
                it.next().r(gVar, th);
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, b0.b(th, th2));
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            td.m.a aVar = td.m.a;
            td.a.a(th, new k0(gVar));
            td.m.a(td.t.a);
        } catch (Throwable th3) {
            td.m.a aVar2 = td.m.a;
            td.m.a(td.n.a(th3));
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
