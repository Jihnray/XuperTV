package j3;

import javax.inject.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a<T> implements Provider<T>, i3.a<T> {
    private static final Object c = new Object();
    private volatile Provider<T> a;
    private volatile Object b = c;

    public static <P extends Provider<T>, T> i3.a<T> a(P p) {
        return p instanceof i3.a ? (i3.a) p : new a((Provider) d.b(p));
    }

    public static Object c(Object obj, Object obj2) {
        if (!(obj != c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // i3.a
    public T get() {
        Object obj = (T) this.b;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj2) {
                    obj = (T) this.a.get();
                    this.b = c(this.b, obj);
                    this.a = null;
                }
            }
        }
        return (T) obj;
    }

    private a(Provider<T> provider) {
        this.a = provider;
    }

    public static <P extends Provider<T>, T> Provider<T> b(P p) {
        d.b(p);
        if (p instanceof a) {
            return p;
        }
        return new a(p);
    }
}
