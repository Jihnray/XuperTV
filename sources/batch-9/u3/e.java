package u3;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e extends b4.a {
    public static final Parcelable.Creator<e> CREATOR = new f();
    private final String a;
    private final int b;

    public final int f() {
        return this.b;
    }

    public final String h() {
        return this.a;
    }

    public e(String str, int i) {
        this.a = str;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.n(parcel, 1, this.a, false);
        b4.c.i(parcel, 2, this.b);
        b4.c.b(parcel, iA);
    }
}
