package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = "";
        String strD2 = strD;
        String strD3 = null;
        String strD4 = null;
        String strD5 = null;
        String strD6 = null;
        String strD7 = null;
        String strD8 = null;
        String strD9 = null;
        Boolean boolK = null;
        ArrayList arrayListE = null;
        String strD10 = null;
        String strD11 = null;
        long jQ = 0;
        long jQ2 = 0;
        long jQ3 = 0;
        long jQ4 = 0;
        long jQ5 = 0;
        long jQ6 = -2147483648L;
        boolean zJ = true;
        boolean zJ2 = false;
        int iP = 0;
        boolean zJ3 = true;
        boolean zJ4 = false;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            switch (b4.b.i(iN)) {
                case 2:
                    strD3 = b4.b.d(parcel, iN);
                    break;
                case 3:
                    strD4 = b4.b.d(parcel, iN);
                    break;
                case 4:
                    strD5 = b4.b.d(parcel, iN);
                    break;
                case 5:
                    strD6 = b4.b.d(parcel, iN);
                    break;
                case 6:
                    jQ = b4.b.q(parcel, iN);
                    break;
                case 7:
                    jQ2 = b4.b.q(parcel, iN);
                    break;
                case 8:
                    strD7 = b4.b.d(parcel, iN);
                    break;
                case 9:
                    zJ = b4.b.j(parcel, iN);
                    break;
                case 10:
                    zJ2 = b4.b.j(parcel, iN);
                    break;
                case 11:
                    jQ6 = b4.b.q(parcel, iN);
                    break;
                case 12:
                    strD8 = b4.b.d(parcel, iN);
                    break;
                case 13:
                    jQ3 = b4.b.q(parcel, iN);
                    break;
                case 14:
                    jQ4 = b4.b.q(parcel, iN);
                    break;
                case 15:
                    iP = b4.b.p(parcel, iN);
                    break;
                case 16:
                    zJ3 = b4.b.j(parcel, iN);
                    break;
                case 17:
                case 20:
                default:
                    b4.b.t(parcel, iN);
                    break;
                case 18:
                    zJ4 = b4.b.j(parcel, iN);
                    break;
                case 19:
                    strD9 = b4.b.d(parcel, iN);
                    break;
                case 21:
                    boolK = b4.b.k(parcel, iN);
                    break;
                case 22:
                    jQ5 = b4.b.q(parcel, iN);
                    break;
                case 23:
                    arrayListE = b4.b.e(parcel, iN);
                    break;
                case 24:
                    strD10 = b4.b.d(parcel, iN);
                    break;
                case 25:
                    strD = b4.b.d(parcel, iN);
                    break;
                case 26:
                    strD2 = b4.b.d(parcel, iN);
                    break;
                case 27:
                    strD11 = b4.b.d(parcel, iN);
                    break;
            }
        }
        b4.b.h(parcel, iU);
        return new t9(strD3, strD4, strD5, strD6, jQ, jQ2, strD7, zJ, zJ2, jQ6, strD8, jQ3, jQ4, iP, zJ3, zJ4, strD9, boolK, jQ5, arrayListE, strD10, strD, strD2, strD11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new t9[i];
    }
}
