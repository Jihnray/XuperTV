package ea;

import core.request.result.ActiveResult;
import core.request.result.LoginResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ActiveResult b;
    public final /* synthetic */ LoginResult c;
    public final /* synthetic */ String d;

    public /* synthetic */ a(boolean z, ActiveResult activeResult, LoginResult loginResult, String str) {
        this.a = z;
        this.b = activeResult;
        this.c = loginResult;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.g(this.a, this.b, this.c, this.d);
    }
}
