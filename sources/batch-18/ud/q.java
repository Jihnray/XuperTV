package ud;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class q extends p {
    public static <T> boolean o(Collection<? super T> collection, Iterable<? extends T> iterable) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        kotlin.jvm.internal.k.f(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean p(Collection<? super T> collection, T[] tArr) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        kotlin.jvm.internal.k.f(tArr, "elements");
        return collection.addAll(g.a(tArr));
    }

    public static final <T> Collection<T> q(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : t.S(iterable);
    }

    public static final <T> boolean r(Collection<? super T> collection, Iterable<? extends T> iterable) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        kotlin.jvm.internal.k.f(iterable, "elements");
        return collection.retainAll(q(iterable));
    }
}
