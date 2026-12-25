package c8;

import core.request.result.ActiveResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ ActiveResult b;

    public /* synthetic */ j(r rVar, ActiveResult activeResult) {
        this.a = rVar;
        this.b = activeResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r.B3(this.a, this.b);
    }
}
