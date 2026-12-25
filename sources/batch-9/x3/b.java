package x3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends b4.a {
    final int a;
    private final int b;
    private final PendingIntent c;
    private final String d;
    public static final b e = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new u();

    b(int i, int i2, PendingIntent pendingIntent, String str) {
        this.a = i;
        this.b = i2;
        this.c = pendingIntent;
        this.d = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.b == bVar.b && a4.m.a(this.c, bVar.c) && a4.m.a(this.d, bVar.d);
    }

    public int f() {
        return this.b;
    }

    public String h() {
        return this.d;
    }

    public int hashCode() {
        return a4.m.b(new Object[]{Integer.valueOf(this.b), this.c, this.d});
    }

    public PendingIntent i() {
        return this.c;
    }

    public boolean k() {
        return (this.b == 0 || this.c == null) ? false : true;
    }

    public boolean l() {
        return this.b == 0;
    }

    public b(int i) {
        this(i, null, null);
    }

    static String m(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i + ")";
                }
        }
    }

    public b(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public String toString() {
        a4.m.a aVarC = a4.m.c(this);
        aVarC.a("statusCode", m(this.b));
        aVarC.a("resolution", this.c);
        aVarC.a("message", this.d);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.a);
        b4.c.i(parcel, 2, f());
        b4.c.m(parcel, 3, i(), i, false);
        b4.c.n(parcel, 4, h(), false);
        b4.c.b(parcel, iA);
    }

    public b(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }
}
