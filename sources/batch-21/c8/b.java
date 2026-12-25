package c8;

import com.module.event.LoginSuccessRequestDataEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ LoginSuccessRequestDataEvent b;

    public /* synthetic */ b(r rVar, LoginSuccessRequestDataEvent loginSuccessRequestDataEvent) {
        this.a = rVar;
        this.b = loginSuccessRequestDataEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r.I3(this.a, this.b);
    }
}
