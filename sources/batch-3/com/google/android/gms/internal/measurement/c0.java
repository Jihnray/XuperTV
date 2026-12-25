package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c0 implements Comparator {
    final /* synthetic */ j a;
    final /* synthetic */ w4 b;

    c0(j jVar, w4 w4Var) {
        this.a = jVar;
        this.b = w4Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        q qVar = (q) obj;
        q qVar2 = (q) obj2;
        j jVar = this.a;
        w4 w4Var = this.b;
        if (qVar instanceof v) {
            return !(qVar2 instanceof v) ? 1 : 0;
        }
        if (qVar2 instanceof v) {
            return -1;
        }
        return jVar == null ? qVar.f().compareTo(qVar2.f()) : (int) x5.a(jVar.b(w4Var, Arrays.asList(qVar, qVar2)).a().doubleValue());
    }
}
