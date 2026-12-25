package com.google.android.gms.measurement.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e9 {
    com.google.android.gms.internal.measurement.z4 a;
    List b;
    List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f61d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ g9 f62e;

    /* synthetic */ e9(g9 g9Var, r4.c0 c0Var) {
        this.f62e = g9Var;
    }

    private static final long b(com.google.android.gms.internal.measurement.o4 o4Var) {
        return ((o4Var.B() / 1000) / 60) / 60;
    }

    public final boolean a(long j, com.google.android.gms.internal.measurement.o4 o4Var) {
        a4.n.i(o4Var);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (!this.c.isEmpty() && b((com.google.android.gms.internal.measurement.o4) this.c.get(0)) != b(o4Var)) {
            return false;
        }
        long jE = this.f61d + ((long) o4Var.e());
        this.f62e.U();
        if (jE >= Math.max(0, ((Integer) c3.j.a(null)).intValue())) {
            return false;
        }
        this.f61d = jE;
        this.c.add(o4Var);
        this.b.add(Long.valueOf(j));
        int size = this.c.size();
        this.f62e.U();
        if (size >= Math.max(1, ((Integer) c3.f39k.a(null)).intValue())) {
            return false;
        }
        return true;
    }
}
