package a4;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w0 extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f195b;

    @Override // a4.j
    public final void C(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // a4.j
    public final void K(int i, IBinder iBinder, Bundle bundle) {
        n.j(this.f194a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f194a.N(i, iBinder, bundle, this.f195b);
        this.f194a = null;
    }

    @Override // a4.j
    public final void S(int i, IBinder iBinder, a1 a1Var) {
        c cVar = this.f194a;
        n.j(cVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        n.i(a1Var);
        c.c0(cVar, a1Var);
        K(i, iBinder, a1Var.f77a);
    }

    public w0(c cVar, int i) {
        this.f194a = cVar;
        this.f195b = i;
    }
}
