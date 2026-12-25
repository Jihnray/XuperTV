package t4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h extends b4.a implements y3.j {
    public static final Parcelable.Creator<h> CREATOR = new i();
    private final List a;
    private final String b;

    public final Status e() {
        return this.b != null ? Status.g : Status.k;
    }

    public h(List list, String str) {
        this.a = list;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.o(parcel, 1, this.a, false);
        b4.c.n(parcel, 2, this.b, false);
        b4.c.b(parcel, iA);
    }
}
