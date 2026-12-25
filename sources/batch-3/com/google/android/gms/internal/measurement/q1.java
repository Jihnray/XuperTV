package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q1 extends b4.a {
    public static final Parcelable.Creator<q1> CREATOR = new r1();
    public final long a;
    public final long b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final Bundle g;
    public final String h;

    public q1(long j, long j3, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.a = j;
        this.b = j3;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bundle;
        this.h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.k(parcel, 1, this.a);
        b4.c.k(parcel, 2, this.b);
        b4.c.c(parcel, 3, this.c);
        b4.c.n(parcel, 4, this.d, false);
        b4.c.n(parcel, 5, this.e, false);
        b4.c.n(parcel, 6, this.f, false);
        b4.c.e(parcel, 7, this.g, false);
        b4.c.n(parcel, 8, this.h, false);
        b4.c.b(parcel, iA);
    }
}
