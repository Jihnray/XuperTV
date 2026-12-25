package a4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a1 extends b4.a {
    public static final Parcelable.Creator<a1> CREATOR = new b1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f77a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    x3.d[] f78b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f79c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e f80d;

    a1(Bundle bundle, x3.d[] dVarArr, int i, e eVar) {
        this.f77a = bundle;
        this.f78b = dVarArr;
        this.f79c = i;
        this.f80d = eVar;
    }

    public a1() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.e(parcel, 1, this.f77a, false);
        b4.c.p(parcel, 2, this.f78b, i, false);
        b4.c.i(parcel, 3, this.f79c);
        b4.c.m(parcel, 4, this.f80d, i, false);
        b4.c.b(parcel, iA);
    }
}
