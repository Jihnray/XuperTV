package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class wb extends xb {
    @Override // com.google.android.gms.internal.measurement.xb
    public final void c(Object obj, long j, boolean z) {
        if (yb.h) {
            yb.d(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            yb.e(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.xb
    public final void d(Object obj, long j, byte b) {
        if (yb.h) {
            yb.d(obj, j, b);
        } else {
            yb.e(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.measurement.xb
    public final boolean g(Object obj, long j) {
        return yb.h ? yb.y(obj, j) : yb.z(obj, j);
    }

    wb(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.xb
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.xb
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.xb
    public final void e(Object obj, long j, double d) {
        o(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.xb
    public final void f(Object obj, long j, float f) {
        n(obj, j, Float.floatToIntBits(f));
    }
}
