package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        String strD2 = null;
        k9 k9Var = null;
        String strD3 = null;
        v vVar = null;
        v vVar2 = null;
        v vVar3 = null;
        long jQ = 0;
        long jQ2 = 0;
        long jQ3 = 0;
        boolean zJ = false;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            switch (b4.b.i(iN)) {
                case 2:
                    strD = b4.b.d(parcel, iN);
                    break;
                case 3:
                    strD2 = b4.b.d(parcel, iN);
                    break;
                case 4:
                    k9Var = (k9) b4.b.c(parcel, iN, k9.CREATOR);
                    break;
                case 5:
                    jQ = b4.b.q(parcel, iN);
                    break;
                case 6:
                    zJ = b4.b.j(parcel, iN);
                    break;
                case 7:
                    strD3 = b4.b.d(parcel, iN);
                    break;
                case 8:
                    vVar = (v) b4.b.c(parcel, iN, v.CREATOR);
                    break;
                case 9:
                    jQ2 = b4.b.q(parcel, iN);
                    break;
                case 10:
                    vVar2 = (v) b4.b.c(parcel, iN, v.CREATOR);
                    break;
                case 11:
                    jQ3 = b4.b.q(parcel, iN);
                    break;
                case 12:
                    vVar3 = (v) b4.b.c(parcel, iN, v.CREATOR);
                    break;
                default:
                    b4.b.t(parcel, iN);
                    break;
            }
        }
        b4.b.h(parcel, iU);
        return new d(strD, strD2, k9Var, jQ, zJ, strD3, vVar, jQ2, vVar2, jQ3, vVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new d[i];
    }
}
