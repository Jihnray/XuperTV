package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l1 extends o0 implements n1 {
    @Override // com.google.android.gms.internal.measurement.n1
    public final int e() {
        Parcel parcelG = g(2, b());
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }

    l1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.n1
    public final void j(String str, String str2, Bundle bundle, long j) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        q0.e(parcelB, bundle);
        parcelB.writeLong(j);
        i(1, parcelB);
    }
}
