package a4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n0 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f171a;

    n0(IBinder iBinder) {
        this.f171a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f171a;
    }

    @Override // a4.k
    public final void a0(j jVar, f fVar) {
        IBinder iBinderAsBinder;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (jVar != null) {
                iBinderAsBinder = jVar.asBinder();
            } else {
                iBinderAsBinder = null;
            }
            parcelObtain.writeStrongBinder(iBinderAsBinder);
            if (fVar != null) {
                parcelObtain.writeInt(1);
                d1.a(fVar, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f171a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
