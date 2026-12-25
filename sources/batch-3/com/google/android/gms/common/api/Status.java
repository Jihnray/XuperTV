package com.google.android.gms.common.api;

import a4.m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import b4.c;
import com.google.android.gms.common.internal.ReflectedParcelable;
import y3.d;
import y3.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Status extends b4.a implements j, ReflectedParcelable {
    final int a;
    private final int b;
    private final String c;
    private final PendingIntent d;
    private final x3.b e;
    public static final Status f = new Status(-1);
    public static final Status g = new Status(0);
    public static final Status h = new Status(14);
    public static final Status i = new Status(8);
    public static final Status j = new Status(15);
    public static final Status k = new Status(16);
    public static final Status m = new Status(17);
    public static final Status l = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new b();

    Status(int i2, int i3, String str, PendingIntent pendingIntent, x3.b bVar) {
        this.a = i2;
        this.b = i3;
        this.c = str;
        this.d = pendingIntent;
        this.e = bVar;
    }

    @Override // y3.j
    public Status e() {
        return this;
    }

    public x3.b f() {
        return this.e;
    }

    public int h() {
        return this.b;
    }

    public int hashCode() {
        return m.b(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), this.c, this.d, this.e});
    }

    public String i() {
        return this.c;
    }

    public boolean k() {
        return this.d != null;
    }

    public boolean l() {
        return this.b <= 0;
    }

    public Status(int i2) {
        this(i2, (String) null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && this.b == status.b && m.a(this.c, status.c) && m.a(this.d, status.d) && m.a(this.e, status.e);
    }

    public final String m() {
        String str = this.c;
        return str != null ? str : d.a(this.b);
    }

    public Status(int i2, String str) {
        this(1, i2, str, null, null);
    }

    public String toString() {
        m.a aVarC = m.c(this);
        aVarC.a("statusCode", m());
        aVarC.a("resolution", this.d);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = c.a(parcel);
        c.i(parcel, 1, h());
        c.n(parcel, 2, i(), false);
        c.m(parcel, 3, this.d, i2, false);
        c.m(parcel, 4, f(), i2, false);
        c.i(parcel, 1000, this.a);
        c.b(parcel, iA);
    }

    public Status(x3.b bVar, String str) {
        this(bVar, str, 17);
    }

    @Deprecated
    public Status(x3.b bVar, String str, int i2) {
        this(1, i2, str, bVar.i(), bVar);
    }
}
