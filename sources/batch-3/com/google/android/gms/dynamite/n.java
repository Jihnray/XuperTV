package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n extends n4.a {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final h4.a g0(h4.a aVar, String str, int i, h4.a aVar2) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        n4.c.e(parcelG, aVar2);
        Parcel parcelB = b(3, parcelG);
        h4.a aVarG = h4.a.a.g(parcelB.readStrongBinder());
        parcelB.recycle();
        return aVarG;
    }

    public final h4.a i(h4.a aVar, String str, int i, h4.a aVar2) {
        Parcel parcelG = g();
        n4.c.e(parcelG, aVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        n4.c.e(parcelG, aVar2);
        Parcel parcelB = b(2, parcelG);
        h4.a aVarG = h4.a.a.g(parcelB.readStrongBinder());
        parcelB.recycle();
        return aVarG;
    }
}
