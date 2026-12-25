package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m extends n4.a {
    public final int i() {
        Parcel parcelB = b(6, g());
        int i = parcelB.readInt();
        parcelB.recycle();
        return i;
    }

    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int g0(h4.a aVar, String str, boolean z) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        n4.c.c(parcelG, z);
        Parcel parcelB = b(3, parcelG);
        int i = parcelB.readInt();
        parcelB.recycle();
        return i;
    }

    public final int h0(h4.a aVar, String str, boolean z) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        n4.c.c(parcelG, z);
        Parcel parcelB = b(5, parcelG);
        int i = parcelB.readInt();
        parcelB.recycle();
        return i;
    }

    public final h4.a i0(h4.a aVar, String str, int i) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        Parcel parcelB = b(2, parcelG);
        h4.a aVarG = h4.a.a.g(parcelB.readStrongBinder());
        parcelB.recycle();
        return aVarG;
    }

    public final h4.a j0(h4.a aVar, String str, int i, h4.a aVar2) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        n4.c.e(parcelG, aVar2);
        Parcel parcelB = b(8, parcelG);
        h4.a aVarG = h4.a.a.g(parcelB.readStrongBinder());
        parcelB.recycle();
        return aVarG;
    }

    public final h4.a k0(h4.a aVar, String str, int i) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        Parcel parcelB = b(4, parcelG);
        h4.a aVarG = h4.a.a.g(parcelB.readStrongBinder());
        parcelB.recycle();
        return aVarG;
    }

    public final h4.a l0(h4.a aVar, String str, boolean z, long j) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        n4.c.c(parcelG, z);
        parcelG.writeLong(j);
        Parcel parcelB = b(7, parcelG);
        h4.a aVarG = h4.a.a.g(parcelB.readStrongBinder());
        parcelB.recycle();
        return aVarG;
    }
}
