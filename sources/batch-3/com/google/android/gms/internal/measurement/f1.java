package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f1 extends o0 implements h1 {
    f1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeLong(j);
        i(23, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        q0.e(parcelB, bundle);
        i(9, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeLong(j);
        i(24, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void generateEventId(k1 k1Var) {
        Parcel parcelB = b();
        q0.f(parcelB, k1Var);
        i(22, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void getCachedAppInstanceId(k1 k1Var) {
        Parcel parcelB = b();
        q0.f(parcelB, k1Var);
        i(19, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void getConditionalUserProperties(String str, String str2, k1 k1Var) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        q0.f(parcelB, k1Var);
        i(10, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void getCurrentScreenClass(k1 k1Var) {
        Parcel parcelB = b();
        q0.f(parcelB, k1Var);
        i(17, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void getCurrentScreenName(k1 k1Var) {
        Parcel parcelB = b();
        q0.f(parcelB, k1Var);
        i(16, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void getGmpAppId(k1 k1Var) {
        Parcel parcelB = b();
        q0.f(parcelB, k1Var);
        i(21, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void getMaxUserProperties(String str, k1 k1Var) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        q0.f(parcelB, k1Var);
        i(6, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void getUserProperties(String str, String str2, boolean z, k1 k1Var) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        q0.d(parcelB, z);
        q0.f(parcelB, k1Var);
        i(5, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void initialize(h4.a aVar, q1 q1Var, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        q0.e(parcelB, q1Var);
        parcelB.writeLong(j);
        i(1, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        q0.e(parcelB, bundle);
        q0.d(parcelB, z);
        q0.d(parcelB, z2);
        parcelB.writeLong(j);
        i(2, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void logHealthData(int i, String str, h4.a aVar, h4.a aVar2, h4.a aVar3) {
        Parcel parcelB = b();
        parcelB.writeInt(5);
        parcelB.writeString(str);
        q0.f(parcelB, aVar);
        q0.f(parcelB, aVar2);
        q0.f(parcelB, aVar3);
        i(33, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void onActivityCreated(h4.a aVar, Bundle bundle, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        q0.e(parcelB, bundle);
        parcelB.writeLong(j);
        i(27, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void onActivityDestroyed(h4.a aVar, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        parcelB.writeLong(j);
        i(28, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void onActivityPaused(h4.a aVar, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        parcelB.writeLong(j);
        i(29, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void onActivityResumed(h4.a aVar, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        parcelB.writeLong(j);
        i(30, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void onActivitySaveInstanceState(h4.a aVar, k1 k1Var, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        q0.f(parcelB, k1Var);
        parcelB.writeLong(j);
        i(31, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void onActivityStarted(h4.a aVar, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        parcelB.writeLong(j);
        i(25, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void onActivityStopped(h4.a aVar, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        parcelB.writeLong(j);
        i(26, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void registerOnMeasurementEventListener(n1 n1Var) {
        Parcel parcelB = b();
        q0.f(parcelB, n1Var);
        i(35, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelB = b();
        q0.e(parcelB, bundle);
        parcelB.writeLong(j);
        i(8, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void setCurrentScreen(h4.a aVar, String str, String str2, long j) {
        Parcel parcelB = b();
        q0.f(parcelB, aVar);
        parcelB.writeString(str);
        parcelB.writeString(str2);
        parcelB.writeLong(j);
        i(15, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelB = b();
        q0.d(parcelB, z);
        i(39, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void setUserId(String str, long j) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeLong(j);
        i(7, parcelB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final void setUserProperty(String str, String str2, h4.a aVar, boolean z, long j) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        parcelB.writeString(str2);
        q0.f(parcelB, aVar);
        q0.d(parcelB, z);
        parcelB.writeLong(j);
        i(4, parcelB);
    }
}
