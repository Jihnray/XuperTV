package h3;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class f {

    @AutoValue.Builder
    public static abstract class a {
        public abstract f a();

        public abstract a b(Iterable<g3.i> iterable);

        public abstract a c(byte[] bArr);
    }

    public abstract Iterable<g3.i> b();

    public abstract byte[] c();

    public static a a() {
        return new h3.a.b();
    }
}
