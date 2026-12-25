package le;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h extends g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements b<T> {
        final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        public Iterator<T> iterator() {
            return this.a;
        }
    }

    public static <T> b<T> c(Iterator<? extends T> it) {
        kotlin.jvm.internal.k.f(it, "<this>");
        return d(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> b<T> d(b<? extends T> bVar) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        return bVar instanceof le.a ? bVar : new le.a(bVar);
    }
}
