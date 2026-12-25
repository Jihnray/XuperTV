package h0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: h0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0025a extends Binder implements a {

        /* JADX INFO: renamed from: h0.a$a$a, reason: collision with other inner class name */
        private static class C0026a implements a {
            private IBinder a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            C0026a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // h0.a
            public void t(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                    parcelObtain.writeStringArray(strArr);
                    this.a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static a b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0026a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }
    }

    void t(String[] strArr);
}
