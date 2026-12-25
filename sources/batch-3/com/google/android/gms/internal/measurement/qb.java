package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class qb extends ob {
    qb() {
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* synthetic */ Object e() {
        return pb.e();
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* synthetic */ int a(Object obj) {
        return ((pb) obj).a();
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* synthetic */ int b(Object obj) {
        return ((pb) obj).b();
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* synthetic */ Object c(Object obj) {
        return ((f9) obj).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final void g(Object obj) {
        ((f9) obj).zzc.f();
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* synthetic */ void h(Object obj, Object obj2) {
        ((f9) obj).zzc = (pb) obj2;
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* synthetic */ void i(Object obj, hc hcVar) {
        ((pb) obj).i(hcVar);
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* bridge */ /* synthetic */ Object d(Object obj, Object obj2) {
        pb pbVar = (pb) obj2;
        if (pbVar.equals(pb.c())) {
            return obj;
        }
        return pb.d((pb) obj, pbVar);
    }

    @Override // com.google.android.gms.internal.measurement.ob
    final /* bridge */ /* synthetic */ void f(Object obj, int i, long j) {
        ((pb) obj).h(i << 3, Long.valueOf(j));
    }
}
