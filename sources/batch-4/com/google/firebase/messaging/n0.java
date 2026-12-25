package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class n0 implements Parcelable.Creator<m0> {
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public m0[] newArray(int i) {
        return new m0[i];
    }

    static void c(m0 m0Var, Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.e(parcel, 2, m0Var.a, false);
        b4.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public m0 createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            if (b4.b.i(iN) != 2) {
                b4.b.t(parcel, iN);
            } else {
                bundleA = b4.b.a(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new m0(bundleA);
    }
}
