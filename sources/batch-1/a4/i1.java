package a4;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i1 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j1 f145a;

    /* synthetic */ i1(j1 j1Var, h1 h1Var) {
        this.f145a = j1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f145a.f150f) {
                e1 e1Var = (e1) message.obj;
                g1 g1Var = (g1) this.f145a.f150f.get(e1Var);
                if (g1Var != null && g1Var.i()) {
                    if (g1Var.j()) {
                        g1Var.g("GmsClientSupervisor");
                    }
                    this.f145a.f150f.remove(e1Var);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.f145a.f150f) {
            e1 e1Var2 = (e1) message.obj;
            g1 g1Var2 = (g1) this.f145a.f150f.get(e1Var2);
            if (g1Var2 != null && g1Var2.a() == 3) {
                Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(e1Var2), new Exception());
                ComponentName componentNameB = g1Var2.b();
                if (componentNameB == null) {
                    componentNameB = e1Var2.b();
                }
                if (componentNameB == null) {
                    String strD = e1Var2.d();
                    n.i(strD);
                    componentNameB = new ComponentName(strD, "unknown");
                }
                g1Var2.onServiceDisconnected(componentNameB);
            }
        }
        return true;
    }
}
