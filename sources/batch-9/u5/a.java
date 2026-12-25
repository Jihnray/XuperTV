package u5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a<T> {
    private final Class<T> a;
    private final T b;

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.a, this.b);
    }

    public T a() {
        return this.b;
    }

    public Class<T> b() {
        return this.a;
    }
}
