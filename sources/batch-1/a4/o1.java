package a4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o1 extends n4.a implements q1 {
    @Override // a4.q1
    public final int d() {
        Parcel parcelB = b(2, g());
        int i = parcelB.readInt();
        parcelB.recycle();
        return i;
    }

    @Override // a4.q1
    public final h4.a e() {
        Parcel parcelB = b(1, g());
        h4.a aVarG = h4.a.a.g(parcelB.readStrongBinder());
        parcelB.recycle();
        return aVarG;
    }

    o1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }
}
