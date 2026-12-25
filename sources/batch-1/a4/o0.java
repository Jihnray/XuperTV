package a4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o0 extends n4.a implements q0 {
    @Override // a4.q0
    public final boolean f() {
        Parcel parcelB = b(7, g());
        boolean zF = n4.c.f(parcelB);
        parcelB.recycle();
        return zF;
    }

    o0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // a4.q0
    public final x3.j0 n(x3.h0 h0Var) {
        Parcel parcelG = g();
        n4.c.d(parcelG, h0Var);
        Parcel parcelB = b(6, parcelG);
        x3.j0 j0Var = (x3.j0) n4.c.a(parcelB, x3.j0.CREATOR);
        parcelB.recycle();
        return j0Var;
    }

    @Override // a4.q0
    public final boolean y(x3.l0 l0Var, h4.a aVar) {
        Parcel parcelG = g();
        n4.c.d(parcelG, l0Var);
        n4.c.e(parcelG, aVar);
        Parcel parcelB = b(5, parcelG);
        boolean zF = n4.c.f(parcelB);
        parcelB.recycle();
        return zF;
    }

    @Override // a4.q0
    public final x3.j0 z(x3.h0 h0Var) {
        Parcel parcelG = g();
        n4.c.d(parcelG, h0Var);
        Parcel parcelB = b(8, parcelG);
        x3.j0 j0Var = (x3.j0) n4.c.a(parcelB, x3.j0.CREATOR);
        parcelB.recycle();
        return j0Var;
    }
}
