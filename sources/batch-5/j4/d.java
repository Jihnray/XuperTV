package j4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends a implements f {
    @Override // j4.f
    public final String d() {
        Parcel parcelG = g(1, b());
        String string = parcelG.readString();
        parcelG.recycle();
        return string;
    }

    @Override // j4.f
    public final boolean e() {
        Parcel parcelG = g(6, b());
        boolean zB = c.b(parcelG);
        parcelG.recycle();
        return zB;
    }

    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // j4.f
    public final boolean u(boolean z) {
        Parcel parcelB = b();
        c.a(parcelB, true);
        Parcel parcelG = g(2, parcelB);
        boolean zB = c.b(parcelG);
        parcelG.recycle();
        return zB;
    }
}
