package io.appmetrica.analytics.coreutils.internal;

import android.location.Location;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LocationUtils {
    public static final LocationUtils INSTANCE = new LocationUtils();

    public static final Location bytesToLocation(byte[] bArr) {
        if (bArr != null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                Location location = (Location) parcelObtain.readValue(Location.class.getClassLoader());
                parcelObtain.recycle();
                return location;
            } catch (Throwable unused) {
                parcelObtain.recycle();
            }
        }
        return null;
    }

    public static final byte[] locationToBytes(Location location) {
        if (location != null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeValue(location);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                return bArrMarshall;
            } catch (Throwable unused) {
                parcelObtain.recycle();
            }
        }
        return null;
    }

    private LocationUtils() {
    }
}
