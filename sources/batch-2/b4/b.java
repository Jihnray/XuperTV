package b4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    public static int i(int i) {
        return (char) i;
    }

    public static boolean j(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static int p(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readInt();
    }

    public static class a extends RuntimeException {
        public a(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static long q(Parcel parcel, int i) {
        w(parcel, i, 8);
        return parcel.readLong();
    }

    public static int s(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    private static void v(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        throw new a("Expected size " + i3 + " got " + i2 + " (0x" + Integer.toHexString(i2) + ")", parcel);
    }

    public static Bundle a(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iS);
        return bundle;
    }

    public static int[] b(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iS);
        return iArrCreateIntArray;
    }

    public static <T extends Parcelable> T c(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iS);
        return tCreateFromParcel;
    }

    public static String d(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iS);
        return string;
    }

    public static ArrayList<String> e(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iS);
        return arrayListCreateStringArrayList;
    }

    public static <T> T[] f(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iS);
        return tArr;
    }

    public static <T> ArrayList<T> g(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iS);
        return arrayListCreateTypedArrayList;
    }

    public static void h(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        throw new a("Overread allowed size end=" + i, parcel);
    }

    public static Boolean k(Parcel parcel, int i) {
        boolean z;
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 4);
        if (parcel.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static Double l(Parcel parcel, int i) {
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static Float m(Parcel parcel, int i) {
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int n(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder o(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iS);
        return strongBinder;
    }

    public static Long r(Parcel parcel, int i) {
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static void t(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + s(parcel, i));
    }

    public static int u(Parcel parcel) {
        int iN = n(parcel);
        int iS = s(parcel, iN);
        int iDataPosition = parcel.dataPosition();
        if (i(iN) == 20293) {
            int i = iS + iDataPosition;
            if (i >= iDataPosition && i <= parcel.dataSize()) {
                return i;
            }
            throw new a("Size read is invalid start=" + iDataPosition + " end=" + i, parcel);
        }
        throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iN))), parcel);
    }

    private static void w(Parcel parcel, int i, int i2) {
        int iS = s(parcel, i);
        if (iS == i2) {
            return;
        }
        throw new a("Expected size " + i2 + " got " + iS + " (0x" + Integer.toHexString(iS) + ")", parcel);
    }
}
