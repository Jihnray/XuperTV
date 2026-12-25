package ud;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class c0 extends b0 {
    public static <K, V> Map<K, V> d() {
        w wVar = w.a;
        kotlin.jvm.internal.k.d(wVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return wVar;
    }

    public static <K, V> HashMap<K, V> e(td.l<? extends K, ? extends V>... lVarArr) {
        kotlin.jvm.internal.k.f(lVarArr, "pairs");
        HashMap<K, V> map = new HashMap<>(b0.a(lVarArr.length));
        k(map, lVarArr);
        return map;
    }

    public static <K, V> Map<K, V> f(td.l<? extends K, ? extends V>... lVarArr) {
        kotlin.jvm.internal.k.f(lVarArr, "pairs");
        return lVarArr.length > 0 ? o(lVarArr, new LinkedHashMap(b0.a(lVarArr.length))) : d();
    }

    public static <K, V> Map<K, V> g(td.l<? extends K, ? extends V>... lVarArr) {
        kotlin.jvm.internal.k.f(lVarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(b0.a(lVarArr.length));
        k(linkedHashMap, lVarArr);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> h(Map<K, ? extends V> map) {
        kotlin.jvm.internal.k.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : b0.c(map);
        }
        return d();
    }

    public static <K, V> Map<K, V> i(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        kotlin.jvm.internal.k.f(map, "<this>");
        kotlin.jvm.internal.k.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final <K, V> void j(Map<? super K, ? super V> map, Iterable<? extends td.l<? extends K, ? extends V>> iterable) {
        kotlin.jvm.internal.k.f(map, "<this>");
        kotlin.jvm.internal.k.f(iterable, "pairs");
        for (td.l<? extends K, ? extends V> lVar : iterable) {
            map.put(lVar.a(), lVar.b());
        }
    }

    public static final <K, V> void k(Map<? super K, ? super V> map, td.l<? extends K, ? extends V>[] lVarArr) {
        kotlin.jvm.internal.k.f(map, "<this>");
        kotlin.jvm.internal.k.f(lVarArr, "pairs");
        for (td.l<? extends K, ? extends V> lVar : lVarArr) {
            map.put(lVar.a(), lVar.b());
        }
    }

    public static <K, V> Map<K, V> l(Iterable<? extends td.l<? extends K, ? extends V>> iterable) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return h(m(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return d();
        }
        if (size != 1) {
            return m(iterable, new LinkedHashMap(b0.a(collection.size())));
        }
        return b0.b(iterable instanceof List ? (td.l<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M m(Iterable<? extends td.l<? extends K, ? extends V>> iterable, M m) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        kotlin.jvm.internal.k.f(m, "destination");
        j(m, iterable);
        return m;
    }

    public static <K, V> Map<K, V> n(Map<? extends K, ? extends V> map) {
        kotlin.jvm.internal.k.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? p(map) : b0.c(map);
        }
        return d();
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M o(td.l<? extends K, ? extends V>[] lVarArr, M m) {
        kotlin.jvm.internal.k.f(lVarArr, "<this>");
        kotlin.jvm.internal.k.f(m, "destination");
        k(m, lVarArr);
        return m;
    }

    public static <K, V> Map<K, V> p(Map<? extends K, ? extends V> map) {
        kotlin.jvm.internal.k.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
