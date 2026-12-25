package x3;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j0 extends b4.a {
    public static final Parcelable.Creator<j0> CREATOR = new k0();
    private final boolean a;

    @Nullable
    private final String b;
    private final int c;
    private final int d;

    @Nullable
    public final String f() {
        return this.b;
    }

    public final boolean h() {
        return this.a;
    }

    public final int i() {
        return w.a(this.d);
    }

    public final int k() {
        return r0.a(this.c);
    }

    j0(boolean z, String str, int i, int i2) {
        this.a = z;
        this.b = str;
        this.c = r0.a(i) - 1;
        this.d = w.a(i2) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.c(parcel, 1, this.a);
        b4.c.n(parcel, 2, this.b, false);
        b4.c.i(parcel, 3, this.c);
        b4.c.i(parcel, 4, this.d);
        b4.c.b(parcel, iA);
    }
}
