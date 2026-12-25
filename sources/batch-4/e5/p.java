package e5;

import com.google.auto.value.AutoValue;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class p {
    public abstract g5.a0 b();

    public abstract File c();

    public abstract String d();

    public static p a(g5.a0 a0Var, String str, File file) {
        return new b(a0Var, str, file);
    }
}
