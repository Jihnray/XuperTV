package pd;

import io.appmetrica.analytics.idsync.impl.p;
import io.appmetrica.analytics.idsync.impl.y;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ y a;
    public final /* synthetic */ p b;

    public /* synthetic */ b(y yVar, p pVar) {
        this.a = yVar;
        this.b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.a, this.b);
    }
}
