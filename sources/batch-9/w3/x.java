package w3;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x {

    @GuardedBy("MessengerIpcClient.class")
    private static x e;
    private final Context a;
    private final ScheduledExecutorService b;

    @GuardedBy("this")
    private r c = new r(this, null);

    @GuardedBy("this")
    private int d = 1;

    private final synchronized int f() {
        int i;
        i = this.d;
        this.d = i + 1;
        return i;
    }

    private final synchronized <T> Task<T> g(u<T> uVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(uVar);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 9);
            sb.append("Queueing ");
            sb.append(strValueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.c.g(uVar)) {
            r rVar = new r(this, null);
            this.c = rVar;
            rVar.g(uVar);
        }
        return uVar.b.a();
    }

    public static synchronized x b(Context context) {
        if (e == null) {
            m4.e.a();
            e = new x(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new f4.a("MessengerIpcClient"))));
        }
        return e;
    }

    public final Task<Void> c(int i, Bundle bundle) {
        return g(new t(f(), 2, bundle));
    }

    public final Task<Bundle> d(int i, Bundle bundle) {
        return g(new w(f(), 1, bundle));
    }

    x(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }
}
