package io.appmetrica.analytics.screenshot.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class F implements Parcelable {
    public static final E CREATOR = new E();
    public final C0309z a;
    public final H b;
    public final B c;

    public F(C0309z c0309z, H h, B b) {
        this.a = c0309z;
        this.b = h;
        this.c = b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final C0309z a() {
        return this.a;
    }

    public final B b() {
        return this.c;
    }

    public final H c() {
        return this.b;
    }

    public final String toString() {
        return "ParcelableScreenshotConfig(apiCaptorConfig=" + this.a + ", serviceCaptorConfig=" + this.b + ", contentObserverCaptorConfig=" + this.c + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F(k0 k0Var) {
        h0 h0VarA = k0Var.a();
        C0309z c0309z = h0VarA != null ? new C0309z(h0VarA) : null;
        l0 l0VarC = k0Var.c();
        H h = l0VarC != null ? new H(l0VarC) : null;
        i0 i0VarB = k0Var.b();
        this(c0309z, h, i0VarB != null ? new B(i0VarB) : null);
    }
}
