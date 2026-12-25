package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k9 extends b4.a {
    public static final Parcelable.Creator<k9> CREATOR = new l9();
    public final int a;
    public final String b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f89d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f90e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f91f;
    public final Double g;

    k9(int i, String str, long j, Long l2, Float f4, String str2, String str3, Double d8) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.f89d = l2;
        if (i == 1) {
            this.g = f4 != null ? Double.valueOf(f4.doubleValue()) : null;
        } else {
            this.g = d8;
        }
        this.f90e = str2;
        this.f91f = str3;
    }

    public final Object f() {
        Long l2 = this.f89d;
        if (l2 != null) {
            return l2;
        }
        Double d8 = this.g;
        if (d8 != null) {
            return d8;
        }
        String str = this.f90e;
        if (str != null) {
            return str;
        }
        return null;
    }

    k9(m9 m9Var) {
        this(m9Var.c, m9Var.f110d, m9Var.f111e, m9Var.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        l9.a(this, parcel, i);
    }

    k9(String str, long j, Object obj, String str2) {
        a4.n.e(str);
        this.a = 2;
        this.b = str;
        this.c = j;
        this.f91f = str2;
        if (obj == null) {
            this.f89d = null;
            this.g = null;
            this.f90e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f89d = (Long) obj;
            this.g = null;
            this.f90e = null;
        } else if (obj instanceof String) {
            this.f89d = null;
            this.g = null;
            this.f90e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f89d = null;
                this.g = (Double) obj;
                this.f90e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
