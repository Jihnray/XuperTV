package a2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0000a<?>> f31a = new ArrayList();

    /* JADX INFO: renamed from: a2.a$a, reason: collision with other inner class name */
    private static final class C0000a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f32a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k1.d<T> f33b;

        boolean a(Class<?> cls) {
            return this.f32a.isAssignableFrom(cls);
        }

        C0000a(Class<T> cls, k1.d<T> dVar) {
            this.f32a = cls;
            this.f33b = dVar;
        }
    }

    public synchronized <T> void a(Class<T> cls, k1.d<T> dVar) {
        this.f31a.add(new C0000a<>(cls, dVar));
    }

    public synchronized <T> k1.d<T> b(Class<T> cls) {
        for (C0000a<?> c0000a : this.f31a) {
            if (c0000a.a(cls)) {
                return (k1.d<T>) c0000a.f33b;
            }
        }
        return null;
    }
}
