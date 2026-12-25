package a4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g1 implements ServiceConnection, k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f131a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f132b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f134d;
    private final e1 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ j1 f136g;

    public final int a() {
        return this.f132b;
    }

    public final ComponentName b() {
        return this.f135f;
    }

    public final IBinder c() {
        return this.f134d;
    }

    public final void e(String str, Executor executor) {
        this.f132b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (e4.k.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            j1 j1Var = this.f136g;
            boolean zD = j1Var.j.d(j1Var.f151g, str, this.e.c(j1Var.f151g), this, this.e.a(), executor);
            this.f133c = zD;
            if (zD) {
                this.f136g.f152h.sendMessageDelayed(this.f136g.f152h.obtainMessage(1, this.e), this.f136g.f153l);
            } else {
                this.f132b = 2;
                try {
                    j1 j1Var2 = this.f136g;
                    j1Var2.j.c(j1Var2.f151g, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final boolean j() {
        return this.f133c;
    }

    public g1(j1 j1Var, e1 e1Var) {
        this.f136g = j1Var;
        this.e = e1Var;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f131a.put(serviceConnection, serviceConnection2);
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f131a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.f136g.f152h.removeMessages(1, this.e);
        j1 j1Var = this.f136g;
        j1Var.j.c(j1Var.f151g, this);
        this.f133c = false;
        this.f132b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f131a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f131a.isEmpty();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f136g.f150f) {
            this.f136g.f152h.removeMessages(1, this.e);
            this.f134d = iBinder;
            this.f135f = componentName;
            Iterator it = this.f131a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.f132b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f136g.f150f) {
            this.f136g.f152h.removeMessages(1, this.e);
            this.f134d = null;
            this.f135f = componentName;
            Iterator it = this.f131a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.f132b = 2;
        }
    }
}
