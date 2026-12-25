package ud;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class l extends k {
    public static <T> ArrayList<T> c(T... tArr) {
        kotlin.jvm.internal.k.f(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new c(tArr, true));
    }

    public static final <T> Collection<T> d(T[] tArr) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        return new c(tArr, false);
    }

    public static <T> List<T> e() {
        return v.a;
    }

    public static je.c f(Collection<?> collection) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        return new je.c(0, collection.size() - 1);
    }

    public static <T> int g(List<? extends T> list) {
        kotlin.jvm.internal.k.f(list, "<this>");
        return list.size() - 1;
    }

    public static <T> List<T> h(T... tArr) {
        kotlin.jvm.internal.k.f(tArr, "elements");
        return tArr.length > 0 ? g.a(tArr) : e();
    }

    public static <T> List<T> i(T... tArr) {
        kotlin.jvm.internal.k.f(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new c(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> j(List<? extends T> list) {
        kotlin.jvm.internal.k.f(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : k.b(list.get(0));
        }
        return e();
    }

    public static void k() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void l() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
