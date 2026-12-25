package a4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new a1[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        Bundle bundleA = null;
        x3.d[] dVarArr = null;
        e eVar = null;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            b4.b.t(parcel, iN);
                        } else {
                            eVar = (e) b4.b.c(parcel, iN, e.CREATOR);
                        }
                    } else {
                        iP = b4.b.p(parcel, iN);
                    }
                } else {
                    dVarArr = (x3.d[]) b4.b.f(parcel, iN, x3.d.CREATOR);
                }
            } else {
                bundleA = b4.b.a(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new a1(bundleA, dVarArr, iP, eVar);
    }
}
