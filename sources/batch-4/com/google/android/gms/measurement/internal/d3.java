package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d3 extends com.google.android.gms.internal.measurement.o0 implements r4.f {
    d3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // r4.f
    public final List A(String str, String str2, String str3) {
        Parcel parcelB = b();
        parcelB.writeString(null);
        parcelB.writeString(str2);
        parcelB.writeString(str3);
        Parcel parcelG = g(17, parcelB);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(d.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // r4.f
    public final void H(v vVar, t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, vVar);
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(1, parcelB);
    }

    @Override // r4.f
    public final void I(t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(4, parcelB);
    }

    @Override // r4.f
    public final List J(String str, String str2, t9 t9Var) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        Parcel parcelG = g(16, parcelB);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(d.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // r4.f
    public final void N(long j, String str, String str2, String str3) {
        Parcel parcelB = b();
        parcelB.writeLong(j);
        parcelB.writeString(str);
        parcelB.writeString(str2);
        parcelB.writeString(str3);
        i(10, parcelB);
    }

    @Override // r4.f
    public final void Q(k9 k9Var, t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, k9Var);
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(2, parcelB);
    }

    @Override // r4.f
    public final void U(t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(20, parcelB);
    }

    @Override // r4.f
    public final List V(String str, String str2, boolean z, t9 t9Var) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        com.google.android.gms.internal.measurement.q0.d(parcelB, z);
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        Parcel parcelG = g(14, parcelB);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(k9.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // r4.f
    public final void X(t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(18, parcelB);
    }

    @Override // r4.f
    public final void Z(d dVar, t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, dVar);
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(12, parcelB);
    }

    @Override // r4.f
    public final void l(t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(6, parcelB);
    }

    @Override // r4.f
    public final void m(Bundle bundle, t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, bundle);
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        i(19, parcelB);
    }

    @Override // r4.f
    public final List o(String str, String str2, String str3, boolean z) {
        Parcel parcelB = b();
        parcelB.writeString(null);
        parcelB.writeString(str2);
        parcelB.writeString(str3);
        com.google.android.gms.internal.measurement.q0.d(parcelB, z);
        Parcel parcelG = g(15, parcelB);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(k9.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // r4.f
    public final byte[] s(v vVar, String str) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, vVar);
        parcelB.writeString(str);
        Parcel parcelG = g(9, parcelB);
        byte[] bArrCreateByteArray = parcelG.createByteArray();
        parcelG.recycle();
        return bArrCreateByteArray;
    }

    @Override // r4.f
    public final String v(t9 t9Var) {
        Parcel parcelB = b();
        com.google.android.gms.internal.measurement.q0.e(parcelB, t9Var);
        Parcel parcelG = g(11, parcelB);
        String string = parcelG.readString();
        parcelG.recycle();
        return string;
    }
}
