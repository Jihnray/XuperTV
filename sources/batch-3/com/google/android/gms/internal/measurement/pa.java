package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class pa implements wa {
    private final la a;
    private final ob b;
    private final boolean c;
    private final s8 d;

    @Override // com.google.android.gms.internal.measurement.wa
    public final void h(Object obj, byte[] bArr, int i, int i2, q7 q7Var) {
        f9 f9Var = (f9) obj;
        if (f9Var.zzc == pb.c()) {
            f9Var.zzc = pb.e();
        }
        throw null;
    }

    static pa j(ob obVar, s8 s8Var, la laVar) {
        return new pa(obVar, s8Var, laVar);
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void a(Object obj) {
        this.b.g(obj);
        this.d.b(obj);
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final boolean b(Object obj) {
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final int c(Object obj) {
        int iHashCode = this.b.c(obj).hashCode();
        if (!this.c) {
            return iHashCode;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void d(Object obj, hc hcVar) {
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final int e(Object obj) {
        ob obVar = this.b;
        int iB = obVar.b(obVar.c(obj));
        if (!this.c) {
            return iB;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void f(Object obj, Object obj2) {
        ya.f(this.b, obj, obj2);
        if (this.c) {
            ya.e(this.d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final Object g() {
        return this.a.c().E();
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final boolean i(Object obj, Object obj2) {
        if (!this.b.c(obj).equals(this.b.c(obj2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        this.d.a(obj);
        this.d.a(obj2);
        throw null;
    }

    private pa(ob obVar, s8 s8Var, la laVar) {
        this.b = obVar;
        this.c = s8Var.c(laVar);
        this.d = s8Var;
        this.a = laVar;
    }
}
