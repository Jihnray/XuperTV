package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v extends b4.a {
    public static final Parcelable.Creator<v> CREATOR = new w();
    public final String a;
    public final t b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f190d;

    v(v vVar, long j) {
        a4.n.i(vVar);
        this.a = vVar.a;
        this.b = vVar.b;
        this.c = vVar.c;
        this.f190d = j;
    }

    public final String toString() {
        return "origin=" + this.c + ",name=" + this.a + ",params=" + String.valueOf(this.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        w.a(this, parcel, i);
    }

    public v(String str, t tVar, String str2, long j) {
        this.a = str;
        this.b = tVar;
        this.c = str2;
        this.f190d = j;
    }
}
