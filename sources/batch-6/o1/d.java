package o1;

import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d implements o1.a.InterfaceC0007a {
    private final long a;
    private final a b;

    public interface a {
        File a();
    }

    @Override // o1.a.InterfaceC0007a
    public o1.a a() {
        File fileA = this.b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.a);
        }
        return null;
    }

    public d(a aVar, long j) {
        this.a = j;
        this.b = aVar;
    }
}
