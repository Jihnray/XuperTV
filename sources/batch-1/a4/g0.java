package a4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        long jQ = 0;
        long jQ2 = 0;
        String strD = null;
        String strD2 = null;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        int iP4 = 0;
        int iP5 = -1;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            switch (b4.b.i(iN)) {
                case 1:
                    iP = b4.b.p(parcel, iN);
                    break;
                case 2:
                    iP2 = b4.b.p(parcel, iN);
                    break;
                case 3:
                    iP3 = b4.b.p(parcel, iN);
                    break;
                case 4:
                    jQ = b4.b.q(parcel, iN);
                    break;
                case 5:
                    jQ2 = b4.b.q(parcel, iN);
                    break;
                case 6:
                    strD = b4.b.d(parcel, iN);
                    break;
                case 7:
                    strD2 = b4.b.d(parcel, iN);
                    break;
                case 8:
                    iP4 = b4.b.p(parcel, iN);
                    break;
                case 9:
                    iP5 = b4.b.p(parcel, iN);
                    break;
                default:
                    b4.b.t(parcel, iN);
                    break;
            }
        }
        b4.b.h(parcel, iU);
        return new l(iP, iP2, iP3, jQ, jQ2, strD, strD2, iP4, iP5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new l[i];
    }
}
