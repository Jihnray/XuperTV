package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        private static class C0005a implements b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static b f312b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f313a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f313a;
            }

            C0005a(IBinder iBinder) {
                this.f313a = iBinder;
            }

            @Override // android.support.v4.media.session.b
            public void k(android.support.v4.media.session.a aVar) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (aVar != null) {
                        iBinderAsBinder = aVar.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.f313a.transact(3, parcelObtain, parcelObtain2, 0) && a.g() != null) {
                        a.g().k(aVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static b b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new C0005a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        public static b g() {
            return C0005a.f312b;
        }
    }

    void k(android.support.v4.media.session.a aVar);
}
