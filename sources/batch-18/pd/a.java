package pd;

import io.appmetrica.analytics.idsync.impl.p;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ p a;
    public final /* synthetic */ RequestConfig b;

    public /* synthetic */ a(p pVar, RequestConfig requestConfig) {
        this.a = pVar;
        this.b = requestConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.a, this.b);
    }
}
