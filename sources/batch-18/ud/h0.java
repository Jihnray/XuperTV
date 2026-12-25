package ud;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class h0 extends g0 {
    public static <T> Set<T> b() {
        return x.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Set<T> c(Set<? extends T> set) {
        kotlin.jvm.internal.k.f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : g0.a(set.iterator().next());
        }
        return b();
    }

    public static <T> Set<T> d(T... tArr) {
        kotlin.jvm.internal.k.f(tArr, "elements");
        return tArr.length > 0 ? h.x(tArr) : b();
    }
}
