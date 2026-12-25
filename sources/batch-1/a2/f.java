package a2;

import java.util.ArrayList;
import java.util.List;
import k1.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f45a = new ArrayList();

    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f46a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k<T> f47b;

        boolean a(Class<?> cls) {
            return this.f46a.isAssignableFrom(cls);
        }

        a(Class<T> cls, k<T> kVar) {
            this.f46a = cls;
            this.f47b = kVar;
        }
    }

    public synchronized <Z> void a(Class<Z> cls, k<Z> kVar) {
        this.f45a.add(new a<>(cls, kVar));
    }

    public synchronized <Z> k<Z> b(Class<Z> cls) {
        int size = this.f45a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.f45a.get(i);
            if (aVar.a(cls)) {
                return (k<Z>) aVar.f47b;
            }
        }
        return null;
    }
}
