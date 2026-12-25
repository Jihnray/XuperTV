package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r0 extends o0 implements t0 {
    r0(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.t0
    public final Bundle a(Bundle bundle) {
        Parcel parcelB = b();
        q0.e(parcelB, bundle);
        Parcel parcelG = g(1, parcelB);
        Bundle bundle2 = (Bundle) q0.a(parcelG, Bundle.CREATOR);
        parcelG.recycle();
        return bundle2;
    }
}
