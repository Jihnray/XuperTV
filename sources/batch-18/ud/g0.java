package ud;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class g0 {
    public static final <T> Set<T> a(T t) {
        Set<T> setSingleton = Collections.singleton(t);
        kotlin.jvm.internal.k.e(setSingleton, "singleton(element)");
        return setSingleton;
    }
}
