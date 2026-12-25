package g5;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class c0 {

    @AutoValue
    public static abstract class a {
        public abstract String a();

        public abstract int c();

        public abstract b5.e d();

        public abstract String e();

        public abstract String f();

        public abstract String g();

        public static a b(String str, String str2, String str3, String str4, int i8, b5.e eVar) {
            return new x(str, str2, str3, str4, i8, eVar);
        }
    }

    @AutoValue
    public static abstract class b {
        public abstract int a();

        public abstract int b();

        public abstract long d();

        public abstract boolean e();

        public abstract String f();

        public abstract String g();

        public abstract String h();

        public abstract int i();

        public abstract long j();

        public static b c(int i8, String str, int i9, long j2, long j8, boolean z, int i10, String str2, String str3) {
            return new y(i8, str, i9, j2, j8, z, i10, str2, str3);
        }
    }

    @AutoValue
    public static abstract class c {
        public abstract boolean b();

        public abstract String c();

        public abstract String d();

        public static c a(String str, String str2, boolean z) {
            return new z(str, str2, z);
        }
    }

    public abstract a a();

    public abstract b c();

    public abstract c d();

    public static c0 b(a aVar, c cVar, b bVar) {
        return new w(aVar, cVar, bVar);
    }
}
