package t4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g extends l4.a {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void g0(j jVar, f fVar) {
        Parcel parcelB = b();
        l4.c.c(parcelB, jVar);
        l4.c.d(parcelB, fVar);
        g(12, parcelB);
    }
}
