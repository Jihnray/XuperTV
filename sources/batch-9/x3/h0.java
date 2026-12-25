package x3;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h0 extends b4.a {
    public static final Parcelable.Creator<h0> CREATOR = new i0();
    private final String a;
    private final boolean b;
    private final boolean c;
    private final Context d;
    private final boolean e;

    h0(String str, boolean z, boolean z7, IBinder iBinder, boolean z8) {
        this.a = str;
        this.b = z;
        this.c = z7;
        this.d = (Context) h4.b.i(h4.a.a.g(iBinder));
        this.e = z8;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.IBinder, h4.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.n(parcel, 1, this.a, false);
        b4.c.c(parcel, 2, this.b);
        b4.c.c(parcel, 3, this.c);
        b4.c.h(parcel, 4, h4.b.g0(this.d), false);
        b4.c.c(parcel, 5, this.e);
        b4.c.b(parcel, iA);
    }
}
