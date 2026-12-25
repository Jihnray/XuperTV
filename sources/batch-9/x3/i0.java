package x3;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new h0[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        IBinder iBinderO = null;
        boolean zJ = false;
        boolean zJ2 = false;
        boolean zJ3 = false;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                b4.b.t(parcel, iN);
                            } else {
                                zJ3 = b4.b.j(parcel, iN);
                            }
                        } else {
                            iBinderO = b4.b.o(parcel, iN);
                        }
                    } else {
                        zJ2 = b4.b.j(parcel, iN);
                    }
                } else {
                    zJ = b4.b.j(parcel, iN);
                }
            } else {
                strD = b4.b.d(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new h0(strD, zJ, zJ2, iBinderO, zJ3);
    }
}
