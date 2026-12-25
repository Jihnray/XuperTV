package j3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c<T> implements b<T>, i3.a<T> {
    private static final c<Object> b = new c<>(null);
    private final T a;

    public static <T> b<T> a(T t) {
        return new c(d.c(t, "instance cannot be null"));
    }

    @Override // i3.a
    public T get() {
        return this.a;
    }

    private c(T t) {
        this.a = t;
    }
}
