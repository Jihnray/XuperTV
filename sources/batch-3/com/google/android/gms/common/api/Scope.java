package com.google.android.gms.common.api;

import a4.n;
import android.os.Parcel;
import android.os.Parcelable;
import b4.c;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Scope extends b4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a();
    final int a;
    private final String b;

    Scope(int i, String str) {
        n.f(str, "scopeUri must not be null or empty");
        this.a = i;
        this.b = str;
    }

    public String f() {
        return this.b;
    }

    public String toString() {
        return this.b;
    }

    public Scope(String str) {
        this(1, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.b.equals(((Scope) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = c.a(parcel);
        c.i(parcel, 1, this.a);
        c.n(parcel, 2, f(), false);
        c.b(parcel, iA);
    }
}
