package a4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new r[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        int iP = 0;
        ArrayList arrayListG = null;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    b4.b.t(parcel, iN);
                } else {
                    arrayListG = b4.b.g(parcel, iN, l.CREATOR);
                }
            } else {
                iP = b4.b.p(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new r(iP, arrayListG);
    }
}
