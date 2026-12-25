package m1;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s {
    private final Map<k1.f, l<?>> a = new HashMap();
    private final Map<k1.f, l<?>> b = new HashMap();

    private Map<k1.f, l<?>> b(boolean z) {
        return z ? this.b : this.a;
    }

    s() {
    }

    l<?> a(k1.f fVar, boolean z) {
        return b(z).get(fVar);
    }

    void c(k1.f fVar, l<?> lVar) {
        b(lVar.p()).put(fVar, lVar);
    }

    void d(k1.f fVar, l<?> lVar) {
        Map<k1.f, l<?>> mapB = b(lVar.p());
        if (lVar.equals(mapB.get(fVar))) {
            mapB.remove(fVar);
        }
    }
}
