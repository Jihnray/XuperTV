package t4;

import a4.j0;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new l[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        int iP = 0;
        x3.b bVar = null;
        j0 j0Var = null;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        b4.b.t(parcel, iN);
                    } else {
                        j0Var = (j0) b4.b.c(parcel, iN, j0.CREATOR);
                    }
                } else {
                    bVar = (x3.b) b4.b.c(parcel, iN, x3.b.CREATOR);
                }
            } else {
                iP = b4.b.p(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new l(iP, bVar, j0Var);
    }
}
