package f3;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class k {

    @AutoValue.Builder
    public static abstract class a {
        public abstract k a();

        public abstract a b(f3.a aVar);

        public abstract a c(b bVar);
    }

    public abstract f3.a b();

    public abstract b c();

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int a;

        b(int i8) {
            this.a = i8;
        }
    }

    public static a a() {
        return new e.b();
    }
}
