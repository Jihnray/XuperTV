package g3;

import android.util.Base64;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class o {

    @AutoValue.Builder
    public static abstract class a {
        public abstract o a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(e3.d dVar);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract e3.d d();

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = b();
        objArr[1] = d();
        objArr[2] = c() == null ? "" : Base64.encodeToString(c(), 2);
        return String.format("TransportContext(%s, %s, %s)", objArr);
    }

    public static a a() {
        return new d.b().d(e3.d.a);
    }

    public boolean e() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    public o f(e3.d dVar) {
        return a().b(b()).d(dVar).c(c()).a();
    }
}
