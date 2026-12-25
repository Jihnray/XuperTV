package t3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d3.b;
import d3.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: t3.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0001a extends b implements a {

        /* JADX INFO: renamed from: t3.a$a$a, reason: collision with other inner class name */
        public static class C0002a extends d3.a implements a {
            C0002a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // t3.a
            public final Bundle E(Bundle bundle) {
                Parcel parcelB = b();
                c.b(parcelB, bundle);
                Parcel parcelG = g(parcelB);
                Bundle bundle2 = (Bundle) c.a(parcelG, Bundle.CREATOR);
                parcelG.recycle();
                return bundle2;
            }
        }

        public static a b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0002a(iBinder);
        }
    }

    Bundle E(Bundle bundle);
}
