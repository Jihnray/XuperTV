package a4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p extends b4.a {
    public static final Parcelable.Creator<p> CREATOR = new t0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f178d;
    private final int e;

    public p(int i, boolean z2, boolean z3, int i2, int i3) {
        this.f175a = i;
        this.f176b = z2;
        this.f177c = z3;
        this.f178d = i2;
        this.e = i3;
    }

    public int f() {
        return this.f178d;
    }

    public int h() {
        return this.e;
    }

    public boolean i() {
        return this.f176b;
    }

    public boolean k() {
        return this.f177c;
    }

    public int l() {
        return this.f175a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, l());
        b4.c.c(parcel, 2, i());
        b4.c.c(parcel, 3, k());
        b4.c.i(parcel, 4, f());
        b4.c.i(parcel, 5, h());
        b4.c.b(parcel, iA);
    }
}
