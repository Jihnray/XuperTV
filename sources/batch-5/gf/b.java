package gf;

import android.os.Parcel;
import android.os.Process;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {

    public static class a {
        public String a;
        public String b;
    }

    public static String a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        parcelObtain2.writeInt(Process.myPid());
        try {
            try {
                c.a().b().transact(16, parcelObtain2, parcelObtain, 0);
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

    public static String b(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        parcelObtain2.writeInt(Process.myPid());
        parcelObtain2.writeString(str);
        try {
            try {
                c.a().b().transact(16, parcelObtain2, parcelObtain, 0);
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

    public static String c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                c.a().b().transact(5, parcelObtain2, parcelObtain, 0);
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

    public a d() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        a aVar = new a();
        try {
            try {
                c.a().b().transact(17, parcelObtain2, parcelObtain, 0);
                if (parcelObtain.readInt() == 0) {
                    aVar.a = parcelObtain.readString();
                    aVar.b = parcelObtain.readString();
                    return aVar;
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
