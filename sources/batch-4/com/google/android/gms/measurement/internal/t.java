package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t extends b4.a implements Iterable<String> {
    public static final Parcelable.Creator<t> CREATOR = new u();
    private final Bundle a;

    public final int f() {
        return this.a.size();
    }

    public final Bundle i() {
        return new Bundle(this.a);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new s(this);
    }

    final Double k(String str) {
        return Double.valueOf(this.a.getDouble("value"));
    }

    final Long l(String str) {
        return Long.valueOf(this.a.getLong("value"));
    }

    final Object m(String str) {
        return this.a.get(str);
    }

    final String o(String str) {
        return this.a.getString(str);
    }

    public final String toString() {
        return this.a.toString();
    }

    t(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.e(parcel, 2, i(), false);
        b4.c.b(parcel, iA);
    }
}
