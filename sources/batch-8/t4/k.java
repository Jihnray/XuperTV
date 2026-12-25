package t4;

import a4.h0;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new j[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        int iP = 0;
        h0 h0Var = null;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    b4.b.t(parcel, iN);
                } else {
                    h0Var = (h0) b4.b.c(parcel, iN, h0.CREATOR);
                }
            } else {
                iP = b4.b.p(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new j(iP, h0Var);
    }
}
