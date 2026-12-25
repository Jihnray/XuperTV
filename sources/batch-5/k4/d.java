package k4;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends a4.g<g> {
    protected final String E() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }

    protected final String F() {
        return "com.google.android.gms.appset.service.START";
    }

    protected final boolean I() {
        return true;
    }

    public final boolean S() {
        return true;
    }

    public final int k() {
        return 212800000;
    }

    protected d(Context context, Looper looper, a4.d dVar, z3.c cVar, z3.h hVar) {
        super(context, looper, 300, dVar, cVar, hVar);
    }

    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }

    public final x3.d[] v() {
        return u3.g.b;
    }
}
