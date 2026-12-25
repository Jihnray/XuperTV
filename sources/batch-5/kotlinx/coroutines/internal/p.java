package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import ne.m1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p {
    public static final p a;
    private static final boolean b = false;
    public static final m1 c;

    private p() {
    }

    static {
        p pVar = new p();
        a = pVar;
        x.e("kotlinx.coroutines.fast.service.loader", true);
        c = pVar.a();
    }

    private final m1 a() {
        Object next;
        m1 m1VarE;
        try {
            List<o> listC = b ? f.a.c() : le.e.h(le.e.c(ServiceLoader.load(o.class, o.class.getClassLoader()).iterator()));
            Iterator<T> it = listC.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((o) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((o) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            o oVar = (o) next;
            return (oVar == null || (m1VarE = q.e(oVar, listC)) == null) ? q.b(null, null, 3, null) : m1VarE;
        } catch (Throwable th) {
            return q.b(th, null, 2, null);
        }
    }
}
