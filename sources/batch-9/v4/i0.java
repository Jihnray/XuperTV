package v4;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i0 implements Runnable {
    final /* synthetic */ h0 a;
    final /* synthetic */ Callable b;

    i0(h0 h0Var, Callable callable) {
        this.a = h0Var;
        this.b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.s(this.b.call());
        } catch (Exception e) {
            this.a.r(e);
        } catch (Throwable th) {
            this.a.r(new RuntimeException(th));
        }
    }
}
