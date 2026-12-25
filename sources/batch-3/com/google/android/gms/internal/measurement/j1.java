package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j1 extends p0 implements k1 {
    @Override // com.google.android.gms.internal.measurement.p0
    protected final boolean b(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) q0.a(parcel, Bundle.CREATOR);
        q0.c(parcel);
        a(bundle);
        parcel2.writeNoException();
        return true;
    }

    public j1() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }
}
