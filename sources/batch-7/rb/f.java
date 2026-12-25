package rb;

import android.content.Context;
import com.therouter.inject.RouterInject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ RouterInject a;
    public final /* synthetic */ Context b;

    public /* synthetic */ f(RouterInject routerInject, Context context) {
        this.a = routerInject;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RouterInject.a(this.a, this.b);
    }
}
