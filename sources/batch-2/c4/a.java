package c4;

import a4.r;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends l4.a {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void g0(r rVar) {
        Parcel parcelB = b();
        l4.c.c(parcelB, rVar);
        i(1, parcelB);
    }
}
