package t4;

import a4.h0;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j extends b4.a {
    public static final Parcelable.Creator<j> CREATOR = new k();
    final int a;
    final h0 b;

    j(int i, h0 h0Var) {
        this.a = i;
        this.b = h0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.a);
        b4.c.m(parcel, 2, this.b, i, false);
        b4.c.b(parcel, iA);
    }
}
