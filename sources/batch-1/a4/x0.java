package a4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f197b;

    public x0(c cVar, int i) {
        this.f197b = cVar;
        this.f196a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar = this.f197b;
        if (iBinder == null) {
            c.d0(cVar, 16);
            return;
        }
        synchronized (cVar.n) {
            c cVar2 = this.f197b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            cVar2.f91o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof k)) ? new n0(iBinder) : (k) iInterfaceQueryLocalInterface;
        }
        this.f197b.e0(0, null, this.f196a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f197b.n) {
            this.f197b.f91o = null;
        }
        Handler handler = this.f197b.f90l;
        handler.sendMessage(handler.obtainMessage(6, this.f196a, 1));
    }
}
