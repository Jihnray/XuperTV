package c4;

import a4.g;
import a4.u;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import l4.f;
import z3.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e extends g {
    private final u I;

    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    protected final boolean I() {
        return true;
    }

    public final int k() {
        return 203400000;
    }

    public e(Context context, Looper looper, a4.d dVar, u uVar, z3.c cVar, h hVar) {
        super(context, looper, 270, dVar, cVar, hVar);
        this.I = uVar;
    }

    protected final Bundle A() {
        return this.I.d();
    }

    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    public final x3.d[] v() {
        return f.b;
    }
}
