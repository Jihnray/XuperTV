package a4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends b4.a {
    public static final Parcelable.Creator<e> CREATOR = new c1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f112d;
    private final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f113f;

    public e(p pVar, boolean z2, boolean z3, int[] iArr, int i, int[] iArr2) {
        this.f109a = pVar;
        this.f110b = z2;
        this.f111c = z3;
        this.f112d = iArr;
        this.e = i;
        this.f113f = iArr2;
    }

    public int f() {
        return this.e;
    }

    public int[] h() {
        return this.f112d;
    }

    public int[] i() {
        return this.f113f;
    }

    public boolean k() {
        return this.f110b;
    }

    public boolean l() {
        return this.f111c;
    }

    public final p m() {
        return this.f109a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.m(parcel, 1, this.f109a, i, false);
        b4.c.c(parcel, 2, k());
        b4.c.c(parcel, 3, l());
        b4.c.j(parcel, 4, h(), false);
        b4.c.i(parcel, 5, f());
        b4.c.j(parcel, 6, i(), false);
        b4.c.b(parcel, iA);
    }
}
