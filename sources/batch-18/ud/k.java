package ud;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class k {
    public static final <T> Object[] a(T[] tArr, boolean z) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        if (z && kotlin.jvm.internal.k.a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return objArrCopyOf;
    }

    public static <T> List<T> b(T t) {
        List<T> listSingletonList = Collections.singletonList(t);
        kotlin.jvm.internal.k.e(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }
}
