package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new v[i];
    }

    static void a(v vVar, Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.n(parcel, 2, vVar.a, false);
        b4.c.m(parcel, 3, vVar.b, i, false);
        b4.c.n(parcel, 4, vVar.c, false);
        b4.c.k(parcel, 5, vVar.f190d);
        b4.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        t tVar = null;
        String strD2 = null;
        long jQ = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            b4.b.t(parcel, iN);
                        } else {
                            jQ = b4.b.q(parcel, iN);
                        }
                    } else {
                        strD2 = b4.b.d(parcel, iN);
                    }
                } else {
                    tVar = (t) b4.b.c(parcel, iN, t.CREATOR);
                }
            } else {
                strD = b4.b.d(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new v(strD, tVar, strD2, jQ);
    }
}
