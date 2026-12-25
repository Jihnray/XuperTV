package a4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class p1 extends n4.b implements q1 {
    @Override // n4.b
    protected final boolean b(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            h4.a aVarE = e();
            parcel2.writeNoException();
            n4.c.e(parcel2, aVarE);
        } else {
            if (i != 2) {
                return false;
            }
            int iD = d();
            parcel2.writeNoException();
            parcel2.writeInt(iD);
        }
        return true;
    }

    public p1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static q1 g(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof q1 ? (q1) iInterfaceQueryLocalInterface : new o1(iBinder);
    }
}
