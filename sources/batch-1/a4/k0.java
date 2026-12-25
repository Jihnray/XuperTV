package a4;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new j0[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        IBinder iBinderO = null;
        x3.b bVar = null;
        int iP = 0;
        boolean zJ = false;
        boolean zJ2 = false;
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
                                zJ2 = b4.b.j(parcel, iN);
                            }
                        } else {
                            zJ = b4.b.j(parcel, iN);
                        }
                    } else {
                        bVar = (x3.b) b4.b.c(parcel, iN, x3.b.CREATOR);
                    }
                } else {
                    iBinderO = b4.b.o(parcel, iN);
                }
            } else {
                iP = b4.b.p(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new j0(iP, iBinderO, bVar, zJ, zJ2);
    }
}
