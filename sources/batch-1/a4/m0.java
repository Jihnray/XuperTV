package a4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m0 extends n4.b implements j {
    @Override // n4.b
    protected final boolean b(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) n4.c.a(parcel, Bundle.CREATOR);
            n4.c.b(parcel);
            K(i3, strongBinder, bundle);
        } else if (i == 2) {
            int i4 = parcel.readInt();
            Bundle bundle2 = (Bundle) n4.c.a(parcel, Bundle.CREATOR);
            n4.c.b(parcel);
            C(i4, bundle2);
        } else {
            if (i != 3) {
                return false;
            }
            int i5 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            a1 a1Var = (a1) n4.c.a(parcel, a1.CREATOR);
            n4.c.b(parcel);
            S(i5, strongBinder2, a1Var);
        }
        parcel2.writeNoException();
        return true;
    }

    public m0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }
}
