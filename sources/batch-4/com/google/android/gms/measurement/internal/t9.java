package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t9 extends b4.a {
    public static final Parcelable.Creator<t9> CREATOR = new u9();
    public final String a;
    public final String b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f175f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Deprecated
    public final long f177l;
    public final long m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final Boolean r;
    public final long s;
    public final List t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;

    t9(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11) {
        a4.n.e(str);
        this.a = str;
        this.b = true != TextUtils.isEmpty(str2) ? str2 : null;
        this.c = str3;
        this.j = j;
        this.f173d = str4;
        this.f174e = j2;
        this.f175f = j3;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.f176k = str6;
        this.f177l = 0L;
        this.m = j5;
        this.n = i;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j6;
        this.t = list;
        this.u = null;
        this.v = str9;
        this.w = str10;
        this.x = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.n(parcel, 2, this.a, false);
        b4.c.n(parcel, 3, this.b, false);
        b4.c.n(parcel, 4, this.c, false);
        b4.c.n(parcel, 5, this.f173d, false);
        b4.c.k(parcel, 6, this.f174e);
        b4.c.k(parcel, 7, this.f175f);
        b4.c.n(parcel, 8, this.g, false);
        b4.c.c(parcel, 9, this.h);
        b4.c.c(parcel, 10, this.i);
        b4.c.k(parcel, 11, this.j);
        b4.c.n(parcel, 12, this.f176k, false);
        b4.c.k(parcel, 13, this.f177l);
        b4.c.k(parcel, 14, this.m);
        b4.c.i(parcel, 15, this.n);
        b4.c.c(parcel, 16, this.o);
        b4.c.c(parcel, 18, this.p);
        b4.c.n(parcel, 19, this.q, false);
        b4.c.d(parcel, 21, this.r, false);
        b4.c.k(parcel, 22, this.s);
        b4.c.o(parcel, 23, this.t, false);
        b4.c.n(parcel, 24, this.u, false);
        b4.c.n(parcel, 25, this.v, false);
        b4.c.n(parcel, 26, this.w, false);
        b4.c.n(parcel, 27, this.x, false);
        b4.c.b(parcel, iA);
    }

    t9(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.j = j3;
        this.f173d = str4;
        this.f174e = j;
        this.f175f = j2;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.f176k = str6;
        this.f177l = j4;
        this.m = j5;
        this.n = i;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j6;
        this.t = list;
        this.u = str8;
        this.v = str9;
        this.w = str10;
        this.x = str11;
    }
}
