package k4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g extends a {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.appset.internal.IAppSetService");
    }

    public final void i(u3.c cVar, f fVar) {
        Parcel parcelB = b();
        c.b(parcelB, cVar);
        c.c(parcelB, fVar);
        g(1, parcelB);
    }
}
