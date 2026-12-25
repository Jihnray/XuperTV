package x3;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends b4.a {
    public static final Parcelable.Creator<d> CREATOR = new v();
    private final String a;

    @Deprecated
    private final int b;
    private final long c;

    public d(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public String f() {
        return this.a;
    }

    public long h() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final int hashCode() {
        return a4.m.b(new Object[]{f(), Long.valueOf(h())});
    }

    public d(String str, long j) {
        this.a = str;
        this.c = j;
        this.b = -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (((f() != null && f().equals(dVar.f())) || (f() == null && dVar.f() == null)) && h() == dVar.h()) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        a4.m.a aVarC = a4.m.c(this);
        aVarC.a("name", f());
        aVarC.a("version", Long.valueOf(h()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.n(parcel, 1, f(), false);
        b4.c.i(parcel, 2, this.b);
        b4.c.k(parcel, 3, h());
        b4.c.b(parcel, iA);
    }
}
