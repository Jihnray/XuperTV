package t4;

import a4.j0;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l extends b4.a {
    public static final Parcelable.Creator<l> CREATOR = new m();
    final int a;
    private final x3.b b;
    private final j0 c;

    public final x3.b f() {
        return this.b;
    }

    public final j0 h() {
        return this.c;
    }

    l(int i, x3.b bVar, j0 j0Var) {
        this.a = i;
        this.b = bVar;
        this.c = j0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.a);
        b4.c.m(parcel, 2, this.b, i, false);
        b4.c.m(parcel, 3, this.c, i, false);
        b4.c.b(parcel, iA);
    }
}
