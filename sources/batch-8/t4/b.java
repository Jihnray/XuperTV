package t4;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends b4.a implements y3.j {
    public static final Parcelable.Creator<b> CREATOR = new c();
    final int a;
    private int b;
    private Intent c;

    public b() {
        this(2, 0, null);
    }

    b(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    public final Status e() {
        return this.b == 0 ? Status.g : Status.k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.a);
        b4.c.i(parcel, 2, this.b);
        b4.c.m(parcel, 3, this.c, i, false);
        b4.c.b(parcel, iA);
    }
}
