package u3;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements Parcelable.Creator<c> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ c[] newArray(int i) {
        return new c[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ c createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        String strD2 = null;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    b4.b.t(parcel, iN);
                } else {
                    strD2 = b4.b.d(parcel, iN);
                }
            } else {
                strD = b4.b.d(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new c(strD, strD2);
    }
}
