package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends b4.a {
    public static final Parcelable.Creator<d> CREATOR = new e();
    public String a;
    public String b;
    public k9 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f48d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f49e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f50f;
    public final v g;
    public long h;
    public v i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f51k;

    d(d dVar) {
        a4.n.i(dVar);
        this.a = dVar.a;
        this.b = dVar.b;
        this.c = dVar.c;
        this.f48d = dVar.f48d;
        this.f49e = dVar.f49e;
        this.f50f = dVar.f50f;
        this.g = dVar.g;
        this.h = dVar.h;
        this.i = dVar.i;
        this.j = dVar.j;
        this.f51k = dVar.f51k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.n(parcel, 2, this.a, false);
        b4.c.n(parcel, 3, this.b, false);
        b4.c.m(parcel, 4, this.c, i, false);
        b4.c.k(parcel, 5, this.f48d);
        b4.c.c(parcel, 6, this.f49e);
        b4.c.n(parcel, 7, this.f50f, false);
        b4.c.m(parcel, 8, this.g, i, false);
        b4.c.k(parcel, 9, this.h);
        b4.c.m(parcel, 10, this.i, i, false);
        b4.c.k(parcel, 11, this.j);
        b4.c.m(parcel, 12, this.f51k, i, false);
        b4.c.b(parcel, iA);
    }

    d(String str, String str2, k9 k9Var, long j, boolean z, String str3, v vVar, long j2, v vVar2, long j3, v vVar3) {
        this.a = str;
        this.b = str2;
        this.c = k9Var;
        this.f48d = j;
        this.f49e = z;
        this.f50f = str3;
        this.g = vVar;
        this.h = j2;
        this.i = vVar2;
        this.j = j3;
        this.f51k = vVar3;
    }
}
