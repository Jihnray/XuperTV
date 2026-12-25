package n4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f1781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1782b;

    protected a(IBinder iBinder, String str) {
        this.f1781a = iBinder;
        this.f1782b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f1781a;
    }

    protected final Parcel b(int i, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f1781a.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    protected final Parcel g() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f1782b);
        return parcelObtain;
    }
}
