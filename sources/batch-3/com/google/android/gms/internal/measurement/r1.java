package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        long jQ = 0;
        long jQ2 = 0;
        String strD = null;
        String strD2 = null;
        String strD3 = null;
        Bundle bundleA = null;
        String strD4 = null;
        boolean zJ = false;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            switch (b4.b.i(iN)) {
                case 1:
                    jQ = b4.b.q(parcel, iN);
                    break;
                case 2:
                    jQ2 = b4.b.q(parcel, iN);
                    break;
                case 3:
                    zJ = b4.b.j(parcel, iN);
                    break;
                case 4:
                    strD = b4.b.d(parcel, iN);
                    break;
                case 5:
                    strD2 = b4.b.d(parcel, iN);
                    break;
                case 6:
                    strD3 = b4.b.d(parcel, iN);
                    break;
                case 7:
                    bundleA = b4.b.a(parcel, iN);
                    break;
                case 8:
                    strD4 = b4.b.d(parcel, iN);
                    break;
                default:
                    b4.b.t(parcel, iN);
                    break;
            }
        }
        b4.b.h(parcel, iU);
        return new q1(jQ, jQ2, zJ, strD, strD2, strD3, bundleA, strD4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new q1[i];
    }
}
