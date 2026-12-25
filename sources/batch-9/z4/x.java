package z4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class x<T> implements x5.b<T> {
    private static final Object c = new Object();
    private volatile Object a = c;
    private volatile x5.b<T> b;

    @Override // x5.b
    public T get() {
        T t = (T) this.a;
        Object obj = c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.a;
                if (t == obj) {
                    t = this.b.get();
                    this.a = t;
                    this.b = null;
                }
            }
        }
        return t;
    }

    public x(x5.b<T> bVar) {
        this.b = bVar;
    }
}
