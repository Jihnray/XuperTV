package a4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class l extends b4.a {
    public static final Parcelable.Creator<l> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f157d;
    private final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f160h;
    private final int i;

    public l(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.f154a = i;
        this.f155b = i2;
        this.f156c = i3;
        this.f157d = j;
        this.e = j2;
        this.f158f = str;
        this.f159g = str2;
        this.f160h = i4;
        this.i = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.f154a);
        b4.c.i(parcel, 2, this.f155b);
        b4.c.i(parcel, 3, this.f156c);
        b4.c.k(parcel, 4, this.f157d);
        b4.c.k(parcel, 5, this.e);
        b4.c.n(parcel, 6, this.f158f, false);
        b4.c.n(parcel, 7, this.f159g, false);
        b4.c.i(parcel, 8, this.f160h);
        b4.c.i(parcel, 9, this.i);
        b4.c.b(parcel, iA);
    }
}
