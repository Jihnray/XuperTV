package a4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j1 extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("connectionStatus")
    private final HashMap f150f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Handler f152h;
    private final i1 i;
    private final d4.b j;
    private final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f153l;

    @Override // a4.h
    protected final void d(e1 e1Var, ServiceConnection serviceConnection, String str) {
        n.j(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f150f) {
            g1 g1Var = (g1) this.f150f.get(e1Var);
            if (g1Var == null) {
                throw new IllegalStateException("Nonexistent connection status for service config: " + e1Var.toString());
            }
            if (!g1Var.h(serviceConnection)) {
                throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + e1Var.toString());
            }
            g1Var.f(serviceConnection, str);
            if (g1Var.i()) {
                this.f152h.sendMessageDelayed(this.f152h.obtainMessage(0, e1Var), this.k);
            }
        }
    }

    @Override // a4.h
    protected final boolean f(e1 e1Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        n.j(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f150f) {
            g1 g1Var = (g1) this.f150f.get(e1Var);
            if (g1Var == null) {
                g1Var = new g1(this, e1Var);
                g1Var.d(serviceConnection, serviceConnection, str);
                g1Var.e(str, executor);
                this.f150f.put(e1Var, g1Var);
            } else {
                this.f152h.removeMessages(0, e1Var);
                if (g1Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + e1Var.toString());
                }
                g1Var.d(serviceConnection, serviceConnection, str);
                int iA = g1Var.a();
                if (iA == 1) {
                    serviceConnection.onServiceConnected(g1Var.b(), g1Var.c());
                } else if (iA == 2) {
                    g1Var.e(str, executor);
                }
            }
            zJ = g1Var.j();
        }
        return zJ;
    }

    j1(Context context, Looper looper) {
        i1 i1Var = new i1(this, null);
        this.i = i1Var;
        this.f151g = context.getApplicationContext();
        this.f152h = new n4.e(looper, i1Var);
        this.j = d4.b.b();
        this.k = 5000L;
        this.f153l = 300000L;
    }
}
