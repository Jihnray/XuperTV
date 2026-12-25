package w3;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e implements Parcelable.Creator<a> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ a[] newArray(int i) {
        return new a[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ a createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            if (b4.b.i(iN) != 1) {
                b4.b.t(parcel, iN);
            } else {
                intent = (Intent) b4.b.c(parcel, iN, Intent.CREATOR);
            }
        }
        b4.b.h(parcel, iU);
        return new a(intent);
    }
}
