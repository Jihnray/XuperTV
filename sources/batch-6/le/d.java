package le;

import java.util.Iterator;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class d<T> {
    public abstract Object a(T t, wd.d<? super t> dVar);

    public abstract Object c(Iterator<? extends T> it, wd.d<? super t> dVar);

    public final Object d(b<? extends T> bVar, wd.d<? super t> dVar) {
        Object objC = c(bVar.iterator(), dVar);
        if (objC == xd.b.c()) {
            return objC;
        }
        return t.a;
    }
}
