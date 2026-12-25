package le;

import ee.p;
import java.util.Iterator;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements b<T> {
        final /* synthetic */ p a;

        public a(p pVar) {
            this.a = pVar;
        }

        public Iterator<T> iterator() {
            return f.a(this.a);
        }
    }

    public static final <T> Iterator<T> a(p<? super d<? super T>, ? super wd.d<? super t>, ? extends Object> pVar) {
        kotlin.jvm.internal.k.f(pVar, "block");
        c cVar = new c();
        cVar.h(xd.b.a(pVar, cVar, cVar));
        return cVar;
    }

    public static <T> b<T> b(p<? super d<? super T>, ? super wd.d<? super t>, ? extends Object> pVar) {
        kotlin.jvm.internal.k.f(pVar, "block");
        return new a(pVar);
    }
}
