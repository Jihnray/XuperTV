package g6;

import com.google.auto.value.AutoValue;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
abstract class f {
    f() {
    }

    @Nonnull
    public abstract String b();

    @Nonnull
    public abstract String c();

    static f a(String str, String str2) {
        return new a(str, str2);
    }
}
