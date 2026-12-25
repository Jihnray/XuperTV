package e3;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class c<T> {
    public abstract Integer a();

    public abstract T b();

    public abstract d c();

    public static <T> c<T> d(T t) {
        return new a(null, t, d.DEFAULT);
    }

    public static <T> c<T> e(T t) {
        return new a(null, t, d.HIGHEST);
    }
}
