package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        Long lR = null;
        Float fM = null;
        String strD2 = null;
        String strD3 = null;
        Double dL = null;
        long jQ = 0;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            switch (b4.b.i(iN)) {
                case 1:
                    iP = b4.b.p(parcel, iN);
                    break;
                case 2:
                    strD = b4.b.d(parcel, iN);
                    break;
                case 3:
                    jQ = b4.b.q(parcel, iN);
                    break;
                case 4:
                    lR = b4.b.r(parcel, iN);
                    break;
                case 5:
                    fM = b4.b.m(parcel, iN);
                    break;
                case 6:
                    strD2 = b4.b.d(parcel, iN);
                    break;
                case 7:
                    strD3 = b4.b.d(parcel, iN);
                    break;
                case 8:
                    dL = b4.b.l(parcel, iN);
                    break;
                default:
                    b4.b.t(parcel, iN);
                    break;
            }
        }
        b4.b.h(parcel, iU);
        return new k9(iP, strD, jQ, lR, fM, strD2, strD3, dL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new k9[i];
    }

    static void a(k9 k9Var, Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, k9Var.a);
        b4.c.n(parcel, 2, k9Var.b, false);
        b4.c.k(parcel, 3, k9Var.c);
        b4.c.l(parcel, 4, k9Var.f89d, false);
        b4.c.g(parcel, 5, null, false);
        b4.c.n(parcel, 6, k9Var.f90e, false);
        b4.c.n(parcel, 7, k9Var.f91f, false);
        b4.c.f(parcel, 8, k9Var.g, false);
        b4.c.b(parcel, iA);
    }
}
