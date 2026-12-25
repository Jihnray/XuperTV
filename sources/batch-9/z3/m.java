package z3;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class m implements Executor {
    public final /* synthetic */ Handler a;

    public /* synthetic */ m(Handler handler) {
        this.a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }
}
