package x3;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new d[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        int iP = 0;
        long jQ = -1;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        b4.b.t(parcel, iN);
                    } else {
                        jQ = b4.b.q(parcel, iN);
                    }
                } else {
                    iP = b4.b.p(parcel, iN);
                }
            } else {
                strD = b4.b.d(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new d(strD, iP, jQ);
    }
}
