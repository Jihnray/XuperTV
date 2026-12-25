package g3;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
abstract class n {

    @AutoValue.Builder
    public static abstract class a {
        public abstract n a();

        abstract a b(e3.b bVar);

        abstract a c(e3.c<?> cVar);

        abstract a d(e3.e<?, byte[]> eVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public abstract e3.b b();

    abstract e3.c<?> c();

    abstract e3.e<?, byte[]> e();

    public abstract o f();

    public abstract String g();

    public static a a() {
        return new c.b();
    }

    public byte[] d() {
        return (byte[]) e().apply(c().b());
    }
}
