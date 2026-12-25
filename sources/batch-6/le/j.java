package le;

import ee.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ud.f0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j extends i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements Iterable<T>, fe.a {
        final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    public static <T> Iterable<T> e(b<? extends T> bVar) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        return new a(bVar);
    }

    public static <T, R> b<R> f(b<? extends T> bVar, l<? super T, ? extends R> lVar) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        kotlin.jvm.internal.k.f(lVar, "transform");
        return new k(bVar, lVar);
    }

    public static final <T, C extends Collection<? super T>> C g(b<? extends T> bVar, C c) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        kotlin.jvm.internal.k.f(c, "destination");
        Iterator it = bVar.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static <T> List<T> h(b<? extends T> bVar) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        return ud.j.j(i(bVar));
    }

    public static final <T> List<T> i(b<? extends T> bVar) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        return (List) g(bVar, new ArrayList());
    }

    public static <T> Set<T> j(b<? extends T> bVar) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        return f0.c((Set) g(bVar, new LinkedHashSet()));
    }
}
