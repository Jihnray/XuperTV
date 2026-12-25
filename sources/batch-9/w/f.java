package w;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f<T> extends e<T> {
    private final Object c;

    @Override // w.e
    public boolean a(T t) {
        boolean zA;
        synchronized (this.c) {
            zA = super.a(t);
        }
        return zA;
    }

    @Override // w.e
    public T b() {
        T t;
        synchronized (this.c) {
            t = (T) super.b();
        }
        return t;
    }

    public f(int i) {
        super(i);
        this.c = new Object();
    }
}
