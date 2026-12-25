package gf;

import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    public static String a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                c.a().b().transact(1, parcelObtain2, parcelObtain, 0);
                if (parcelObtain.readInt() == 0) {
                    return parcelObtain.readString();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
