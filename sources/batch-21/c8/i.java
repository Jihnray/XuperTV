package c8;

import com.module.event.AuthAndSlbRefreshSource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ AuthAndSlbRefreshSource b;

    public /* synthetic */ i(r rVar, AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        this.a = rVar;
        this.b = authAndSlbRefreshSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r.P3(this.a, this.b);
    }
}
