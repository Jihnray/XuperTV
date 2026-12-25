package re;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j {
    private static final List<j> d = new ArrayList();
    Object a;
    q b;
    j c;

    static void b(j jVar) {
        jVar.a = null;
        jVar.b = null;
        jVar.c = null;
        List<j> list = d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(jVar);
            }
        }
    }

    static j a(q qVar, Object obj) {
        List<j> list = d;
        synchronized (list) {
            int size = list.size();
            if (size <= 0) {
                return new j(obj, qVar);
            }
            j jVarRemove = list.remove(size - 1);
            jVarRemove.a = obj;
            jVarRemove.b = qVar;
            jVarRemove.c = null;
            return jVarRemove;
        }
    }

    private j(Object obj, q qVar) {
        this.a = obj;
        this.b = qVar;
    }
}
