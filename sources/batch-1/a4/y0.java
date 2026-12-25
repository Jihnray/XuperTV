package a4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y0 extends l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ c f200h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(c cVar, int i, IBinder iBinder, Bundle bundle) {
        super(cVar, i, bundle);
        this.f200h = cVar;
        this.f199g = iBinder;
    }

    @Override // a4.l0
    protected final void f(x3.b bVar) {
        if (this.f200h.v != null) {
            this.f200h.v.g(bVar);
        }
        this.f200h.L(bVar);
    }

    @Override // a4.l0
    protected final boolean g() {
        try {
            IBinder iBinder = this.f199g;
            n.i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f200h.E().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f200h.E() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceS = this.f200h.s(this.f199g);
            if (iInterfaceS == null || !(c.g0(this.f200h, 2, 4, iInterfaceS) || c.g0(this.f200h, 3, 4, iInterfaceS))) {
                return false;
            }
            this.f200h.f95z = null;
            Bundle bundleX = this.f200h.x();
            c cVar = this.f200h;
            if (cVar.u == null) {
                return true;
            }
            cVar.u.i(bundleX);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
