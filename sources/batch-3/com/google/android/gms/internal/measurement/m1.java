package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m1 extends p0 implements n1 {
    @Override // com.google.android.gms.internal.measurement.p0
    protected final boolean b(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            Bundle bundle = (Bundle) q0.a(parcel, Bundle.CREATOR);
            long j = parcel.readLong();
            q0.c(parcel);
            j(string, string2, bundle, j);
            parcel2.writeNoException();
        } else {
            if (i != 2) {
                return false;
            }
            int iE = e();
            parcel2.writeNoException();
            parcel2.writeInt(iE);
        }
        return true;
    }

    public m1() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }
}
