package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Status[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        String strD = null;
        PendingIntent pendingIntent = null;
        x3.b bVar = null;
        int iP = 0;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 1000) {
                                b4.b.t(parcel, iN);
                            } else {
                                iP = b4.b.p(parcel, iN);
                            }
                        } else {
                            bVar = (x3.b) b4.b.c(parcel, iN, x3.b.CREATOR);
                        }
                    } else {
                        pendingIntent = (PendingIntent) b4.b.c(parcel, iN, PendingIntent.CREATOR);
                    }
                } else {
                    strD = b4.b.d(parcel, iN);
                }
            } else {
                iP2 = b4.b.p(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new Status(iP, iP2, strD, pendingIntent, bVar);
    }
}
