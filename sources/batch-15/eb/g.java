package eb;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g {
    public static final g a = new g();

    private g() {
    }

    public final void a(Closeable... closeableArr) {
        kotlin.jvm.internal.k.f(closeableArr, "closeables");
        for (Closeable closeable : closeableArr) {
            if (closeable == null) {
                return;
            }
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
