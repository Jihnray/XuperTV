package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i3 extends a4.c {
    protected final String E() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    protected final String F() {
        return "com.google.android.gms.measurement.START";
    }

    public final int k() {
        return 12451000;
    }

    public i3(Context context, Looper looper, a4.c.a aVar, a4.c.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof r4.f ? (r4.f) iInterfaceQueryLocalInterface : new d3(iBinder);
    }
}
