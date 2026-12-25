package a4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new e[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        p pVar = null;
        int[] iArrB = null;
        int[] iArrB2 = null;
        boolean zJ = false;
        boolean zJ2 = false;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            switch (b4.b.i(iN)) {
                case 1:
                    pVar = (p) b4.b.c(parcel, iN, p.CREATOR);
                    break;
                case 2:
                    zJ = b4.b.j(parcel, iN);
                    break;
                case 3:
                    zJ2 = b4.b.j(parcel, iN);
                    break;
                case 4:
                    iArrB = b4.b.b(parcel, iN);
                    break;
                case 5:
                    iP = b4.b.p(parcel, iN);
                    break;
                case 6:
                    iArrB2 = b4.b.b(parcel, iN);
                    break;
                default:
                    b4.b.t(parcel, iN);
                    break;
            }
        }
        b4.b.h(parcel, iU);
        return new e(pVar, zJ, zJ2, iArrB, iP, iArrB2);
    }
}
