package u3;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f implements Parcelable.Creator<e> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ e[] newArray(int i) {
        return new e[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ e createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    b4.b.t(parcel, iN);
                } else {
                    iP = b4.b.p(parcel, iN);
                }
            } else {
                strD = b4.b.d(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new e(strD, iP);
    }
}
